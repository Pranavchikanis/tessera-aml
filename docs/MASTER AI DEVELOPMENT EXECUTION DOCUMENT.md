# MASTER AI DEVELOPMENT EXECUTION DOCUMENT

**Project:** FinTrace — Enterprise Financial Crime Intelligence & Entity Resolution Platform
**Target Architecture:** Modular Monolith (Spring Boot 3.x, MySQL 8.0, Angular 17+)
**Primary Document Goal:** Executable step-by-step AI development roadmap.

---

# GLOBAL EXECUTION RULES

To ensure enterprise-grade quality and respect for the architectural constraints, the AI (Google Antigravity) must strictly adhere to the following execution protocols:

* **The AI must never begin a phase unless all previous phases are complete.**
* **The AI must always review the existing codebase before implementing.**
* **Existing code should be reused instead of duplicated.**
* **The AI must update documentation after each phase.**
* **The AI must keep code production-ready.**
* **The AI must not introduce technical debt.**
* **Every phase must compile successfully before moving on.**
* **Every phase must pass tests before continuing.**
* **Every completed phase must leave the repository in a stable state.**

---

# Phase 1 — Project Foundation & Security Core

## Objective

Initialize the base Spring Boot and Angular workspaces, establish the MySQL 8.0 database schema with all 12 normalized tables, and implement the JWT-based Spring Security filter chain.

---

## Why This Phase Exists

Security cannot be bolted on later; the RBAC filter chain and JWT providers must protect all API endpoints from Day 1. All future features require the database schema to exist.

---

## Dependencies

* None. (Project initialization phase).

---

## Deliverables

* Spring Boot 3 Maven Project.


* Angular 17+ Standalone Workspace.


* MySQL 8.0 DDL Scripts.


* `com.fintrace.security` package (JWT Provider, Filters).


* `com.fintrace.entity` package (All 12 JPA Entities).


* `AuthController` and `/api/v1/auth/login` endpoints.



---

## Backend Tasks

* Initialize `pom.xml` with Spring Web, Data JPA, MySQL Driver, Spring Security, JJWT, and Lombok.


* Configure `application-dev.properties` with HikariCP and MySQL connection strings.


* Implement JPA Entities (`SystemUser`, `CustomerProfile`, `TransactionLog`, etc.) with `@MappedSuperclass` for audit fields (`created_at`, `updated_at`).


* Implement `BcryptPasswordEncoder` (strength 12).


* Implement `JwtTokenProvider` (generate, validate, extract claims, 30-min expiration).


* Configure `SecurityConfig` to enforce CORS, disable CSRF, set `STATELESS` session management, and define RBAC method security (`@EnableMethodSecurity`).


* Implement `GlobalExceptionHandler` with `@ControllerAdvice`.



---

## Frontend Tasks

* Initialize Angular 17+ workspace (`ng new fintrace-web`).


* Install Bootstrap 5.3, Vis.js, Chart.js, and ngx-quill.


* Define global CSS tokens in `styles.css` (`--ft-bg-viewport: #0B0F19`, etc.) for Obsidian Dark Mode.


* Create `AuthService` and Angular HTTP Interceptor to attach `Bearer <JWT_TOKEN>`.


* Build the Login UI Screen.



---

## Database Tasks

* Create table `system_users` (PK `user_id`, `email`, `password_hash`, `role`).


* Create table `customer_profiles` (PK `id`, `national_id`, `first_name`, `last_name`).


* Create table `bank_accounts` (PK `id`, FK `customer_id`).


* Create table `transaction_logs` (PK `id`, FK `sender_account_id`, FK `receiver_account_id`, `amount`, `timestamp`).


* Create table `investigation_cases` with Optimistic Locking `@Version`.


* Create tables: `entity_aliases`, `entity_match_candidates`, `case_evidences`, `case_evidence_transactions`, `case_notes`, `system_audit_logs`, `system_thresholds`.


