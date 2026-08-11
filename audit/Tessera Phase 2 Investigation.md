# Tessera (FinTrace) Actual Architecture Analysis 

## 1. Complete Project Structure 

The actual project structure observed in the workspace is laid out as follows: 

``` 

Tessera/ 

- `├` ── .agents/                 # Antigravity agent configurations 

- `├` ── backend/                 # Spring Boot Java Application 

- │ `├` ── src/main/java/com/tessera/ 

- │   │ `├` ── aspect/          # AOP configurations (Audit logging) 

- │   │ `├` ── config/          # Spring & Security configuration 

- │   │ `├` ── controller/      # REST API Endpoints 

- │   │ `├` ── dto/             # Data Transfer Objects 

- │   │ `├` ── entity/          # JPA Domain Models 

- │   │ `├` ── exception/       # Global exception handling 

- │   │ `├` ── repository/      # Spring Data JPA Interfaces 

- │   │ `├` ── security/        # JWT & Auth Filters 

- │   │ `├` ── service/impl/    # Business logic implementations 

- │   │   └── utils/           # Helper classes (Parsers, Crypto) 

- │ `├` ── pom.xml              # Backend dependencies (Maven) 

- │   └── Dockerfile           # Backend containerization 

- `├` ── frontend/                # Angular 17 Single Page Application 

- │ `├` ── src/app/ 

- │   │ `├` ── core/            # Interceptors, layout, core services 

- │   │   └── features/        # Business domains 

│   │ `├` ── audit/ 

│   │ `├` ── auth/ 

│   │ `├` ── dashboard/ 

│   │ `├` ── ingestion/ 

│   │ `├` ── investigation/ (Graph, Timeline, Cases) 

│   │       └── resolution/ 

│ `├` ── angular.json         # Angular CLI config 

│ `├` ── package.json         # Frontend dependencies (NPM) 

│   └── Dockerfile           # Frontend containerization 

`├` ── sql/                     # Database schemas and seed scripts 

`├` ── docs/                    # Specification Baseline (Source A) 

`├` ── docker-compose.yml       # Multi-container orchestration 

└── test_transactions.csv    # Sample data for ingestion testing ``` 

--- 

## 2. Backend Architecture 

The backend strictly implements the **Modular Monolith Layered Architecture** using Java 17 and Spring Boot 3.2.5. 

*   **Controllers (`com.tessera.controller`)**: The API Gateway layer. Classes like `GraphController`, `CaseController`, and `IngestionController` map HTTP requests to services. They handle input parameters and secure endpoints via `@PreAuthorize`. 

*   **Services (`com.tessera.service.impl`)**: The core business logic layer. Classes like `GraphTraversalService` and `ResolutionService` contain the domain algorithms. They manage transaction boundaries (`@Transactional`). 

- **Repositories (`com.tessera.repository`)**: The data access layer extending Spring Data `JpaRepository`. Provides CRUD operations and custom query execution (e.g., `CustomerProfileRepository`). 

- **Entities (`com.tessera.entity`)**: JPA domain models mapping directly to MySQL tables (e.g., `CustomerProfile`, `TransactionLog`, `InvestigationCase`). 

- **Security (`com.tessera.security`)**: Intercepts requests to validate JWTs 

- (`JwtAuthenticationFilter`) and populate the Spring `SecurityContextHolder`. 

- **DTOs (`com.tessera.dto`)**: Plain Java records/classes used to structure JSON payloads sent to and from the frontend, ensuring internal Entities are not exposed directly to the web layer. 

--- 

## 3. Frontend Architecture 

The frontend deviates from the documented Thymeleaf/JSP approach and implements a modern **Angular 17 Single Page Application (SPA)**. 

- **Module Organization**: Adheres to a Feature-Sliced Design. Business domains are segregated into `src/app/features/` (e.g., `/investigation/graph-workspace`). 

- **Components**: Uses Angular's `standalone: true` component architecture, coupling HTML, CSS, and TypeScript logic without massive `NgModule` declarations. 

- **Routing**: Defined in `app.routes.ts`, routing URLs to specific feature components. 

- **Services & State**: Uses Angular `@Injectable()` services (often wrapping `HttpClient`) to communicate with the Spring Boot backend. Component state is managed locally via TypeScript class properties. 

- **UI Libraries**: Employs **Bootstrap 5** for grid layouts, **vis-network** for interactive canvas relationship graphs, and **Chart.js** for analytical dashboards. 

- --- 

## 4. Request/Response Architecture (Trace: Graph Traversal) 

**Use Case: Expanding a Relationship Graph** 

1.  **Browser Interaction**: The investigator opens the Graph Workspace (`graphworkspace.component.ts`) with a target `accountId`. 

2.  **Frontend Service**: The component calls 

- `this.http.get('/api/v1/network/traverse?id=X&depth=Y')`. 

3.  **HTTP Request**: An XHR request is dispatched to the backend with the user's JWT Bearer token attached by an interceptor. 

4.  **Backend Endpoint**: `GraphController.java` receives the request at `@GetMapping("/traverse")`. It verifies the user has `'ANALYST'` or `'ADMIN'` roles via `@PreAuthorize`. 

5.  **Service Invocation**: The controller delegates to 

- `GraphTraversalService.traverseGraph(accountId, depth)`. 

6.  **Database Execution**: The service utilizes `JdbcTemplate` to execute a raw SQL `WITH RECURSIVE tx_path AS (...)` Common Table Expression query against the MySQL `transaction_logs` table. 

7.  **Data Mapping**: The native MySQL results are mapped into `GraphNodeDTO` and `GraphEdgeDTO` collections inside a `GraphResponseDTO`. 

