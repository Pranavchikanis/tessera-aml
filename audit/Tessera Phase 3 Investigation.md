# # Tessera Technical Implementation Analysis 

# ## 1. Dependency Audit 

| Dependency | Version | Purpose | Where Used | Documentation Match | 

|---|---|---|---|---| 

- | `spring-boot-starter-web` | 3.2.5 | Core REST framework | Backend API layer | Yes | 

- | `spring-boot-starter-data-jpa` | 3.2.5 | Hibernate ORM | Backend Repositories | Yes | 

- | `spring-boot-starter-security` | 3.2.5 | Auth & Authz (RBAC) | `JwtAuthenticationFilter` | Yes | 

- | `jjwt-api`, `impl`, `jackson` | 0.12.5 | Token generation/validation | 

`JwtTokenProvider` | Yes | 

- | `owasp-java-html-sanitizer` | 20240325.1 | Prevent XSS in rich-text | 

`CaseManagementService` | Unmentioned in baseline | 

- | `bucket4j-core` | 8.10.1 | API Rate limiting | Backend (Security) | Unmentioned in baseline | 

- | `openpdf` | 1.3.34 | SAR PDF Generation | `SarExportService` | Yes | 

- | `@angular/core` | 17.3.0 | SPA Framework | Frontend UI | **No** (Replaced Thymeleaf) | 

- | `bootstrap` | 5.3.3 | CSS Grid and Components | Frontend styling | Yes | 

| `vis-network` | 10.1.0 | 2D Canvas Graph rendering | `GraphWorkspaceComponent` | Yes | 

| `ngx-quill` | 31.0.1 | Rich-text Analyst Notes | Case Dossier UI | Unmentioned in baseline | 

--- 

## 2. Backend Code Explanation 

The backend utilizes distinct architectural patterns to solve specific domain problems rather than treating everything as a basic CRUD operation. 

*   **Authentication (`AuthController` / `JwtAuthenticationFilter`)**: Implements brute-force protection. If a user fails to login 5 times, `SystemUser.lockoutTime` is set for 30 minutes. Valid logins clear the counter. The custom filter strips the `Bearer ` prefix and populates the Spring `SecurityContextHolder`. 

*   **High-Volume Ingestion (`IngestionService`)**: Expressly avoids JPA/Hibernate for data loading due to N+1 and memory bloat. Instead, it uses `BufferedReader` to stream CSV files from the `java.io.tmpdir` and employs `JdbcTemplate.batchUpdate()` to insert records in chunks of 500, guaranteeing high throughput. 

*   **Batch Intelligence (`ResolutionService`)**: Utilizes a Spring `@Scheduled` background job running every 60 seconds. It bypasses real-time blocking API calls, running a heavy Cartesian product comparison on newly ingested `CustomerProfiles` using the Levenshtein algorithm. 

*   **Security Sanitization (`CaseManagementService`)**: The platform allows rich-text HTML for case notes (via Quill). To prevent Stored XSS, it uses an strict 

`HtmlPolicyBuilder` from OWASP that strips all tags except standard formatting 

(`<b>`, `<i>`, `<ul>`, etc.) before saving to the DB. 

--- 

## 3. Frontend Code Explanation 

The Angular 17 frontend leans heavily into standalone components and reactive programming. 

*   **`GraphWorkspaceComponent`**: Parses the URL for the target `accountId`. Makes an HTTP GET for the network. It maps the backend DTOs into a format accepted by `vis-network` (`{ id, label, shape, color }`). The physics engine (`barnesHut`) autoarranges the graph. It also implements an HTML5 canvas scraper 

(`toDataURL('image/png')`) to capture forensic snapshots. 

- **Rich Text Integration**: Integrates `ngx-quill` to provide WYSIWYG editing for investigator narratives, binding the raw HTML to Angular's reactive forms. 

--- 

## 4. Configuration Explanation (`application.properties`) 

The core configuration values define the application's operational boundaries: 

*   **`spring.datasource.hikari.maximum-pool-size=10`**: Limits concurrent DB connections. If multiple analysts run heavy graph traversals simultaneously, threads will queue rather than overwhelming MySQL. 

*   **`spring.jpa.properties.hibernate.jdbc.batch_size=500`**: Extremely critical setting. Tells Hibernate to wait until it accumulates 500 inserts before executing a single network round-trip. 

*   **`spring.servlet.multipart.max-file-size=50MB`**: The hard limit on CSV ingestion sizes, preventing `OutOfMemoryErrors` during parsing. 

*   **`tessera.jwt.secret`**: Defines the HMAC-SHA signing key for JWTs. Handled via environment variables (`${JWT_SECRET:...}`) to prevent secret leakage in source control. 

--- 

# ## 5. Important Methods 

1.  **METHOD:** `traverseGraph(Long startingAccountId, int maxDepth)` 

- **FILE:** `GraphTraversalService.java` 

- **PURPOSE:** Map N-degree money movement relationships. 

- **PROCESSING:** Executes a native `WITH RECURSIVE tx_path AS (...)` query 

against MySQL, hard-capped at 3 depth and 150 rows (Circuit breaker). 

- **DATABASE EFFECT:** Read-only heavy index scan. 

- **API/UI EFFECT:** Returns structured `GraphResponseDTO` nodes and edges for canvas rendering. 