* Apply Composite B-Tree Indexes (e.g., `idx_tx_sender_time` on `sender_account_id`, `timestamp`).



---

## API Tasks

* `POST /api/v1/auth/login`: Accepts email/password, returns JWT and user role.


* `POST /api/v1/auth/refresh`: Renews JWT.


* `POST /api/v1/auth/logout`: Invalidates session.



---

## UI Tasks

* Login Page: Email input, Password input, Submit button (`btn-primary-ft` cyan styling).


* Toast Notification: Real-time UI validation for failed login attempts.



---

## Business Logic

* Account Lockout: Lock account (`is_active = FALSE`) for 30 minutes after 5 consecutive failed attempts within 15 minutes.


* Role Mapping: Map database roles (`ROLE_ADMIN`, `ROLE_ANALYST`, etc.) to Spring GrantedAuthorities.



---

## Folder/File Changes

```text
backend/
├── pom.xml
├── src/main/java/com/fintrace/
│   ├── FinTraceApplication.java
│   ├── config/SecurityConfig.java
│   ├── controller/AuthController.java
│   ├── entity/ (12 Java classes)
│   ├── repository/ (12 Interfaces)
│   ├── security/JwtTokenProvider.java
│   ├── security/JwtAuthenticationFilter.java
│   └── exception/GlobalExceptionHandler.java
frontend/
├── package.json
├── src/
│   ├── styles.css (CSS Tokens)
│   ├── app/
│   │   ├── core/interceptors/jwt.interceptor.ts
│   │   ├── core/services/auth.service.ts
│   │   └── features/auth/login/

```

---

## Acceptance Criteria

* ✓ MySQL database initializes 12 tables correctly via Spring Data JPA.


* ✓ `/api/v1/auth/login` returns a valid JWT.


* ✓ Unauthorized API access returns `401 Unauthorized`.


* ✓ Angular UI successfully routes to dashboard upon login.



---

## Testing Checklist

* Unit Tests: `JwtTokenProvider` expiration logic, `BcryptPasswordEncoder` validation.


* Integration Tests: `MockMvc` for `/login` endpoint (valid/invalid credentials).



---

## Manual Verification

1. Run `mvn spring-boot:run`.


2. Start Angular with `ng serve`.


3. Attempt login with dummy credentials; verify 401 response.


4. Log in with valid seeded admin credentials; inspect LocalStorage/SessionStorage for JWT.



---

## Definition of Done