8.  **Response**: The Controller returns the DTO as a JSON `ResponseEntity.ok()`. 

9.  **Frontend Rendering**: The Angular HTTP observable resolves. The 

- `GraphWorkspaceComponent` formats the nodes/edges and instantiates a `new Network(canvas, data, options)` using the `vis-network` library, rendering the visual graph to the user. 

--- 

## 5. Actual Architecture Diagram 

```mermaid 

flowchart TD 

subgraph Client [Frontend Angular SPA] UI[Angular Components] VIS[Vis.js Canvas] CHART[Chart.js] HTTP[HttpClient] UI --> VIS UI --> CHART UI --> HTTP end 

subgraph API [Spring Boot Backend] SEC[JwtAuthenticationFilter] CTRL[REST Controllers] SERV[Service Layer @Transactional] REPO[JPA Repositories / JdbcTemplate] 

SEC --> CTRL CTRL --> SERV SERV --> REPO end 

subgraph Database [MySQL 8.0] SCHEMA[(Normalized Tables)] CTE[Recursive Queries] end 

HTTP -- "HTTPS / JSON" --> SEC REPO -- "SQL / JDBC" --> SCHEMA 

REPO -- "Native SQL" --> CTE 

``` 

*Note: The actual architecture substitutes Angular for Thymeleaf/JSP, representing a shift to a modern decoupled SPA rather than server-side rendered views.* 

--- 

## 6. Major Module Map 

| Module | Frontend | Backend | Database | APIs | Important Logic | 

|---|---|---|---|---|---| 

| **Auth** | `features/auth` | `AuthController`, `JwtTokenProvider` | `system_users` | `/api/v1/auth/login` | Bcrypt hashing, JWT generation. | 

| **Ingestion** | `features/ingestion` | `IngestionController`, `IngestionService` | `transaction_logs`, `parsing_error_logs` | `/api/v1/ingestion/upload` | File parsing, error logging. | 

| **Resolution** | `features/resolution` | `ResolutionController`, `ResolutionService` | `customer_profiles`, `entity_match_candidates` | `/api/v1/resolution/*` | Levenshtein string matching, scoring. | 

| **Graph / Inv.** | `features/investigation` | `GraphController`, 

`GraphTraversalService` | `transaction_logs`, `bank_accounts` | 

`/api/v1/network/traverse` | Recursive CTE N-hop graph traversal. | 

| **Case Mgmt** | `features/investigation` | `CaseController`, 

`CaseManagementService`| `investigation_cases`, `case_evidence` | 

`/api/v1/cases/*` | State machine workflow, Base64 graph snapshot attachment. | 

| **Dashboard** | `features/dashboard` | `DashboardController`, 

`DashboardService`| Aggr. across tables | `/api/v1/dashboard/*` | KPI counting and risk grouping. | 

--- 

## 7. Important Classes 

# 1.  **`GraphTraversalService.java`** 

*   **Path**: 

`backend/src/main/java/com/tessera/service/impl/GraphTraversalService.java` 

*   **Responsibility**: The heart of the visual intelligence feature. It bypasses JPA to run raw, highly optimized `WITH RECURSIVE` CTE queries to trace money laundering hops. 

*   **Dependencies**: `JdbcTemplate` 

2.  **`GraphWorkspaceComponent.ts`** 

*   **Path**: `frontend/src/app/features/investigation/graph-workspace/graphworkspace.component.ts` 

*   **Responsibility**: Converts the backend DTOs into a physics-simulated `visnetwork` canvas. Handles snapshotting the canvas to base64 strings to save as evidence. 

*   **Dependencies**: `HttpClient`, `vis-network` 

3.  **`JwtAuthenticationFilter.java`** 

*   **Path**: 

- `backend/src/main/java/com/tessera/security/JwtAuthenticationFilter.java` 

*   **Responsibility**: Core security gatekeeper. Extracts the Bearer token, validates the signature, and sets the `SecurityContext` to enable method-level RBAC. 

--- 

# ## 8. Actual Data Flow 

- **Evidence Tagging Flow**: 

1.  The investigator clicks "Take Snapshot" in the Graph Workspace. 

2.  `graph-workspace.component.ts` extracts the HTML5 canvas data as a Base64 image string (`canvas.toDataURL()`). 

3.  It POSTs this payload to `/api/v1/cases/{id}/evidence`. 

4.  `CaseController` routes it to `CaseManagementService`. 

5.  The service creates a `CaseEvidence` entity containing the Base64 string and links it to the `InvestigationCase`. 

6.  The entity is persisted to the MySQL database via `CaseEvidenceRepository`. 

--- 

# ## 9. Architecture Comparison 

| Area | Documented Architecture | Actual Architecture | Initial Assessment | 

|---|---|---|---| 

| **Project Name** | FinTrace | Tessera | Known, accepted deviation. | 

| **Backend Framework** | Spring Boot Modular Monolith | Spring Boot Modular Monolith | Fully compliant. | 

| **Frontend Framework** | Thymeleaf / JSP / Bootstrap | Angular 17 / Bootstrap | 

**Deviation.** The codebase shifted from server-side rendering to a modern decoupled SPA. This is generally an architectural upgrade. | 

| **Graph Technology** | Recursive SQL CTEs / Vis.js | Recursive SQL CTEs 

(`JdbcTemplate`) / Vis.js | Fully compliant. The complex recursive logic is successfully implemented natively in SQL rather than a graph DB. | 

| **Database** | MySQL 8.0 / Hibernate | MySQL 8.0 / Hibernate | Fully compliant. | 

| **Security** | Spring Security 6 / JWT | Spring Security / JWT filter chain | Fully compliant. | 

*Phase 2 Objective achieved: Mental model of the actual codebase is established.* 