# 2.  **METHOD:** `processBatch(SchemaMappingRequest request)` 

*   **FILE:** `IngestionService.java` 

*   **PURPOSE:** Parse 10,000+ row CSV ledgers into the DB. 

*   **PROCESSING:** Iterates lines, extracts mapped indices, executes 500-row batch JDBC inserts. Automatically generates a high-priority "AI Anomaly" case for the highest value transaction in the batch as a mock intelligence feature. 

- **DATABASE EFFECT:** Massive WRITE operation across `transaction_logs` and `bank_accounts`. 

# 3.  **METHOD:** `scoreCandidates()` 

*   **FILE:** `ResolutionService.java` 

*   **PURPOSE:** Identify duplicate customers. 

- **PROCESSING:** Calculates 

`LevenshteinDistanceUtil.calculateSimilarityPercentage()` on names, phones, and addresses. Applies a weighted score (Name 50%, Phone 30%, Address 20%). 

*   **DATABASE EFFECT:** Creates `EntityMatchCandidate` rows (PENDING queue) or auto-updates `is_golden_record=false`. 

# 4.  **METHOD:** `exportSarPdf(Long caseId)` 

*   **FILE:** `SarExportService.java` 

- **PURPOSE:** Generate regulatory compliance reports. 

- **PROCESSING:** Generates a PDF via `OpenPDF`. Computes a SHA-256 

- cryptographic hash of the resulting byte array (`CryptoUtil.calculateSha256`). 

- **DATABASE EFFECT:** Read-only case extraction. 

--- 

## 6. Code Flow Examples 

- **1. Login Flow** 

- User POSTs `{email, password}` to `/api/v1/auth/login`. 

- `AuthController` checks `SystemUser.lockoutTime`. If locked out, throws 401. 

- If unlocked, `AuthenticationManager` hashes the password and compares it to the DB record. 

- If valid, `JwtTokenProvider` signs a JWT. The user's `failed_login_attempts` are reset to 0 in the DB. 

- If invalid, `failed_login_attempts` increments. At 5 fails, the account is locked for 30 minutes. 

- **2. Graph Traversal Flow** 

- User opens the Graph tab for Account `123`. 

- `GraphWorkspaceComponent` calls `GET 

- /api/v1/network/traverse?id=123&depth=2`. 

- `GraphController` validates the user has `ROLE_ANALYST`. 

- `GraphTraversalService` injects the parameters into the Recursive CTE string. 

- MySQL engine recursively joins `transaction_logs.sender_account_id` to 

- `transaction_logs.receiver_account_id`. 

- The raw results map to DTOs. 

- Angular receives the DTOs, formats the physics rules, and Vis.js animates the nodes falling into place on screen. 

- **3. Case Evidence Tagging Flow** 

- User clicks "Take Snapshot" in the UI. 

- Angular queries the DOM for `<canvas>`, calling `toDataURL()` to get a Base64 string of the graph state. 

- Angular POSTs the Base64 string to `/api/v1/cases/{id}/evidence`. 

- `CaseManagementService` validates the case is not `CLOSED`. 

- A new `CaseEvidence` entity is saved, persisting the image string indefinitely in the database. 

--- 

## 7. Technology-to-Feature Mapping 

| Technology | Feature | Actual Usage | Why It Matters | 

|---|---|---|---| 

| **JdbcTemplate** | High-Volume Ingestion | Batch SQL inserts (`batchUpdate`) | Prevents Hibernate memory bloat on large datasets. | 

| **MySQL Recursive CTEs** | Network Graphs | `WITH RECURSIVE` queries | Avoids the massive overhead of implementing a dedicated Graph DB (like Neo4j) while still achieving 3-hop analysis. | 

| **Vis.js** | Visual Intelligence | Physics-based DOM Canvas | Allows interactive dragand-drop relationship mapping. | 

| **Bucket4j** | Security / Stability | Token-bucket rate limiting | Prevents brute force DDoS on login and ingestion endpoints. | 

| **OWASP Sanitizer** | Case Notes | `HtmlPolicyBuilder` | Safely allows bold/italics in case notes while blocking `<script>` payload injection (XSS). | 

--- 

## 8. Technical Understanding Summary 

To explain this codebase confidently, you must master the following programming concepts (in order of importance): 

1.  **Spring Data JPA vs. JdbcTemplate Constraints**: You must understand *why* the architect chose JPA for Case Management (simplicity, relationships) but switched to `JdbcTemplate` for Data Ingestion and Graph traversals (performance, native SQL necessity). 

2.  **SQL Recursive Common Table Expressions (CTEs)**: You must understand how 

- `WITH RECURSIVE` works in MySQL to explain how Tessera achieves N-hop graph visualization without a dedicated graph database. 

3.  **Fuzzy String Matching (Levenshtein)**: You must understand how the Entity Resolution engine mathematically quantifies typos and mismatches into a 0-100% confidence score. 

4.  **Stateless JWT Authentication**: You must grasp how the `JwtAuthenticationFilter` intercepts requests to establish identity without server-side HTTP sessions. 

5.  **Angular Component Lifecycle & Canvas APIs**: You must understand how the frontend asynchronously waits for API data and injects it into a 3rd-party non-Angular library (Vis.js) acting on a native HTML5 canvas. 