* Application compiles with 0 errors. Database schema matches DDD exactly. Security Filter Chain intercepts all /api/v1/* traffic.



---

## Next Phase

Data Ingestion & Staging Pipeline becomes possible because authentication and tables exist.

---

## Example AI Commands

* "Execute Phase 1"
* "Run testing for Phase 1"
* "Mark Phase 1 as complete"

---

# Phase 2 — Data Ingestion & Staging Pipeline

## Objective

Build the chunked CSV streaming parsers and schema mapping APIs to safely ingest large financial ledgers into the database without JVM heap exhaustion.

---

## Why This Phase Exists

All analytical modules (Resolution, Graph, Timeline) require populated relational tables to function. Data ingestion must be solved before building analysis tools.

---

## Dependencies

* Phase 1 (Security, Database Schema, JPA Repositories).

---

## Deliverables

* `IngestionController`.


* `IngestionService` (Batch logic).


* `CsvParserUtil` (BufferedReader logic).


* Angular Ingestion View (`upload.html` / `upload.component.ts`).



---

## Backend Tasks

* Create `multipart/form-data` upload endpoint.


* Implement `BufferedReader` to process CSV files in chunks of 1,000 rows.


* Disable Hibernate auto-flushing and use JDBC `PreparedStatement.executeBatch()` for fast insertion.


* Create asynchronous error logging mechanism for malformed CSV rows (saving to `parsing_error_logs`).



---

## Frontend Tasks

* Implement `upload.component.ts` with drag-and-drop file upload zone.


* Create visual schema mapping dropdowns to map CSV headers (e.g., `TxDate`) to database attributes (`timestamp`).


* Implement an asynchronous progress bar using Angular `HttpEventType.UploadProgress`.



---

## Database Tasks

* Ensure `ingestion_batch_id` column in `transaction_logs` is populated.



---

## API Tasks

* `POST /api/v1/ingestion/upload`: Accepts CSV, returns temporary staging `batch_id` and 5-row preview.


* `POST /api/v1/ingestion/map-schema`: Accepts JSON schema mapping, triggers batch insert.


* `GET /api/v1/ingestion/batches`: Paginated history of imports.



---

## UI Tasks

* Upload Dropzone.


* Schema Mapping Table.


* Toast Notification: Success/Failure of batch upload.



---

## Business Logic

* File Size Limit: Reject files > 50MB.


* Error Isolation: Malformed rows write to error logs; valid rows commit successfully.


* Auth: Restricted to `ROLE_ADMIN` and `ROLE_OPERATOR`.



---

## Folder/File Changes

```text
backend/
├── src/main/java/com/fintrace/
│   ├── controller/IngestionController.java
│   ├── service/impl/IngestionService.java
│   └── utils/CsvParserUtil.java
frontend/
├── src/app/features/ingestion/
│   ├── upload/upload.component.ts
│   ├── upload/upload.component.html

```

---

## Acceptance Criteria

* ✓ System parses and inserts a 10,000-row CSV in < 60 seconds.


* ✓ JVM memory does not exceed constraints during upload.


* ✓ Parsing errors do not halt the entire batch.



---

## Testing Checklist

* Unit Tests: `CsvParserUtil` mapping logic.


* Integration Tests: Send 50MB multipart mock file to `/upload`.



---

## Manual Verification

1. Log in as Operator.
2. Upload a test CSV with 5,000 rows (including 5 intentionally broken rows).
3. Map columns and submit.
4. Verify 4,995 rows in `transaction_logs` via database client and 5 errors in UI log.



---

## Definition of Done

* CSV data seamlessly streams into `transaction_logs` and `customer_profiles` tables with proper schema mapping.



---

## Next Phase

Algorithmic Entity Resolution Engine.

---

## Example AI Commands

* "Execute Phase 2"
* "Review Phase 2"

---

# Phase 3 — Algorithmic Entity Resolution Engine

## Objective

Implement fuzzy matching (Levenshtein distance) to identify customer aliases and build the deduplication review queue and auto-merge engine.

---

## Why This Phase Exists

Before graph mapping can work, disparate identities (e.g., "A. Kumar" and "Anil Kumar") must be consolidated into Golden Records so edges connect properly.

---

## Dependencies

* Phase 2 (Populated `customer_profiles` data).

---

## Deliverables

* `LevenshteinDistanceUtil`.


* `ResolutionService`.


* `ResolutionController`.


* Angular Deduplication Queue UI (`queue.component`).



---

## Backend Tasks

* Implement Levenshtein distance string math utility.


* Create a weighted scoring algorithm: Name 50%, Phone 30%, Address 20%.


* Create a background `@Scheduled` task to score new profiles and populate `entity_match_candidates`.


* Implement auto-merge logic (Score >= 90%): Move secondary ID to `entity_aliases`, redirect foreign keys in `transaction_logs`, update `is_golden_record` to false.



---

## Frontend Tasks

* Build Side-by-Side Comparison Table for candidates scoring 70%-89%.


* Implement "Approve Merge" and "Reject Match" buttons with mandatory justification text modals.


* Highlight exact matches in soft green (`#34D399`) and diffs in amber (`#FBBF24`).



---

## Database Tasks

* Use `entity_match_candidates` to queue results.


* Execute SQL `UPDATE transaction_logs SET sender_account_id = ? WHERE sender_account_id = ?` during merge.



---

## API Tasks

* `GET /api/v1/resolution/candidates`: Returns 70-89% matches.


* `POST /api/v1/resolution/merge`: Approves/Rejects candidate pairs.



---

## UI Tasks

* Card Queue (Left pane).


* Comparison Table (Right pane).


* Confirmation Modal with text area (15-character minimum rule).



---

## Business Logic

* Auth: Restricted to `ROLE_ANALYST` and above.


* Exact matches on National IDs bypass fuzzy math and score 100%.



---

## Folder/File Changes

```text
backend/
├── src/main/java/com/fintrace/
│   ├── utils/LevenshteinDistanceUtil.java
│   ├── service/impl/ResolutionService.java
│   └── controller/ResolutionController.java
frontend/
├── src/app/features/resolution/
│   ├── queue/queue.component.ts
│   ├── queue/queue.component.html

```

---

## Acceptance Criteria

* ✓ Algorithm achieves >= 85% accuracy on synthetic test sets.


* ✓ UI displays diff-marking accurately.


* ✓ Auto-merge cleanly re-links transaction foreign keys.



---

## Testing Checklist

* Unit Tests: `LevenshteinDistanceUtil` with arrays of noisy strings.


* Integration Tests: Auto-merge cascading updates.



---

## Manual Verification

1. Seed DB with "R. K. Verma" and "Rahul K. Verma" sharing a phone number.
2. Run Resolution Engine.
3. Check UI queue. Click "Approve Merge". Verify DB tables updated.



---

## Definition of Done

* Identity consolidation works end-to-end, maintaining referential integrity in MySQL.



---

## Next Phase

Navigation, Dashboard & Global Search.

---

## Example AI Commands

* "Execute Phase 3"
* "Complete remaining tasks of Phase 3"

---

# Phase 4 — Navigation, Dashboard & Global Search

## Objective

Stand up the global application shell (Header, Sidebar), the Chart.js Executive Dashboard, and the multi-parameter Global Boolean Search.

---

## Why This Phase Exists

Connects the backend modules to the primary user interface structure, giving analysts their main operational entry points before deep-dive graphing.

---

## Dependencies

* Phase 1 (Angular Scaffold).
* Phase 3 (Entity Resolution for KPI metrics).

---

## Deliverables

* Global Layout Components (Sidebar, Header, Breadcrumbs).


* `DashboardController` & `SearchController`.


* Chart.js integrations (Pie Chart, Bar Chart).



---

## Backend Tasks

* Implement KPIs aggregation queries: Total Active Cases, Pending Alerts, Avg Close Time.


* Implement Boolean Search Engine: Parse `AND`, `OR`, `NOT` across `customer_profiles` and `transaction_logs`.


* Implement 7-Day Velocity Aggregation grouping transaction amounts by day.



---

## Frontend Tasks

* Build Left Vertical Sidebar (Collapsible: 240px to 64px).


* Build Top Global Header with Global Search Input (`/` shortcut).


* Integrate `ng2-charts` for Crime Typology Pie Chart and 7-Day Velocity Bar Chart.


* Render Dashboards strictly in Obsidian Dark Mode (`#0B0F19`).



---

## Database Tasks

* Ensure B-Tree indexes on `customer_profiles(last_name, first_name)` are hit by search queries.



---

## API Tasks

* `GET /api/v1/dashboard/metrics`: Returns KPI DTOs.


* `GET /api/v1/search`: Accepts boolean string and filters, returns paginated multi-type results.



---

## UI Tasks

* Dashboard Summary Cards.


* Chart.js Canvas wrappers.


* Search Dropdown Auto-complete.


* Responsive reflow (12-column grid down to 1-column mobile).



---

## Business Logic

* Search results must respect RBAC (Operators cannot see Cases).


* 7-Day Velocity chart renders statutory threshold (>= ₹50,000) as a crimson dashed line.



---

## Folder/File Changes

```text
backend/
├── src/main/java/com/fintrace/
│   ├── controller/DashboardController.java
│   ├── controller/SearchController.java
│   ├── service/impl/DashboardService.java
│   └── service/impl/SearchService.java
frontend/
├── src/app/core/layout/
│   ├── sidebar.component.ts
│   ├── header.component.ts
├── src/app/features/dashboard/
│   ├── dashboard.component.ts

```

---

## Acceptance Criteria

* ✓ UI matches Obsidian Dark Mode specifications.


* ✓ Keyboard shortcut `/` focuses search.


* ✓ Chart.js renders data without console errors.



---

## Testing Checklist

* API Tests: Validate Search string parsing.
* UI Tests: Verify responsive breakpoints (Sidebar collapses at 1024px).



---

## Manual Verification

1. Navigate to Home. View KPI cards.
2. Press `/` and type "Sangli AND Verma". Verify correct results return.



---

## Definition of Done

* Frontend shell is completely navigable and dashboard metrics reflect real DB data.



---

## Next Phase

Visual Intelligence (Graph & Timeline).

---

## Example AI Commands

* "Execute Phase 4"
* "Fix issues in Phase 4"

---

# Phase 5 — Visual Intelligence Suite (Graphs & Timelines)

## Objective

Deliver interactive Vis.js 2D relationship network graphs and chronological structuring timelines powered by recursive SQL CTEs.

---

## Why This Phase Exists

This is the core investigative capability of the platform, transforming relational rows into visual intelligence for the analyst.

---

## Dependencies

* Phase 3 (Golden Records).
* Phase 4 (UI Shell).

---

## Deliverables

* `GraphController` & `GraphTraversalService`.


* `TimelineController` & `TimelineService`.


* Vis.js Canvas Angular Component (`graph-workspace.html`).


* Multi-track Timeline UI.



---

## Backend Tasks

* Write `WITH RECURSIVE` SQL Common Table Expressions (CTEs) for N-hop graph traversal.


* Implement cycle detection in SQL to prevent infinite loops (`WHERE target_id NOT IN (path)`).


* Implement Circuit Breaker: Hard cap at 3 degrees depth and 150 connected nodes.


* Build Structuring Alert Rule Engine: Detect >3 deposits, summing near ₹50,000, within 48 hours.



---

## Frontend Tasks

* Integrate `vis-network` via `@ViewChild` canvas reference.


* Style nodes: Persons (Blue `#38BDF8`), Corporate (Purple `#C084FC`), Accounts (Green `#4ADE80`).


* Style edges: Crimson Red (`#F43F5E`) for values >= ₹50,000.


* Build Right-Click contextual radial menu (`Expand 1-Hop`, `Hide Node`).


* Build Timeline Multi-Track UI with pulsing crimson structuring alert badges.



---

## Database Tasks

* Ensure `idx_tx_sender_time` composite index is utilized by the CTE.



---

## API Tasks

* `GET /api/v1/network/traverse?id=X&depth=Y`: Returns JSON Node/Edge arrays.


* `GET /api/v1/timeline/events?customerIds=X`: Returns chronological arrays.



---

## UI Tasks

* Graph filtering toolbar (Min Amount slider).


* Right-hand slide-out drawer (`cdkTrapFocus`) for edge transaction details.


* Canvas auto-cluster fallback for dense networks.



---

## Business Logic

* Vis.js layout physics must auto-freeze after 150 stabilization cycles to prevent DOM lag.



---

## Folder/File Changes

```text
backend/
├── src/main/java/com/fintrace/
│   ├── controller/GraphController.java
│   ├── controller/TimelineController.java
│   ├── service/impl/GraphTraversalService.java
│   └── service/impl/TimelineService.java
frontend/
├── src/app/features/investigation/
│   ├── graph-workspace.component.ts
│   ├── timeline-workspace.component.ts

```

---

## Acceptance Criteria

* ✓ 2-hop graph of 50 nodes renders in < 2.5 seconds.


* ✓ Circuit breaker blocks 150+ node queries gracefully.


* ✓ Structuring timeline badges appear correctly for 48-hour cash burst test data.



---

## Testing Checklist

* Integration Tests: `GraphTraversalServiceTest` ensures cycle detection prevents infinite loops.


* UI Tests: Verify `vis.destroy()` is called on component destroy to prevent memory leaks.



---

## Manual Verification

1. Open Graph Workspace for a known shell entity.
2. Right-click -> Expand 2-Hop. Verify nodes animate smoothly.
3. Filter by ₹40,000. Verify edges change color.



---

## Definition of Done

* Complex multi-hop financial topologies can be visually navigated without database locks.



---

## Next Phase

Investigation Case Management.

---

## Example AI Commands

* "Execute Phase 5"
* "Run testing for Phase 5"

---

# Phase 6 — Investigation Case Management & Collaborative Dossier

## Objective

Implement formal investigation workflows, state machines, rich-text note taking (Quill.js), and database evidence tagging.

---

## Why This Phase Exists

Analysts need a centralized container to save graph snapshots, tag transactions, and write narratives before generating a final report.

---

## Dependencies

* Phase 5 (Visual graph snapshots must be attachable to cases).

---

## Deliverables

* `CaseManagementService` & `CaseController`.


* Angular Case Dossier UI with Workflow Stepper.


* Quill.js Rich-Text Integration.



---

## Backend Tasks

* Implement Case State Machine: `NEW` -> `UNDER_INVESTIGATION` -> `PENDING_REVIEW` -> `CLOSED`.


* Implement Optimistic Locking (`@Version`) to prevent concurrent modification by two supervisors.


* Integrate OWASP Java HTML Sanitizer to scrub incoming Quill.js rich text.


* Implement M:N Evidence Tagging logic linking `transaction_logs` to `investigation_cases`.



---

## Frontend Tasks

* Build Workflow State Machine Stepper.


* Integrate `ngx-quill` for Case Notes tab.


* Build Evidentiary Transaction Schedule dense table.


* Build Visual Evidence Gallery grid (for Vis.js snapshots).



---

## Database Tasks

* Populate `case_evidence_transactions` junction table.


* Persist case notes to `case_notes`.



---

## API Tasks

* `POST /api/v1/cases`: Initialize dossier.


* `PUT /api/v1/cases/{id}/status`: Advance workflow.


* `POST /api/v1/cases/{id}/notes`: Append timestamped note.


* `POST /api/v1/network/snapshot`: Upload Base64 canvas string as evidence.



---

## UI Tasks

* Action Buttons (`btn-primary-ft` vs `btn-danger-ft`).


* Mandatory Text Rationale Modals for status transitions.



---

## Business Logic

* Append-Only Notes: Existing notes cannot be edited/deleted to preserve evidentiary integrity.


* State Lock: A case in `CLOSED` state permanently rejects all `PUT`/`POST` modifications.



---

## Folder/File Changes

```text
backend/
├── src/main/java/com/fintrace/
│   ├── controller/CaseController.java
│   ├── service/impl/CaseManagementService.java
│   └── entity/InvestigationCase.java
frontend/
├── src/app/features/investigation/
│   ├── case-dossier/case-dossier.component.ts
│   ├── case-dossier/case-dossier.component.html

```

---

## Acceptance Criteria

* ✓ Notes contain sanitized HTML, blocking XSS payloads.


* ✓ State machine strictly prevents `ANALYST` from approving cases.


* ✓ Graph snapshots successfully attach as Base64/Images to the case.



---

## Testing Checklist

* Unit Tests: `CaseManagementServiceTest` asserts state transition boundaries.


* Integration Tests: Concurrent `PUT` requests trigger `ObjectOptimisticLockingFailureException`.



---

## Manual Verification

1. Open Case. Tag 3 transactions.
2. Write a Note in Quill.js (try injecting a `<script>` tag).
3. Submit for Review. Log in as Supervisor and Approve.



---

## Definition of Done

* Investigation dossiers can seamlessly collect data from all other modules and lock it.



---

## Next Phase

Regulatory SAR Export & Audit Logging.

---

## Example AI Commands

* "Execute Phase 6"

---

# Phase 7 — Regulatory SAR Export & Immutable Audit Logging

## Objective

Automate the compilation of OpenPDF Suspicious Activity Reports (SARs) and implement Spring AOP cross-cutting audit trails.

---

## Why This Phase Exists

Fulfills the absolute legal compliance requirements of the platform. Data must be exportable for regulators, and every action must leave an un-tamperable trace.

---

## Dependencies

* Phase 6 (Closed cases are required to generate an SAR).

---

## Deliverables

* `SarExportService` & `AuditLogService`.


* PDF Generator Utility (OpenPDF).


* Spring AOP `@Aspect` for Audit Logging.


* Read-Only Auditor UI Table.



---

## Backend Tasks

* Integrate OpenPDF (LibrePDF) library.


* Build `PdfGeneratorUtil` to format tabular transaction schedules and embed graph images into PDF pages.


* Implement `CryptoUtil` to calculate a SHA-256 cryptographic hash of the generated PDF.


* Build `@Aspect` interceptor to capture `payload_before` and `payload_after` for all `@Transactional` database changes, saving JSON to `system_audit_logs`.



---

## Frontend Tasks

* Build Read-Only Auditor Table with export action UI.


* Implement PDF file download handling (Blob parsing) from API response.



---

## Database Tasks

* Write native JSON payloads to `system_audit_logs(payload_before, payload_after)`.



---

## API Tasks

* `GET /api/v1/reports/sar/{id}/export`: Streams application/pdf bytes.


* `GET /api/v1/audit/logs`: Returns filterable audit history.



---

## UI Tasks

* Toast Notification: "SAR PDF Generated Successfully".


* Disable SAR export buttons if Case Status is not `CLOSED`.



---

## Business Logic

* SAR exports embed the SHA-256 hash in the document footer.


* Audit logs cannot be deleted, even by `ROLE_ADMIN`.


* Audit access restricted to `ROLE_ADMIN` and `ROLE_AUDITOR`.



---

## Folder/File Changes

```text
backend/
├── src/main/java/com/fintrace/
│   ├── controller/ExportController.java
│   ├── controller/AuditController.java
│   ├── service/impl/SarExportService.java
│   ├── service/impl/AuditLogService.java
│   ├── utils/PdfGeneratorUtil.java
│   └── utils/CryptoUtil.java
frontend/
├── src/app/features/audit/
│   ├── inspection.component.ts

```

---

## Acceptance Criteria

* ✓ PDF downloads correctly with formatted tables and embedded images.


* ✓ SHA-256 hash in PDF footer matches the file hash.


* ✓ Merging a profile automatically writes a JSON state diff to the audit log.



---

## Testing Checklist

* Unit Tests: `CryptoUtil` hashing matches known strings.
* Integration Tests: Trigger a state change and verify AOP aspect persists an audit row.



---

## Manual Verification

1. Log in as Supervisor. Navigate to Approved Case.
2. Click "Export SAR PDF". Open downloaded file and verify formatting.


3. Log in as Auditor. Verify the export action appears in the Audit Log UI.



---

## Definition of Done

* The platform satisfies evidentiary chain-of-custody requirements.



---

## Next Phase

Hardening, Performance & Deployment.

---

## Example AI Commands

* "Execute Phase 7"
* "Review Phase 7"

---

# Phase 8 — Hardening, Rate Limiting & Deployment

## Objective

Finalize system stability, protect intensive endpoints with Bucket4j, seed the database with presentation storylines, and wrap the platform in Docker.

---

## Why This Phase Exists

Prepares the academic project for a flawless live demonstration without "it works on my machine" errors or server crashes.

---

## Dependencies

* Phases 1-7 (Complete feature code freeze).



---

## Deliverables

* `RateLimitInterceptor` (Bucket4j).


* `demo-storylines.sql` (Seed Data).


* `docker-compose.yml` & `Dockerfile`.



---

## Backend Tasks

* Implement Bucket4j rate limiting: Max 100 req/min for general APIs, 10 req/min for Graph Traversal (`/traverse`).


* Tune HikariCP connection pool properties (limit to 10 active threads).


* Write `demo-storylines.sql` seeding script (Storyline A: Structuring Ring, Storyline B: Offshore Layering Network).



---

## Frontend Tasks

* Run final SonarLint static analysis and remove debug `console.log` statements.


* Ensure all static assets load locally to survive presentation Wi-Fi drops.



---

## Database Tasks

* Execute `demo-storylines.sql` on startup via Spring Boot `schema.sql` or Docker entrypoint.



---

## API Tasks

* Return `429 Too Many Requests` if Bucket4j limit is exceeded.



---

## UI Tasks

* Ensure UI gracefully handles 429 HTTP errors with a clean toast notification.



---

## Business Logic

* Final environment variables externalization (`${FINTRACE_JWT_SECRET}`, `${DB_PASSWORD}`).



---

## Folder/File Changes

```text
/
├── docker-compose.yml
├── Dockerfile
├── sql/
│   └── demo-storylines.sql
backend/
├── src/main/java/com/fintrace/
│   ├── config/RateLimitInterceptor.java

```

---

## Acceptance Criteria

* ✓ `docker-compose up -d` spins up MySQL, Spring Boot, and Nginx flawlessly.


* ✓ Hitting `/traverse` 11 times in 1 minute triggers a 429 error.


* ✓ Database initializes with the "R. K. Verma" layering storyline pre-loaded.



---

## Testing Checklist

* Performance Tests: Apache JMeter simulation of 15 concurrent graph traversal requests.


* Manual UAT & Visual Regression on Dark Mode.



---

## Manual Verification

1. Run `docker-compose up -d`.


2. Navigate to `localhost:8080`.
3. Log in and execute the exact 10-Minute University Presentation choreography.



---

## Definition of Done

* Project is 100% complete, hardened, tested, and presentation-ready.



---

## Next Phase

Production Deployment / Viva Voce Defense.

---

## Example AI Commands

* "Execute Phase 8"
* "Complete all remaining tasks"

---

# Master Progress Tracker

| Phase | Status | Dependencies | Estimated Effort | Completion % | Blocked By | Ready for Next Phase |
| --- | --- | --- | --- | --- | --- | --- |
| **Phase 1: Foundation & Security** | `TODO` | None | 14 Days | 0% | None | Yes |
| **Phase 2: Ingestion Pipeline** | `TODO` | Phase 1 | 14 Days | 0% | Phase 1 | No |
| **Phase 3: Entity Resolution** | `TODO` | Phase 2 | 14 Days | 0% | Phase 2 | No |
| **Phase 4: Dashboard & Search** | `TODO` | Phase 1, 3 | 14 Days | 0% | Phase 3 | No |
| **Phase 5: Visual Intelligence** | `TODO` | Phase 3, 4 | 14 Days | 0% | Phase 4 | No |
| **Phase 6: Case Management** | `TODO` | Phase 5 | 14 Days | 0% | Phase 5 | No |
| **Phase 7: SAR Export & Audit** | `TODO` | Phase 6 | 14 Days | 0% | Phase 6 | No |
| **Phase 8: Hardening & Docker** | `TODO` | Phases 1-7 | 14 Days | 0% | Phase 7 | No |