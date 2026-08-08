# Software Architecture Document (SAD)

**Product Name:** FinTrace: Enterprise Financial Crime Intelligence & Entity Resolution Platform

**Document Version:** 1.0

**Target Architecture:** Modular Monolith (Spring Boot 3.x + MySQL 8.0 + Bootstrap/JSP/Thymeleaf)

---

## Step 1 — Architecture Goals

The architectural design of FinTrace establishes a production-grade engineering foundation that balances enterprise scalability with the practical delivery constraints of a single undergraduate developer. Every architectural objective directly supports the operational and academic goals defined in the Product Requirements Document (PRD).

* **Algorithmic Performance & Low Latency:** The system must execute complex relational database traversals (up to 3-degree N-hop network expansions) and probabilistic fuzzy string matching across tens of thousands of customer records with sub-second response times. High latency destroys investigator productivity and renders interactive graph visualization unusable.
* **Strict Evidentiary Integrity & Security:** Financial crime investigations require an unbroken, defensible chain of custody. The architecture must enforce strict Role-Based Access Control (RBAC), prevent unauthorized data mutation, and capture every system interaction within an immutable, append-only audit trail.
* **High Maintainability & Architectural Decoupling:** To prevent spaghetti code and support rapid feature iteration during a 16-week academic semester, the system must enforce strict boundaries between presentation, business logic, algorithmic computation, and database persistence layers.
* **Vertical Scalability & Resource Optimization:** Because Version 1 will be deployed on a single-node server or local developer laptop, the architecture must optimize memory consumption during batch CSV file ingestion and graph canvas rendering, preventing `OutOfMemoryError` (OOM) exceptions and database connection pool starvation.
* **Seamless Future Extensibility:** The application structure must allow future migration from relational SQL graph traversals to dedicated native graph databases (e.g., Neo4j), and transition from batch CSV ingestion to real-time event streaming (e.g., Apache Kafka), without requiring a complete rewrite of the core business logic or domain models.

---

## Step 2 — High-Level Architecture

FinTrace utilizes a **Multi-Layered Modular Monolithic Architecture**. The client layer communicates with the server via RESTful JSON endpoints and secure HTTP web views. The backend architecture isolates cross-cutting concerns (security, audit logging, error handling) from core domain services (entity resolution, link analysis, case management).

```
+---------------------------------------------------------------------------------------------------+
|                                      CLIENT PRESENTATION LAYER                                    |
|   +--------------------------+  +---------------------------+  +------------------------------+   |
|   |  Web Browser (HTML5/CSS) |  | Vis.js / Cytoscape.js     |  | Chart.js / Bootstrap 5 UI    |   |
|   |  (JSP / Thymeleaf Views) |  | (Interactive Graph Canvas)|  | (Dashboards & Timelines)     |   |
|   +--------------------------+  +---------------------------+  +------------------------------+   |
+--------------------------------------------------▲------------------------------------------------+
                                                   │ HTTPS / REST JSON / AJAX
                                                   ▼
+---------------------------------------------------------------------------------------------------+
|                                       SPRING BOOT API GATEWAY                                     |
|   +-------------------------------------------------------------------------------------------+   |
|   | Spring Security Filter Chain (JWT Auth, RBAC Authorization, CSRF Protection, CORS Filter) |   |
|   +-------------------------------------------------------------------------------------------+   |
+--------------------------------------------------▲------------------------------------------------+
                                                   │
                                                   ▼
+---------------------------------------------------------------------------------------------------+
|                                      APPLICATION CONTROLLER LAYER                                 |
|   +--------------------+  +-------------------+  +---------------------+  +-------------------+   |
|   | IngestionController|  | ResolutionControl |  | InvestigationControl|  | ReportingControl  |   |
|   +--------------------+  +-------------------+  +---------------------+  +-------------------+   |
+--------------------------------------------------▲------------------------------------------------+
                                                   │ DTOs & Validation
                                                   ▼
+---------------------------------------------------------------------------------------------------+
|                                       BUSINESS SERVICE LAYER                                      |
|   +--------------------+  +-------------------+  +---------------------+  +-------------------+   |
|   | BatchIngestionServ |  | EntityResolveServ |  | GraphTraversalServ  |  | SarExportService  |   |
|   +--------------------+  +-------------------+  +---------------------+  +-------------------+   |
|                                                                                                   |
|   +-------------------------------------------------------------------------------------------+   |
|   | Cross-Cutting Infrastructure: AuditLogService | NotificationService | SecurityContextHolder |   |
|   +-------------------------------------------------------------------------------------------+   |
+--------------------------------------------------▲------------------------------------------------+
                                                   │ Domain Entities & JPA Specifications
                                                   ▼
+---------------------------------------------------------------------------------------------------+
|                                      DATA ACCESS / REPOSITORY LAYER                               |
|   +-------------------------------------------------------------------------------------------+   |
|   | Spring Data JPA Repositories | Hibernate ORM | Custom Recursive CTE Queries | HikariCP Pool|   |
|   +-------------------------------------------------------------------------------------------+   |
+--------------------------------------------------▲------------------------------------------------+
                                                   │ JDBC / SQL
                                                   ▼
+---------------------------------------------------------------------------------------------------+
|                                    PERSISTENCE & STORAGE LAYER                                    |
|   +---------------------------------------------+     +---------------------------------------+   |
|   |               MySQL 8.0 Database            |     |        Local File System Storage      |   |
|   |  (Normalized 3NF Tables, Indexes, Staging)  |     |  (Uploaded CSVs, Tagged Case Evidences|   |
|   +---------------------------------------------+     +---------------------------------------+   |
+---------------------------------------------------------------------------------------------------+

```

---

## Step 3 — Architecture Style Evaluation & Selection

To determine the most effective architectural style for FinTrace, four primary enterprise software paradigms were evaluated against the project's technical requirements and academic delivery constraints.

| Architecture Style | Description | Strengths | Weaknesses | Suitability for Version 1 |
| --- | --- | --- | --- | --- |
| **Monolithic** | A single, tightly coupled deployment unit containing all UI, business logic, and database access code within one shared namespace. | Simple to develop, test, and deploy; zero inter-process communication latency; minimal DevOps overhead. | High risk of spaghetti code; changes in one module can inadvertently break unrelated components; difficult to scale independent features. | **Low** (Violates enterprise modularity goals) |
| **Modular Monolith** | A single deployment unit internally segregated into strict, highly cohesive, loosely coupled domain modules with explicit API interfaces. | Combines the simplicity of single-node deployment with strict enterprise separation of concerns; easy to debug and refactor; clear evolutionary path to microservices. | Requires strict developer discipline to prevent cross-module boundary leakage; scales vertically as a single unit. | **Optimal** (Ideal balance of quality and feasibility) |
| **Microservices** | A distributed suite of independently deployable, small services communicating over network protocols (REST/gRPC/Kafka). | Independent horizontal scalability; technology agnostic per service; fault isolation across modules. | Extremely high operational complexity; requires API gateways, service discovery, distributed tracing, and complex eventual consistency management. | **Low** (Unachievable for a solo student in 16 weeks) |
| **Hybrid (Serverless + Monolith)** | A core monolith supplemented by cloud-native serverless functions (AWS Lambda) for heavy background tasks like batch data ingestion. | Excellent burst scalability for resource-intensive asynchronous data processing; cost-effective. | Introduces cloud vendor lock-in; requires active internet cloud infrastructure; complicates local development and testing. | **Moderate** (Unnecessary cloud dependency for Version 1) |

### Justification for Selected Style: The Modular Monolith

The **Modular Monolith** is the definitive choice for FinTrace Version 1. Attempting to build a microservices architecture alone within a single semester introduces severe infrastructure overhead (Kubernetes, Eureka, Kafka, Zipkin) that detracts from implementing core domain algorithms like Levenshtein matching and graph traversals. Conversely, a traditional unstructured monolith leads to unmaintainable code that fails to impress technical recruiters.

The Modular Monolith provides the exact structure used by modern enterprise product engineering teams: every functional domain (Authentication, Ingestion, Resolution, Case Management) resides within its own strict package hierarchy, communicating with other modules exclusively through public Java interfaces and Service-level Data Transfer Objects (DTOs). This ensures enterprise code quality, sub-second in-memory method execution, simple single-JAR deployment, and a seamless migration path to distributed microservices in Version 3.

---

## Step 4 — Technology Stack Recommendation

The technology stack is assembled using stable, industry-standard, open-source Java Full Stack tools that align with your coursework while delivering enterprise-grade performance.

| Category | Recommended Technology | Why It Was Chosen | Key Alternatives Evaluated | Advantages | Disadvantages |
| --- | --- | --- | --- | --- | --- |
| **Backend Framework** | **Spring Boot 3.x** (Java 17+) | Industry standard for Java enterprise software; excellent dependency injection, embedded Tomcat server, and rapid scaffolding. | Quarkus, Micronaut, Jakarta EE | Massive ecosystem, robust documentation, out-of-the-box REST and security features. | Slightly higher baseline memory consumption than compiled frameworks like Quarkus. |
| **Frontend Presentation** | **Thymeleaf + Bootstrap 5 + ES6 JavaScript** | Aligns with Java full-stack curriculum; eliminates complex separate Node.js/Webpack frontend build pipelines while supporting dynamic server-side rendering. | Angular, React, Vue.js, JSP | Seamless integration with Spring MVC, rapid UI layout prototyping, zero CORS or separate port configuration. | Lacks the fluid client-side state management of modern Single Page Applications (SPAs). |
| **Relational Database** | **MySQL 8.0 Community Server** | Reliable, ACID-compliant relational database with robust support for Common Table Expressions (CTEs) required for graph queries. | PostgreSQL, MariaDB | Widely supported, excellent indexing capabilities, high familiarity from coursework. | Lacks the native recursive graph optimization found in dedicated graph databases. |
| **ORM / Data Access** | **Spring Data JPA + Hibernate ORM** | Simplifies database interactions via automated repository proxy creation while allowing native SQL queries for complex analytics. | MyBatis, JOOQ, Plain JDBC | Eliminates boilerplate CRUD SQL; provides automatic dirty checking and transaction wrapping. | Poorly optimized HQL queries can trigger the "N+1 select problem" if lazy loading is ignored. |
| **Authentication & Security** | **Spring Security 6 + JSON Web Tokens (JWT)** | Provides robust, stateless authentication and fine-grained Role-Based Access Control (RBAC) at the controller and method levels. | Apache Shiro, Keycloak, OAuth2 SSO | Industry-standard security filter chain, built-in protection against session fixation and CSRF. | Steep initial configuration learning curve for custom filter chains. |
| **Build Tool** | **Apache Maven** | Standard Java project management tool with structured POM dependency management and clear build lifecycle phases. | Gradle | Explicit, XML-based configuration; universal IDE support; stable dependency resolution. | Verbose build files compared to Gradle's concise Groovy/Kotlin DSL. |
| **Version Control** | **Git (GitHub / GitLab)** | Essential for modern software engineering; provides version tracking, branching strategies, and codebase backup. | Apache Subversion (SVN) | Distributed architecture, branching/merging flexibility, industry standard. | Requires discipline to maintain clean commit histories and semantic branching. |
| **Unit & Integration Testing** | **JUnit 5 (Jupiter) + Mockito + Spring Boot Test** | The definitive testing stack for Java; enables isolated mock testing of business logic and full Spring application context integration tests. | TestNG, EasyMock | Excellent annotation support (`@MockBean`, `@Test`), seamless IDE and Maven integration. | Integration tests spinning up full Spring contexts can be slow to execute. |
| **Deployment & Hosting** | **Embedded Tomcat (JAR) + Linux VPS (Ubuntu)** | Simplifies deployment into a single executable `java -jar` artifact running behind a web server. | Apache Tomcat (WAR deployment), Heroku | No standalone application server configuration required; simple process management via `systemd`. | Requires manual SSL certificate configuration and process monitoring on raw VPS. |
| **Logging Framework** | **SLF4J + Logback** | The default, highly optimized logging implementation integrated into Spring Boot, supporting asynchronous log appending and file rolling. | Log4j2, Apache Commons Logging | Zero configuration overhead, fast I/O performance, flexible XML/YAML configuration for file archives. | Incorrect log level settings in production can quickly consume server disk space. |
| **API Documentation** | **SpringDoc OpenAPI 3 (Swagger UI)** | Automatically generates interactive HTML API documentation directly from Spring REST controller annotations. | Postman Collections, RAML | Live interactive API endpoint testing, automated schema generation, zero manual documentation drift. | Requires clean code annotations to prevent cluttered UI output. |
| **Containerization** | **Docker + Docker Compose** | Packages the application, database, and configurations into isolated containers, ensuring identical behavior across dev and production. | Podman, Vagrant | Eliminates "it works on my machine" errors; simplifies multi-service local deployment. | Requires containerization knowledge and virtual network port mapping. |
| **Graph Visualizer Lib** | **Vis.js (Network Module)** | Lightweight, highly customizable browser JavaScript library optimized for rendering interactive nodes and edges using HTML5 Canvas. | Cytoscape.js, D3.js | Excellent drag-and-drop physics simulation, easy JSON data binding, handles up to 300 nodes smoothly. | Heavy DOM/Canvas rendering can cause frame drops if network nodes exceed 500 without clustering. |
| **Dashboard & Charting** | **Chart.js** | Simple, clean HTML5 Canvas charting library for rendering operational risk heatmaps and crime typology breakdowns. | ApexCharts, Highcharts | Responsive layouts, animated transitions, minimal JavaScript footprint. | Lacks deep 3D or specialized financial candlestick plotting capabilities. |
| **PDF Report Generation** | **OpenPDF (LibrePDF / iText fork)** | Java library for programmatically generating clean, tabular PDF documents for Suspicious Activity Reports (SARs). | JasperReports, Apache PDFBox | Lightweight, pure Java implementation, no external report design studio dependencies required. | Requires manual X/Y coordinate or tabular layout coding for complex document designs. |
| **Connection Pooling** | **HikariCP** | The default, zero-overhead high-performance JDBC connection pool integrated into Spring Boot. | Apache DBCP2, C3P0 | Extremely fast connection acquisition, low memory footprint, robust connection leak detection. | Requires careful pool sizing to avoid database thread starvation under heavy concurrency. |

---

## Step 5 — Layered Architecture Design

FinTrace enforces a strict 9-layer architectural boundary. To guarantee high maintainability, dependencies point strictly downward: upper layers can call lower layers, but lower layers must never reference or depend on upper layers.

```
[Presentation Layer]       HTML5, CSS3, Bootstrap 5, Vis.js, Chart.js, Thymeleaf/JSP Views
        │
        ▼
[Controller Layer]         Spring MVC @RestController / @Controller, DTO Unmarshalling, Input Validation
        │
        ▼
[Security Layer]           Spring Security Filter Chain, JWT Authentication, RBAC Method Interceptors
        │
        ▼
[Service Layer]            @Service Orchestration, Transactional Boundaries (@Transactional), Business Rules
        │
        ▼
[Business/Algo Layer]      Domain Logic, Levenshtein Distance Calculation, N-Hop Traversal Algorithms
        │
        ▼
[Repository Layer]         Spring Data JPA @Repository, Hibernate ORM, Custom SQL/CTE Query Execution
        │
        ▼
[Database Layer]           MySQL 8.0 Relational Engine, Tables, Composite Indexes, Staging Schemas
        │
        ▼
[Infrastructure Layer]     File Storage Engine (CSV/PDFs), Email/Notification Senders, Batch Readers
        │
        ▼
[Utility Layer]            Cross-Cutting Concerns: Encryption, Date Formatters, String Sanitizers, Constants

```

### Layer Responsibilities & Inter-Layer Communication Rules

1. **Presentation Layer:** Responsibilities are strictly limited to rendering UI layouts, capturing user input, and executing asynchronous AJAX requests via JavaScript Fetch API. It never contains SQL queries or business calculations.
2. **Controller Layer:** Acts as the HTTP traffic coordinator. It validates incoming request JSON payloads using Jakarta Bean Validation (`@Valid`, `@NotNull`), translates HTTP parameters into Data Transfer Objects (DTOs), invokes the appropriate Service layer method, and returns structured `ResponseEntity<ApiResponse<T>>` objects. Controllers never interact directly with Repositories.
3. **Security Layer:** Intercepts every HTTP request before it reaches the Controller. It verifies JWT signatures, extracts user roles, enforces CORS/CSRF rules, and blocks unauthorized requests with `401 Unauthorized` or `403 Forbidden` statuses.
4. **Service Layer:** The operational heart of the application. It orchestrates multi-step workflows, manages database transaction boundaries using `@Transactional`, and coordinates data exchange between specialized domain algorithms and Repositories.
5. **Business / Algorithmic Layer:** Contains pure Java domain logic decoupled from Spring infrastructure. This layer houses the mathematical algorithms: the Levenshtein string distance similarity calculator, identity scoring evaluators, and the cycle-detection logic for network graph traversals.
6. **Repository Layer:** Abstracts all database persistence. It utilizes Spring Data JPA method naming conventions for standard CRUD operations and executes custom `@Query` native SQL statements for recursive Common Table Expression (CTE) graph queries.
7. **Database Layer:** The relational MySQL engine responsible for data storage, enforcing schema constraints, foreign key referential integrity, and executing database indexing.
8. **Infrastructure Layer:** Handles external system integrations, including reading raw batch CSV files from the local filesystem, streaming generated SAR PDF documents to output streams, and managing system notification dispatchers.
9. **Utility Layer:** A cross-cutting support layer accessible by Service, Controller, and Infrastructure layers. It houses stateless static utilities: Bcrypt password encoders, SHA-256 file hashers, regex string scrubbers, and application-wide constants.

---

## Step 6 — Module Breakdown

To maintain the Modular Monolith style, the codebase is segregated into 12 functional domain modules. Each module encapsulates its own services, repositories, and domain models, exposing only public service interfaces to neighboring modules.

```
+---------------------------------------------------------------------------------------------------+
|                                      FINTRACE DOMAIN MODULES                                      |
|                                                                                                   |
|   +-----------------------+  +-----------------------+  +-----------------------+                 |
|   |   Authentication &    |  |    Data Ingestion &   |  |  Algorithmic Entity   |                 |
|   |    Security Module    |  |    Staging Module     |  |   Resolution Module   |                 |
|   +-----------------------+  +-----------------------+  +-----------------------+                 |
|               │                          │                          │                             |
|               ▼                          ▼                          ▼                             |
|   +-----------------------+  +-----------------------+  +-----------------------+                 |
|   |  Relationship Graph   |  | Chronological Event   |  |   Case Management &   |                 |
|   |    Analysis Module    |  |    Timeline Module    |  |  Evidence Repository  |                 |
|   +-----------------------+  +-----------------------+  +-----------------------+                 |
|               │                          │                          │                             |
|               ▼                          ▼                          ▼                             |
|   +-----------------------+  +-----------------------+  +-----------------------+                 |
|   |     Global Search &   |  | Executive Dashboard & |  | Standardized Regulatory|                |
|   |   Filtering Module    |  |    Analytics Module   |  |   SAR Export Module   |                 |
|   +-----------------------+  +-----------------------+  +-----------------------+                 |
|               │                          │                          │                             |
|               ▼                          ▼                          ▼                             |
|   +-----------------------+  +-----------------------+  +-----------------------+                 |
|   |   Immutable System    |  |  System Administration|  | User Workspace Theme  |                 |
|   |   Audit Log Module    |  |  & Threshold Config   |  |  & Settings Module    |                 |
|   +-----------------------+  +-----------------------+  +-----------------------+                 |
+---------------------------------------------------------------------------------------------------+

```

### Module Specifications

* **1. Authentication & Security Module:**
* *Purpose:* Handles identity verification, token issuance, and access control.
* *Responsibilities:* User login/logout, JWT generation and validation, password encryption, session inactivity timeout enforcement, and role-based route protection.
* *Dependencies:* Utility Module, Audit Log Module.
* *Future Expansion:* Integration with enterprise Active Directory / LDAP and OAuth2 OpenID Connect (OIDC) Single Sign-On.


* **2. Data Ingestion & Staging Module:**
* *Purpose:* Imports and validates external financial ledgers without corrupting core data tables.
* *Responsibilities:* Multi-part CSV/JSON file uploading, column-to-schema visual mapping, stream-based file parsing, data type validation, staging table insertion, and error logging.
* *Dependencies:* Utility Module, Audit Log Module, Algorithmic Entity Resolution Module.
* *Future Expansion:* Replacing batch CSV uploads with real-time payment gateway event streaming via Apache Kafka message brokers.


* **3. Algorithmic Entity Resolution Module:**
* *Purpose:* Uncovers hidden identities and consolidates duplicate customer profiles.
* *Responsibilities:* Executing Levenshtein distance string comparisons across demographic attributes, calculating weighted confidence scores ($0\% - 100\%$), managing the human-in-the-loop Analyst Review Queue ($70\% - 89\%$), and executing automated Golden Record merges ($\ge 90\%$).
* *Dependencies:* Case Management Module, Audit Log Module.
* *Future Expansion:* Implementing Graph Neural Networks (GNNs) and Python machine learning microservices for probabilistic identity matching.


* **4. Relationship Graph Analysis Module:**
* *Purpose:* Visualizes multi-hop financial connections and shell company topologies.
* *Responsibilities:* Translating relational foreign keys into node/edge graph structures, executing recursive N-hop database queries (up to 3 degrees), filtering edges by date/monetary value, formatting data for Vis.js canvas rendering, and saving visual graph snapshots to case folders.
* *Dependencies:* Case Management Module, Audit Log Module.
* *Future Expansion:* Migrating the underlying relationship query engine from MySQL recursive CTEs to native Neo4j graph databases.


* **5. Chronological Event Timeline Module:**
* *Purpose:* Reconstructs the exact sequence of historical transactions and profile modifications.
* *Responsibilities:* Aggregating multi-source timestamps, rendering interactive horizontal timeline data, executing automated structuring/smurfing detection rules (e.g., flagging consecutive cash deposits just below statutory limits within 48 hours), and synchronizing side-by-side entity comparisons.
* *Dependencies:* Case Management Module, Audit Log Module.
* *Future Expansion:* Adding predictive time-series forecasting to anticipate future structuring periods.


* **6. Case Management & Evidence Repository Module:**
* *Purpose:* Provides a collaborative, state-governed workspace for formal crime investigations.
* *Responsibilities:* Managing investigation dossiers, enforcing the linear state machine (`New` $\rightarrow$ `Under Investigation` $\rightarrow$ `Pending Review` $\rightarrow$ `Approved/Closed`), tagging database records as evidence, storing uploaded PDF files, and logging timestamped investigator field notes.
* *Dependencies:* Notification Module, Audit Log Module, Standardized SAR Export Module.
* *Future Expansion:* Automated inter-case cross-referencing to alert analysts when shared suspects appear in independent case folders.


* **7. Global Search & Filtering Module:**
* *Purpose:* Enables rapid discovery of entities, transactions, and historical cases.
* *Responsibilities:* Parsing compound boolean search strings (`AND`, `OR`, `NOT`), executing multi-parameter indexed SQL queries (by date bounds, monetary limits, branch origins), and managing saved user search templates.
* *Dependencies:* Audit Log Module.
* *Future Expansion:* Implementing Elasticsearch or Apache Solr for full-text fuzzy document searching across unstructured case notes and PDF attachments.


* **8. Executive Dashboard & Analytics Module:**
* *Purpose:* Provides operational intelligence and risk exposure monitoring for leadership.
* *Responsibilities:* Aggregating system-wide KPIs (Active Cases, Pending Alerts, Avg Close Time), calculating financial crime typology distributions, and formatting data arrays for dynamic Chart.js rendering.
* *Dependencies:* Case Management Module, Algorithmic Entity Resolution Module.
* *Future Expansion:* Adding predictive institutional risk exposure modeling and branch-level threat heatmaps.


* **9. Standardized Regulatory SAR Export Module:**
* *Purpose:* Automates the compilation and export of legally compliance documents.
* *Responsibilities:* Extracting approved case demographics, transaction schedules, and graph snapshots; populating official regulatory report templates; generating read-only, branded PDF documents; and embedding SHA-256 cryptographic verification hashes into file footers.
* *Dependencies:* Case Management Module, Audit Log Module, Utility Module.
* *Future Expansion:* Direct, zero-click automated XML data transmission to government Financial Intelligence Unit (FIU) regulatory APIs.


* **10. Immutable System Audit Log Module:**
* *Purpose:* Maintains an unbroken, legally defensible evidentiary chain of custody.
* *Responsibilities:* Intercepting cross-module actions via Spring AOP, recording append-only timestamped activity logs (logins, uploads, merges, status changes, exports), and providing a read-only, filterable inspection interface for external auditors.
* *Dependencies:* None (Universal cross-cutting infrastructure).
* *Future Expansion:* Writing audit records to an immutable blockchain or Write-Once-Read-Many (WORM) cloud storage vault.


* **11. System Administration & Threshold Configuration Module:**
* *Purpose:* Manages user provisioning and tunes algorithmic matching parameters.
* *Responsibilities:* Creating/disabling user accounts, assigning role permissions, configuring system-wide Levenshtein matching weights (e.g., Name 50%, Phone 30%, Address 20%), and adjusting auto-merge percentage thresholds.
* *Dependencies:* Authentication Module, Algorithmic Entity Resolution Module, Audit Log Module.
* *Future Expansion:* Granular Attribute-Based Access Control (ABAC) and dynamic system resource throttling.


* **12. User Workspace Theme & Settings Module:**
* *Purpose:* Optimizes analyst UI preferences and workspace comfort.
* *Responsibilities:* Managing user profile details, toggling WCAG 2.1 AAA compliant UI color schemes (Light Mode vs. High-Contrast Dark Mode), and updating personal contact notification preferences.
* *Dependencies:* Authentication Module.
* *Future Expansion:* Custom dashboard widget layout serialization and multi-monitor workspace configurations.



---

## Step 7 — Professional Folder Structure

The application follows a standard Maven directory layout, organized by technical layer within a unified root package `com.fintrace` to ensure clear separation of concerns.

```
fintrace-platform/
│
├── pom.xml                                      # Maven dependency & build configuration
├── README.md                                    # Project documentation & setup instructions
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── fintrace/
    │   │           ├── FinTraceApplication.java # Spring Boot main execution class
    │   │           │
    │   │           ├── config/                  # System & framework configurations
    │   │           │   ├── AppConfig.java       # General Spring bean definitions
    │   │           │   ├── AsyncConfig.java     # Thread pool configuration for batch ingestion
    │   │           │   ├── CacheConfig.java     # In-memory caching setup
    │   │           │   ├── WebMvcConfig.java    # CORS, resource handlers, view resolvers
    │   │           │   └── OpenApiConfig.java   # Swagger UI API documentation setup
    │   │           │
    │   │           ├── constants/               # System-wide immutable definitions
    │   │           │   ├── AppConstants.java    # General application constants & limits
    │   │           │   ├── ErrorCodes.java      # Standardized system error codes
    │   │           │   └── SecurityRoles.java   # RBAC role string definitions
    │   │           │
    │   │           ├── controller/              # Spring MVC HTTP request handlers
    │   │           │   ├── AuthController.java  # Login, logout, token refresh endpoints
    │   │           │   ├── IngestionController.java # CSV upload & schema mapping endpoints
    │   │           │   ├── ResolutionController.java# Deduping review & merge endpoints
    │   │           │   ├── GraphController.java # Network relationship traversal endpoints
    │   │           │   ├── TimelineController.java  # Chronological event & structuring endpoints
    │   │           │   ├── CaseController.java  # Investigation case & note management
    │   │           │   ├── SearchController.java# Global boolean search & filter endpoints
    │   │           │   ├── DashboardController.java # Executive KPI & analytics endpoints
    │   │           │   ├── ExportController.java# Regulatory SAR PDF/CSV export endpoints
    │   │           │   ├── AuditController.java # Read-only auditor inspection endpoints
    │   │           │   └── AdminController.java # User provisioning & threshold config
    │   │           │
    │   │           ├── dto/                     # Data Transfer Objects (Request/Response)
    │   │           │   ├── request/             # Incoming API payload containers
    │   │           │   ├── response/            # Outgoing API payload containers
    │   │           │   └── common/              # Shared pagination & wrapper DTOs
    │   │           │
    │   │           ├── entity/                  # JPA / Hibernate database domain models
    │   │           │   ├── User.java            # System user accounts & roles
    │   │           │   ├── CustomerProfile.java # Golden customer demographic records
    │   │           │   ├── EntityAlias.java     # Merged historical alias records
    │   │           │   ├── BankAccount.java     # Customer financial accounts
    │   │           │   ├── TransactionLog.java  # Individual financial transactions
    │   │           │   ├── EntityMatchCandidate.java # Algorithmic deduping pairs
    │   │           │   ├── InvestigationCase.java    # Formal crime investigation folders
    │   │           │   ├── CaseEvidence.java    # Tagged transactions & uploaded files
    │   │           │   ├── CaseNote.java        # Timestamped investigator field notes
    │   │           │   ├── SystemAuditLog.java  # Immutable system action logs
    │   │           │   └── SystemThreshold.java # Algorithmic matching weight rules
    │   │           │
    │   │           ├── exception/               # Custom exception hierarchy & handlers
    │   │           │   ├── GlobalExceptionHandler.java # @ControllerAdvice centralized handler
    │   │           │   ├── ResourceNotFoundException.java
    │   │           │   ├── UnauthorizedAccessException.java
    │   │           │   ├── DataIngestionException.java
    │   │           │   ├── EntityResolutionException.java
    │   │           │   └── CaseWorkflowException.java
    │   │           │
    │   │           ├── mapper/                  # Entity-to-DTO conversion logic
    │   │           │   ├── UserMapper.java      # MapStruct / manual mapper implementations
    │   │           │   ├── CustomerMapper.java
    │   │           │   ├── CaseMapper.java
    │   │           │   └── TransactionMapper.java
    │   │           │
    │   │           ├── repository/              # Spring Data JPA database interfaces
    │   │           │   ├── UserRepository.java
    │   │           │   ├── CustomerProfileRepository.java
    │   │           │   ├── TransactionLogRepository.java # Houses custom CTE graph queries
    │   │           │   ├── EntityMatchCandidateRepository.java
    │   │           │   ├── InvestigationCaseRepository.java
    │   │           │   ├── SystemAuditLogRepository.java
    │   │           │   └── SystemThresholdRepository.java
    │   │           │
    │   │           ├── security/                # Spring Security & JWT components
    │   │           │   ├── JwtAuthenticationFilter.java # Intercepts & validates JWT headers
    │   │           │   ├── JwtTokenProvider.java        # Generates & verifies JWT tokens
    │   │           │   ├── CustomUserDetailsService.java# Loads user security profiles from DB
    │   │           │   ├── SecurityConfig.java          # Security filter chain & CORS rules
    │   │           │   └── RestAuthenticationEntryPoint.java # Handles 401 unauthorized errors
    │   │           │
    │   │           ├── service/                 # Core business logic & transaction orchestration
    │   │           │   ├── interface/           # Public service contracts
    │   │           │   └── impl/                # Implementation classes (@Service)
    │   │           │       ├── AuthService.java
    │   │           │       ├── IngestionService.java    # Chunked CSV stream processing
    │   │           │       ├── ResolutionService.java   # Deduping queue & auto-merge logic
    │   │           │       ├── GraphTraversalService.java# N-hop network expansion logic
    │   │           │       ├── TimelineService.java     # Structuring / smurfing rule engine
    │   │           │       ├── CaseManagementService.java# State machine workflow enforcement
    │   │           │       ├── SearchService.java       # Boolean search & filter execution
    │   │           │       ├── DashboardService.java    # KPI & analytical chart aggregations
    │   │           │       ├── SarExportService.java    # PDF report generation & SHA hashing
    │   │           │       ├── AuditLogService.java     # Asynchronous audit log writing
    │   │           │       └── AdminService.java        # User provisioning & parameter tuning
    │   │           │
    │   │           ├── utils/                   # Stateless helper utilities & math algorithms
    │   │           │   ├── LevenshteinDistanceUtil.java # String similarity calculation math
    │   │           │   ├── CsvParserUtil.java           # Multi-format ledger file parsing
    │   │           │   ├── PdfGeneratorUtil.java        # OpenPDF document structuring
    │   │           │   ├── CryptoUtil.java              # SHA-256 file hashing & verification
    │   │           │   └── DateValidationUtil.java      # Multi-format timestamp normalization
    │   │           │
    │   │           └── validation/              # Custom Bean Validation annotations & validators
    │   │               ├── ValidNationalId.java
    │   │               ├── ValidNationalIdValidator.java
    │   │               ├── ValidFileExtension.java
    │   │               └── ValidFileExtensionValidator.java
    │   │
    │   └── resources/
    │       ├── application.properties               # Default Spring Boot configurations
    │       ├── application-dev.properties           # Local developer database & logging setup
    │       ├── application-prod.properties          # Production server configurations
    │       ├── logback-spring.xml                   # Logging rolling file & console rules
    │       ├── static/                              # Static web assets (CSS, JS, Images)
    │       │   ├── css/
    │       │   │   ├── bootstrap.min.css
    │       │   │   └── fintrace-custom.css          # Dark mode & custom UI layout rules
    │       │   ├── js/
    │       │   │   ├── vis-network.min.js           # Vis.js graph rendering library
    │       │   │   ├── chart.min.js                 # Chart.js analytical library
    │       │   │   ├── fintrace-graph.js            # Custom graph canvas interaction logic
    │       │   │   └── fintrace-app.js              # Global AJAX & UI state management
    │       │   └── images/
    │       │       └── fintrace-logo.png
    │       │
    │       └── templates/                           # Thymeleaf / JSP web presentation views
    │           ├── fragments/                       # Shared UI headers, footers, navigation
    │           ├── auth/
    │           │   └── login.html                   # Secure login view
    │           ├── dashboard/
    │           │   └── index.html                   # Executive KPI & risk heatmap view
    │           ├── ingestion/
    │           │   └── upload.html                  # CSV dropzone & schema mapping view
    │           ├── resolution/
    │           │   └── queue.html                   # Side-by-side entity deduping review view
    │           ├── investigation/
    │           │   ├── graph-workspace.html         # Interactive 2D network graph visualizer
    │           │   ├── timeline-workspace.html      # Chronological timeline & alert view
    │           │   └── case-dossier.html            # Collaborative case note & evidence view
    │           ├── audit/
    │           │   └── inspection.html              # Read-only historical audit log table
    │           └── admin/
    │               └── settings.html                # User provisioning & matching sliders
    │
    └── test/                                    # Automated JUnit 5 & Mockito test suites
        └── java/
            └── com/
                └── fintrace/
                    ├── service/
                    │   ├── ResolutionServiceTest.java   # Tests Levenshtein math & merge rules
                    │   ├── GraphTraversalServiceTest.java# Tests N-hop traversal & cycle detection
                    │   └── CaseManagementServiceTest.java# Tests state machine restrictions
                    └── controller/
                        └── AuthControllerTest.java      # Tests JWT issuance & security filters

```

---

## Step 8 — Relational Database Design

The database schema is designed in **3rd Normal Form (3NF)** to ensure referential integrity, eliminate data redundancy, and support complex financial network querying. It utilizes integer surrogate primary keys (`BIGINT AUTO_INCREMENT`) for high indexing performance and explicit foreign key constraints.

```
+---------------------------------------------------------------------------------------------------+
|                                 FINTRACE RELATIONAL DATABASE SCHEMA                               |
|                                                                                                   |
|   +--------------------+     +------------------------+     +---------------------------------+   |
|   |    system_users    |     |    customer_profiles   |     |      entity_match_candidates    |   |
|   +--------------------+     +------------------------+     +---------------------------------+   |
|   | PK user_id         |     | PK customer_id         |     | PK candidate_id                 |   |
|   |    email (UNIQUE)  |     |    national_id (UNIQUE)|     | FK source_customer_id           |   |
|   |    password_hash   |     |    first_name          |     | FK target_customer_id           |   |
|   |    full_name       |     |    last_name           |     |    confidence_score             |   |
|   |    role            |     |    phone_number        |     |    match_status                 |   |
|   |    is_active       |     |    email_address       |     |    reviewed_by_user_id          |   |
|   |    created_at      |     |    physical_address    |     |    created_at                   |   |
|   +--------------------+     |    is_golden_record    |     +---------------------------------+   |
|              │               |    created_at          |                                           |
|              │               +------------------------+                                           |
|              │                           │ 1                                                      |
|              │                           │                                                        |
|              │                           ▼ N                                                      |
|              │               +------------------------+     +---------------------------------+   |
|              │               |      entity_aliases    |     |         bank_accounts           |   |
|              │               +------------------------+     +---------------------------------+   |
|              │               | PK alias_id            |     | PK account_id                   |   |
|              │               | FK golden_customer_id  |     | FK customer_id                  |   |
|              │               |    alias_first_name    |     |    account_number (UNIQUE)      |   |
|              │               |    alias_last_name     |     |    branch_code                  |   |
|              │               |    merged_at           |     |    account_type                 |   |
|              │               +------------------------+     |    created_at                   |   |
|              │                                              +---------------------------------+   |
|              │                                                          │ 1                       |
|              │                                                          │                         |
|              │                                                          ▼ N (Sender & Receiver)   |
|              │                                              +---------------------------------+   |
|              │                                              |        transaction_logs         |   |
|              │                                              +---------------------------------+   |
|              │                                              | PK transaction_id               |   |
|              │                                              |    transaction_reference(UNIQUE)|   |
|              │                                              | FK sender_account_id            |   |
|              │                                              | FK receiver_account_id          |   |
|              │                                              |    amount                       |   |
|              │                                              |    timestamp                    |   |
|              │                                              |    transaction_type             |   |
|              │                                              |    ingestion_batch_id           |   |
|              │                                              +---------------------------------+   |
|              │                                                          │ 1                       |
|              ▼ 1                                                        │                         |
|   +--------------------+     +------------------------+                 ▼ N                       |
|   | investigation_cases| 1   |     case_evidences     | N   +---------------------------------+   |
|   +--------------------+────►+------------------------+◄────+  case_evidence_transactions     |   |
|   | PK case_id         |     | PK evidence_id         |     +---------------------------------+   |
|   |    case_reference  |     | FK case_id             |     | PK/FK evidence_id               |   |
|   |    title           |     |    evidence_type       |     | PK/FK transaction_id            |   |
|   |    priority        |     |    file_path           |     +---------------------------------+   |
|   |    status          |     |    description         |                                           |
|   | FK assigned_user_id|     | FK added_by_user_id    |     +---------------------------------+   |
|   |    sar_approved_at |     |    added_at            |     |        system_audit_logs        |   |
|   |    created_at      |     +------------------------+     +---------------------------------+   |
|   +--------------------+                 ▲                  | PK log_id                       |   |
|              │ 1                         │                  |    timestamp                    |   |
|              │                           │                  | FK user_id                      |   |
|              ▼ N                         │                  |    action_type                  |   |
|   +--------------------+                 │                  |    target_entity_type           |   |
|   |     case_notes     |                 │                  |    target_record_id             |   |
|   +--------------------+                 │                  |    ip_address                   |   |
|   | PK note_id         |                 │                  |    payload_before               |   |
|   | FK case_id         |                 │                  |    payload_after                |   |
|   | FK author_user_id  |                 │                  +---------------------------------+   |
|   |    note_text       |                 │                                                        |
|   |    created_at      |                 │                  +---------------------------------+   |
|   +--------------------+                 │                  |        system_thresholds        |   |
|                                          │                  +---------------------------------+   |
|                                          │                  | PK threshold_id                 |   |
|                                          │                  |    config_key (UNIQUE)          |   |
|                                          │                  |    config_value                 |   |
|                                          │                  |    description                  |   |
|                                          │                  |    updated_at                   |   |
|                                          │                  +---------------------------------+   |
+------------------------------------------┴--------------------------------------------------------+

```

### Table Specifications & Engineering Justifications

1. **`system_users`:** Stores platform login credentials and RBAC roles (`ADMIN`, `ANALYST`, `INVESTIGATOR`, `SUPERVISOR`, `OPERATOR`, `AUDITOR`).
* *Why it exists:* Required to enforce application security and track who executes specific system actions.


2. **`customer_profiles`:** Represents the golden, deduplicated customer demographic records (persons or corporate entities).
* *Why it exists:* Serves as the central entity node in link analysis graphs and the target for entity resolution deduplication.


3. **`entity_aliases`:** Stores historical name spellings, old contact details, and merged profile references linked to a golden customer profile.
* *Why it exists:* Preserves the historical chain of custody when two profiles are merged, ensuring investigators can see every alias an entity operated under.


4. **`bank_accounts`:** Links financial account numbers and bank branch codes directly to a customer profile. A customer can own multiple accounts ($1:N$).
* *Why it exists:* Abstracts financial accounts from personal identities, allowing link analysis to track when a single person moves money across multiple personal and business accounts.


5. **`transaction_logs`:** Houses individual financial transactions. Contains two foreign keys pointing to `bank_accounts`: `sender_account_id` and `receiver_account_id`.
* *Why it exists:* Formats financial data as directional edges ($Sender \rightarrow Receiver$), enabling recursive network graph queries and timeline sorting.


6. **`entity_match_candidates`:** Stores potential duplicate profile pairs identified by the background Levenshtein similarity algorithm, alongside their calculated percentage score and review status (`PENDING_REVIEW`, `AUTO_MERGED`, `MANUAL_MERGED`, `REJECTED`).
* *Why it exists:* Decouples heavy background algorithmic calculation from interactive UI review, providing the data store for the Analyst Resolution Review Queue.


7. **`investigation_cases`:** The primary container for formal crime investigations. Tracks case title, operational priority, assigned investigator, and status (`NEW`, `UNDER_INVESTIGATION`, `PENDING_REVIEW`, `APPROVED_CLOSED`).
* *Why it exists:* Manages the investigation state machine and groups related evidence into a single dossier for SAR report compilation.


8. **`case_evidences`:** Records visual graph snapshots, external PDF documents, and general evidentiary items attached to an investigation case.
* *Why it exists:* Stores file system paths and metadata for evidentiary attachments required during formal supervisory review.


9. **`case_evidence_transactions`:** A Many-to-Many ($M:N$) join table linking specific `transaction_logs` records to a `case_evidences` bundle.
* *Why it exists:* Allows investigators to tag discrete transaction rows as formal evidence without duplicating historical ledger rows in the database.


10. **`case_notes`:** Houses timestamped, collaborative field observations and analytical hypotheses written by investigators.
* *Why it exists:* Facilitates team collaboration and builds the narrative text required for government SAR filings.


11. **`system_audit_logs`:** An append-only, immutable security log recording every critical action (logins, uploads, merges, status updates, exports) with timestamps, user IDs, and before/after JSON payloads.
* *Why it exists:* Fulfills mandatory legal compliance by providing external auditors with an un-tamperable evidentiary chain of custody.


12. **`system_thresholds`:** Stores system-wide operational parameters (e.g., Levenshtein attribute weights, auto-merge percentage thresholds, structuring monetary limits).
* *Why it exists:* Externalizes algorithmic configuration from Java source code, allowing administrators to tune detection sensitivity via the UI without recompiling the application.



### Indexing, Soft Deletes, and Audit Fields Strategy

* **Indexing Strategy:** High-performance indexing is critical for sub-second graph traversal. Composite B-Tree indexes must be applied to:
* `transaction_logs(sender_account_id, timestamp)` and `transaction_logs(receiver_account_id, timestamp)`: Accelerates recursive N-hop graph traversals and chronological timeline sorting.
* `transaction_logs(amount, timestamp)`: Instantly identifies high-value transfers and structures smurfing patterns within specific date windows.
* `customer_profiles(last_name, first_name)` and `customer_profiles(phone_number)`: Optimizes initial candidate filtering during background algorithmic entity resolution.


* **Soft Deletes:** Physical `DELETE` SQL commands are strictly forbidden on domain tables (`customer_profiles`, `transaction_logs`, `investigation_cases`). Instead, tables include a boolean flag `is_deleted` (default `FALSE`). When an entity is purged or archived, the flag is set to `TRUE`, preserving historical database referential integrity for regulatory audits.
* **Universal Audit Fields:** Every table in the schema includes four mandatory audit columns populated automatically via JPA `@CreatedDate`, `@LastModifiedDate`, `@CreatedBy`, and `@LastModifiedBy` annotations: `created_at (TIMESTAMP)`, `updated_at (TIMESTAMP)`, `created_by (VARCHAR)`, and `updated_by (VARCHAR)`.

---

## Step 9 — API Architecture Design

The backend exposes a RESTful JSON API governed by strict HTTP standards. Endpoints are grouped by domain module, utilizing standard HTTP verbs (`GET`, `POST`, `PUT`, `DELETE`), consistent URI naming (plural nouns, kebab-case), and strict pagination/filtering structures.

```
+---------------------------------------------------------------------------------------------------+
|                                  REST API ARCHITECTURAL STANDARDS                                 |
|                                                                                                   |
|   Base URI: /api/v1/{module}/{resource}                                                           |
|                                                                                                   |
|   +-------------------------------------------------------------------------------------------+   |
|   |                               STANDARD API RESPONSE WRAPPER                               |   |
|   |  {                                                                                        |   |
|   |    "status": 200,                                                                         |   |
|   |    "success": true,                                                                       |   |
|   |    "message": "Network graph expanded successfully.",                                     |   |
|   |    "data": { ... payload ... },                                                           |   |
|   |    "timestamp": "2026-07-22T21:33:53Z"                                                    |   |
|   |  }                                                                                        |   |
|   +-------------------------------------------------------------------------------------------+   |
|                                                                                                   |
|   +-------------------------------------------------------------------------------------------+   |
|   |                              STANDARD PAGINATION METADATA                                 |   |
|   |  {                                                                                        |   |
|   |    "page": 0,                                                                             |   |
|   |    "size": 25,                                                                            |   |
|   |    "totalElements": 1420,                                                                 |   |
|   |    "totalPages": 57,                                                                      |   |
|   |    "last": false                                                                          |   |
|   |  }                                                                                        |   |
|   +-------------------------------------------------------------------------------------------+   |
+---------------------------------------------------------------------------------------------------+

```

### Module Endpoint Specifications

#### 1. Authentication Module (`/api/v1/auth`)

* `POST /api/v1/auth/login`: Authenticates user credentials and issues stateless JWT access and refresh tokens.
* `POST /api/v1/auth/refresh`: Issues a new JWT access token utilizing a valid refresh token.
* `POST /api/v1/auth/logout`: Invalidates the active session and logs the logout event.

#### 2. Data Ingestion Module (`/api/v1/ingestion`)

* `POST /api/v1/ingestion/upload`: Accepts `multipart/form-data` CSV/JSON file uploads, returns a temporary staging `batch_id` and initial row parsing preview. *(Auth: ADMIN, OPERATOR)*
* `POST /api/v1/ingestion/map-schema`: Accepts JSON mapping column headers to database fields and executes the batch insertion job. *(Auth: ADMIN, OPERATOR)*
* `GET /api/v1/ingestion/batches`: Retrieves a paginated history of all data import jobs, filterable by operator and status. *(Auth: ADMIN, OPERATOR)*

#### 3. Algorithmic Entity Resolution Module (`/api/v1/resolution`)

* `GET /api/v1/resolution/candidates`: Retrieves a paginated queue of pending entity match candidates scoring between $70\%$ and $89\%$. *(Auth: ANALYST, INVESTIGATOR, SUPERVISOR)*
* `POST /api/v1/resolution/merge`: Accepts a candidate ID and action (`APPROVE` or `REJECT`) to consolidate profiles or discard false positives. *(Auth: ANALYST, INVESTIGATOR)*
* `POST /api/v1/resolution/force-merge`: Accepts two distinct `customer_id` values and a mandatory narrative rationale to manually execute a profile merge. *(Auth: INVESTIGATOR, SUPERVISOR)*

#### 4. Relationship Graph Analysis Module (`/api/v1/network`)

* `GET /api/v1/network/traverse`: Evaluates a central `customer_id` and returns structured node/edge JSON arrays for Vis.js rendering.
* *Query Parameters:* `depth` (int, max 3), `minAmount` (decimal), `startDate` (ISO-8601), `endDate` (ISO-8601). *(Auth: ANALYST, INVESTIGATOR, SUPERVISOR)*


* `POST /api/v1/network/snapshot`: Captures a base64 canvas image string and saves it as visual evidence inside an active investigation case folder. *(Auth: INVESTIGATOR)*

#### 5. Chronological Event Timeline Module (`/api/v1/timeline`)

* `GET /api/v1/timeline/events`: Retrieves a chronological array of transactions, account creations, and profile modifications for selected entities.
* *Query Parameters:* `customerIds` (comma-separated BIGINTs), `startDate`, `endDate`, `alertOnly` (boolean). *(Auth: ANALYST, INVESTIGATOR)*


* `GET /api/v1/timeline/structuring-alerts`: Retrieves all automated structuring/smurfing alert clusters detected within the system over a specified timeframe. *(Auth: ANALYST, INVESTIGATOR)*

#### 6. Case Management Module (`/api/v1/cases`)

* `POST /api/v1/cases`: Initializes a new investigation case dossier. *(Auth: ANALYST, INVESTIGATOR)*
* `GET /api/v1/cases`: Retrieves a paginated list of active and closed cases, filterable by status, priority, and assigned investigator. *(Auth: ANALYST, INVESTIGATOR, SUPERVISOR)*
* `GET /api/v1/cases/{caseId}`: Retrieves full case dossier details, including attached evidence and notes. *(Auth: ANALYST, INVESTIGATOR, SUPERVISOR)*
* `PUT /api/v1/cases/{caseId}/status`: Transitions case workflow state (e.g., from `UNDER_INVESTIGATION` to `PENDING_REVIEW`). *(Auth: INVESTIGATOR, SUPERVISOR)*
* `POST /api/v1/cases/{caseId}/evidence`: Attaches a transaction ID or external PDF file to the case evidence repository. *(Auth: INVESTIGATOR)*
* `POST /api/v1/cases/{caseId}/notes`: Appends a timestamped investigator field note to the case dossier. *(Auth: ANALYST, INVESTIGATOR, SUPERVISOR)*

#### 7. Standardized SAR Export Module (`/api/v1/reports`)

* `POST /api/v1/reports/sar/{caseId}/generate`: Generates a pre-populated HTML/JSON preview of a Suspicious Activity Report for an approved case. *(Auth: INVESTIGATOR, SUPERVISOR)*
* `GET /api/v1/reports/sar/{caseId}/export`: Compiles and streams an encrypted, branded regulatory SAR PDF document with an embedded SHA-256 footer hash. *(Auth: SUPERVISOR, AUDITOR)*

#### 8. Immutable System Audit Log Module (`/api/v1/audit`)

* `GET /api/v1/audit/logs`: Retrieves a read-only, paginated table of historical system action logs.
* *Query Parameters:* `userId`, `actionType`, `startDate`, `endDate`, `targetId`. *(Auth: ADMIN, AUDITOR)*


* `GET /api/v1/audit/export`: Exports the currently filtered audit log result set into a verified CSV file. *(Auth: AUDITOR)*

---

## Step 10 — Authentication & Authorization Design

FinTrace implements stateless, token-based authentication using **Spring Security 6** and **JSON Web Tokens (JWT)**. This architecture eliminates server-side session memory consumption while providing fine-grained, method-level Role-Based Access Control (RBAC).

```
+---------------------------------------------------------------------------------------------------+
|                                   JWT AUTHENTICATION WORKFLOW                                     |
|                                                                                                   |
|   [Client Browser]                       [Spring Boot API Gateway]                   [MySQL DB]   |
|          │                                           │                                   │        |
|          │  1. POST /api/v1/auth/login               │                                   │        |
|          │     (email, password)                     │                                   │        |
|          ├──────────────────────────────────────────►│                                   │        |
|          │                                           │  2. Load User by Email            │        |
|          │                                           ├──────────────────────────────────►│        |
|          │                                           │                                   │        |
|          │                                           │  3. Return User & Bcrypt Hash     │        |
|          │                                           │◄──────────────────────────────────┤        |
|          │                                           │                                   │        |
|          │                                           │  4. Verify Bcrypt Password Math   │        |
|          │                                           │  5. Generate JWT Access Token     │        |
|          │                                           │     (Claims: userId, email, role) │        |
|          │  6. Return 200 OK + JWT Token             │                                   │        |
|          │◄──────────────────────────────────────────┤                                   │        |
|          │                                           │                                   │        |
|          │  7. GET /api/v1/network/traverse          │                                   │        |
|          │     Header: Authorization: Bearer <JWT>   │                                   │        |
|          ├──────────────────────────────────────────►│                                   │        |
|          │                                           │  8. JwtAuthenticationFilter       │        |
|          │                                           │     Intercepts & Verifies Signature        |
|          │                                           │  9. Extract Role -> Set SecContext│        |
|          │                                           │ 10. Check @PreAuthorize("hasRole")│        |
|          │                                           │ 11. Execute Controller & Return   │        |
|          │◄──────────────────────────────────────────┤     JSON Data Payload             │        |
+---------------------------------------------------------------------------------------------------+

```

### Security Specifications

* **Password Cryptography:** Passwords are never stored in plain text. They are salted and hashed using the **Bcrypt algorithm** with a work factor strength of 12 (`new BCryptPasswordEncoder(12)`).
* **JWT Token Architecture:** Access tokens are signed using HMAC-SHA256 (`HS256`) with a 256-bit secret key externalized in `application.properties`. Tokens have a strict expiration lifetime of **30 minutes**. A complementary Refresh Token (stored in an `HttpOnly`, `Secure` cookie with a 7-day expiration) allows seamless session renewal without re-entering credentials.
* **Account Protection & Lockout:** The `CustomUserDetailsService` tracks failed authentication attempts. If an account accumulates **5 consecutive failed login attempts** within a 15-minute window, the account is automatically locked (`is_active = FALSE`) for 30 minutes, mitigating brute-force dictionary attacks.
* **Method-Level RBAC Enforcement:** Security is enforced directly at the Service and Controller layers utilizing Spring Security's `@PreAuthorize` annotations:

| Role String | Allowed Module Access & Operational Permissions |
| --- | --- |
| `ROLE_ADMIN` | Full access to User Management, Algorithmic Threshold Configuration, Ingestion Pipelines, and Audit Log inspection. Cannot edit active investigation narratives or approve SAR exports. |
| `ROLE_ANALYST` | Access to automated Alert Triaging, Entity Resolution Review Queue, Preliminary Case Creation, and Basic Graph/Timeline viewing. Cannot approve formal SAR exports. |
| `ROLE_INVESTIGATOR` | All Analyst permissions plus deep-dive N-hop Graph Traversal, Evidence Tagging, Collaborative Note-taking, Case State transitions to `PENDING_REVIEW`, and SAR Draft generation. |
| `ROLE_SUPERVISOR` | All Investigator permissions plus Case Reassignment, Case State transitions to `APPROVED_CLOSED`, Digital Sign-Off application, and Formal SAR PDF Export execution. |
| `ROLE_OPERATOR` | Restricted exclusively to Data Ingestion file uploading, Schema Column Mapping, Staging Table purging, and Parsing Error Log review. No access to investigation dossiers or graphs. |
| `ROLE_AUDITOR` | Read-only inspection access across closed Investigation Cases, approved SAR PDF archives, Historical Timelines, and Immutable System Audit Logs. Zero write or edit permissions. |

---

## Step 11 — Design Patterns Mapping

FinTrace incorporates nine Gang of Four (GoF) and enterprise software design patterns into specific architectural layers to maximize maintainability, decouple components, and eliminate code duplication.

| Design Pattern | Category | Implementation Location in FinTrace Codebase | Engineering Justification |
| --- | --- | --- | --- |
| **Model-View-Controller (MVC)** | Architectural | `controller/`, `service/`, `templates/` (Thymeleaf/JSP views) | Separates HTTP request handling and presentation formatting from underlying business rules and database persistence. |
| **Repository Pattern** | Structural | `repository/` package (`Spring Data JPA Repositories`) | Abstracts low-level JDBC/SQL database interactions behind clean domain collection interfaces (`save()`, `findById()`, `findAll()`). |
| **Dependency Injection (DI)** | Creational | Throughout all Spring `@Service`, `@Controller`, and `@Component` classes via constructor injection | Decouples class dependencies, allowing Spring's Inversion of Control (IoC) container to manage object lifecycles and simplifying mock unit testing. |
| **Data Transfer Object (DTO)** | Structural | `dto/request/`, `dto/response/` packages | Prevents internal Hibernate database entity structures from leaking to the client web browser, reducing network payload size and protecting database schema internals. |
| **Strategy Pattern** | Behavioral | `service/impl/ResolutionService.java` (Algorithmic Matching Engine) | Allows dynamic runtime selection of different entity resolution calculation algorithms (e.g., switching between Levenshtein Distance, Jaro-Winkler, or Exact String Matching rules). |
| **Factory Pattern** | Creational | `utils/CsvParserUtil.java` (File Ingestion Engine) | Dynamically instantiates the appropriate file parser (CSV Parser vs. JSON Parser vs. Excel Parser) based on the uploaded file extension during batch data ingestion. |
| **Builder Pattern** | Creational | `entity/InvestigationCase.java`, `dto/response/ApiResponse.java` (Lombok `@Builder`) | Provides a clean, readable, and immutable fluent API for constructing complex domain objects with numerous optional parameters without writing cumbersome telescoping constructors. |
| **Observer Pattern** | Behavioral | `events/` package via Spring Application Events (`@EventListener`, `ApplicationEventPublisher`) | Decouples primary system actions from secondary side effects: e.g., when a case transitions to `APPROVED_CLOSED`, an event is published that asynchronously triggers audit log writing and supervisor email notification. |
| **Singleton Pattern** | Creational | Spring IoC Container Managed Beans (`@Service`, `@Repository`, `@Configuration`) | Ensures only a single, thread-safe instance of heavy stateless service classes (such as `GraphTraversalService` or `CryptoUtil`) exists in application memory, conserving server RAM. |

---

## Step 12 — Critical Data Flow Architecture

To illustrate how architectural layers, design patterns, and domain modules collaborate during execution, the following data flow sequences map out the exact step-by-step technical execution for two critical platform operations.

### Data Flow 1: Batch CSV Ledger Ingestion & Algorithmic Entity Resolution

This sequence traces the execution of importing an external banking ledger file and running automated entity resolution to deduplicate customer profiles.

```
[Data Operator]  [IngestionControl]  [IngestionService]  [CsvParserUtil]  [ResolutionService] [MySQL Database]
       │                 │                   │                  │                  │                  │
       │ 1. POST /upload │                   │                  │                  │                  │
       │    (CSV File)   │                   │                  │                  │                  │
       ├────────────────►│ 2. processBatch() │                  │                  │                  │
       │                 ├──────────────────►│ 3. parseFile()   │                  │                  │
       │                 │                   ├─────────────────►│                  │                  │
       │                 │                   │ 4. Stream Rows   │                  │                  │
       │                 │                   │◄─────────────────┤                  │                  │
       │                 │                   │                                     │                  │
       │                 │                   │ 5. saveAll(StagingRecords)          │                  │
       │                 │                   ├───────────────────────────────────────────────────────►│
       │                 │                   │                                     │                  │
       │                 │                   │ 6. triggerResolution(batchId)       │                  │
       │                 │                   ├────────────────────────────────────►│                  │
       │                 │                   │                                     │ 7. Fetch Profiles│
       │                 │                   │                                     ├─────────────────►│
       │                 │                   │                                     │ 8. Return Records│
       │                 │                   │                                     │◄─────────────────┤
       │                 │                   │                                     │                  │
       │                 │                   │                                     │ 9. Calculate     │
       │                 │                   │                                     │    Levenshtein   │
       │                 │                   │                                     │    Math Scoring  │
       │                 │                   │                                     │                  │
       │                 │                   │                                     │ 10. Auto-Merge   │
       │                 │                   │                                     │     (Score >=90%)│
       │                 │                   │                                     ├─────────────────►│
       │                 │                   │                                     │ 11. Queue Match  │
       │                 │                   │                                     │     (Score 70-89)│
       │                 │                   │                                     ├─────────────────►│
       │                 │                   │ 12. Return IngestionSummaryDTO      │                  │
       │                 │                   │◄────────────────────────────────────┤                  │
       │ 13. Return 200  │◄──────────────────┤                                     │                  │
       │     OK Summary  │                   │                                     │                  │
       │◄────────────────┤                   │                                     │                  │

```

### Data Flow 2: Multi-Hop Relationship Graph Traversal Request

This sequence illustrates how the system computes a 2-degree network expansion for the interactive graph visualizer without causing database deadlocks.

```
[Investigator UI] [GraphController]  [GraphTraversalServ] [TransactionLogRepo] [MySQL Engine]  [Vis.js Canvas]
       │                 │                   │                    │                  │                 │
       │ 1. GET /traverse│                   │                    │                  │                 │
       │  (id=105, depth=2)                  │                    │                  │                 │
       ├────────────────►│ 2. getNetwork()   │                    │                  │                 │
       │                 ├──────────────────►│ 3. executeCteQuery(id, depth)         │                 │
       │                 │                   ├───────────────────►│                  │                 │
       │                 │                   │                    │ 4. Execute SQL   │                 │
       │                 │                   │                    │    Recursive CTE │                 │
       │                 │                   │                    ├─────────────────►│                 │
       │                 │                   │                    │ 5. Return Raw Rows                 │
       │                 │                   │                    │◄─────────────────┤                 │
       │                 │                   │ 6. Return Entity & Edge List          │                 │
       │                 │                   │◄───────────────────┤                  │                 │
       │                 │                   │                                       │                 │
       │                 │                   │ 7. Execute Cycle Detection Math       │                 │
       │                 │                   │ 8. Map to Vis.js JSON Node/Edge DTO   │                 │
       │                 │                   │                                       │                 │
       │                 │ 9. Return GraphDTO│                                       │                 │
       │                 │◄──────────────────┤                                       │                 │
       │ 10. JSON Payload│                   │                                       │                 │
       │◄────────────────┤                   │                                       │                 │
       │                 │                   │                                       │ 11. Render 2D   │
       │                 │                   │                                       │     Interactive │
       │                 │                   │                                       │     Network     │
       │                 │                   │                                       ├────────────────►│

```

---

## Step 13 — Security Architecture & Threat Mitigation

FinTrace implements defense-in-depth engineering to protect sensitive financial crime intelligence against external attack vectors and internal data leaks.

| Threat / Attack Vector | Architectural Mitigation Strategy | Implementation Location |
| --- | --- | --- |
| **SQL Injection (SQLi)** | Strict prohibition of dynamic string concatenation in database queries. All database access utilizes parameterized queries via Spring Data JPA repository methods or explicit Hibernate named parameter bindings (`@Param("id")`). | `repository/` package |
| **Cross-Site Scripting (XSS)** | Rigorous backend input sanitization using the OWASP Java HTML Sanitizer library to scrub rich-text case notes before database persistence. Presentation templates (Thymeleaf/JSP) utilize automatic HTML entity output escaping by default (`th:text`, `<c:out>`). | `controller/CaseController.java`, `templates/` views |
| **Cross-Site Request Forgery (CSRF)** | Enforced via Spring Security's built-in CSRF token synchronization for all state-changing traditional web form submissions (`POST`, `PUT`, `DELETE`). For REST JSON API endpoints authenticated via stateless Bearer JWT headers, CSRF protection is safely disabled as tokens are not automatically transmitted by browser cookies. | `config/SecurityConfig.java` |
| **Broken Authentication & Session Fixation** | Stateless session management (`SessionCreationPolicy.STATELESS`) ensures session fixation is impossible. Sensitive Bcrypt password verification occurs in memory, and JWT signatures prevent token tampering. | `security/SecurityConfig.java` |
| **Brute Force & Credential Stuffing** | In-memory failed login counter tracks consecutive authentication failures per email address. Accumulating 5 failed attempts within 15 minutes locks the account (`is_active = FALSE`) for 30 minutes. | `security/CustomUserDetailsService.java` |
| **Distributed Denial of Service (DDoS) & Scraping** | API Rate Limiting implemented via the **Bucket4j library** integrated into a Spring MVC HandlerInterceptor. Requests are throttled to a maximum of **100 requests per minute per IP address** for standard APIs, and **10 requests per minute** for intensive graph traversal endpoints. | `config/RateLimitInterceptor.java` |
| **Insecure Direct Object References (IDOR)** | Every Controller endpoint processing a resource ID (`/api/v1/cases/{id}`) explicitly invokes an authorization check in the Service layer ensuring the logged-in user's role and ID have legal permission to access that specific case dossier before querying the database. | `service/impl/CaseManagementService.java` |
| **Cross-Origin Resource Sharing (CORS) Abuse** | Strict CORS policy configuration restricting API access exclusively to trusted frontend origin domains (e.g., `http://localhost:8080`, `[https://fintrace.internal](https://fintrace.internal)`). Wildcard origins (`*`) are permanently disabled in production. | `config/WebMvcConfig.java` |
| **Application Secret Leakage** | Zero hardcoded passwords, API keys, or JWT signing secrets exist in the Java source code. All secrets are externalized into environment variables (`${FINTRACE_DB_PASS}`, `${FINTRACE_JWT_SECRET}`) read by `application-prod.properties`. | `resources/application-prod.properties` |

---

## Step 14 — Performance Optimization Architecture

Because Version 1 will be deployed on a single developer machine or basic VPS, the architecture implements proactive performance engineering to prevent memory crashes and database locking during data-intensive operations.

```
+---------------------------------------------------------------------------------------------------+
|                                 PERFORMANCE OPTIMIZATION STRATEGIES                               |
|                                                                                                   |
|   1. CACHING LAYER (Spring @Cacheable + ConcurrentMapCacheManager)                                |
|      • Caches static system thresholds & frequently accessed golden profiles in server RAM.       |
|      • Evicts cache entries automatically upon entity update (@CacheEvict).                       |
|                                                                                                   |
|   2. DATABASE OPTIMIZATION (HikariCP + Composite Indexing)                                        |
|      • HikariCP connection pool explicitly capped at maximum 10 concurrent active JDBC threads.   |
|      • Composite B-Tree indexes on (sender_id, timestamp) eliminate full table scans during       |
|        recursive graph traversals.                                                                |
|                                                                                                   |
|   3. MEMORY-SAFE BATCH INGESTION (Chunked Streaming + JDBC Batching)                              |
|      • BufferedReader streams large CSV files in chunks of 1,000 rows instead of loading 50MB     |
|        into RAM at once.                                                                          |
|      • Hibernate auto-flushing is disabled during import loops; JDBC batching executes            |
|        PreparedStatement.executeBatch() every 500 records to maximize commit speed.             |
|                                                                                                   |
|   4. QUERY & TRAVERSAL SAFETY LIMITS (Architectural Circuit Breakers)                             |
|      • Graph N-hop traversal depth is hard-coded to a maximum of 3 degrees of separation.         |
|      • Database queries for graph nodes append an explicit LIMIT 150 clause; if connections       |
|        exceed 150 nodes, the backend terminates the query and prompts the user to filter data.    |
+---------------------------------------------------------------------------------------------------+

```

---

## Step 15 — Deployment Architecture

The deployment architecture is tailored to support a single undergraduate student transitioning seamlessly from local desktop development to intranet testing and final university live demonstration.

```
+---------------------------------------------------------------------------------------------------+
|                                 PRODUCTION DEPLOYMENT ARCHITECTURE                                |
|                                                                                                   |
|   +-------------------------------------------------------------------------------------------+   |
|   |                       LINUX VPS / LOCAL DEMO SERVER (Ubuntu 22.04 LTS)                    |   |
|   |                                                                                           |   |
|   |   +-----------------------------------------------------------------------------------+   |   |
|   |   |                       NGINX REVERSE PROXY & SSL TERMINATION                       |   |   |
|   |   |  • Terminates HTTPS (Port 443) using self-signed or Let's Encrypt SSL Certs       |   |   |
|   |   |  • Serves static web assets (/css, /js, /images) directly from RAM cache          |   |   |
|   |   |  • Forwards API & dynamic view requests to localhost:8080                         |   |   |
|   |   +-----------------------------------------------------------------------------------+   |   |
|   |                                             │                                             |   |
|   |                                             ▼                                             |   |
|   |   +-----------------------------------------------------------------------------------+   |   |
|   |   |                        DOCKER CONTAINERIZED ENVIRONMENT                           |   |   |
|   |   |                                                                                   |   |   |
|   |   |   +-----------------------------------+     +---------------------------------+   |   |   |
|   |   |   |       APP CONTAINER (Port 8080)   |     |      DB CONTAINER (Port 3306)   |   |   |   |
|   |   |   |  • Spring Boot 3 Executable JAR   |     |  • MySQL 8.0 Community Server   |   |   |   |
|   |   |   |  • Embedded Tomcat Web Server     |◄───►|  • Persistent Docker Volume     |   |   |   |
|   |   |   |  • JVM Memory Heap Capped @ 1GB   |     |    (/var/lib/mysql)             |   |   |   |
|   |   |   +-----------------------------------+     +---------------------------------+   |   |   |
|   |   +-----------------------------------------------------------------------------------+   |   |
|   |                                             │                                             |   |
|   |                                             ▼                                             |   |
|   |   +-----------------------------------------------------------------------------------+   |   |
|   |   |                           AUTOMATED BACKUP & LOGGING ENGINE                       |   |   |
|   |   |  • Cron job executes daily mysqldump database archive to encrypted local storage  |   |   |
|   |   |  • Logback rolls application log files daily (/var/log/fintrace/app.log)          |   |   |
|   |   +-----------------------------------------------------------------------------------+   |   |
|   +-------------------------------------------------------------------------------------------+   |
+---------------------------------------------------------------------------------------------------+

```

### Deployment Environment Specifications

* **Development Environment (Local Laptop):** Executed directly inside IntelliJ IDEA or Eclipse Community Edition. Spring Boot runs via embedded Tomcat on `http://localhost:8080`, connecting to a locally installed MySQL 8.0 instance on port 3306. Application configuration is driven by `application-dev.properties`, enabling verbose SQL query logging (`spring.jpa.show-sql=true`) and Hibernate auto-DDL schema updating (`hibernate.ddl-auto=update`).
* **Testing Environment (Intranet / Staging):** Packaged into a standalone executable JAR artifact (`fintrace-platform-1.0.0.jar`) via `mvn clean package`. Deployed onto a local college lab server or personal intranet server accessible via LAN IP (`[http://192.168.1.50:8080](http://192.168.1.50:8080)`), allowing multi-user simulated testing with classmate accounts.
* **Production / Live Demo Environment (Docker Containerization):** To eliminate environment configuration discrepancies during university project viva evaluations, the entire platform is containerized using a `docker-compose.yml` architecture. It initializes two isolated Linux containers: one hosting the MySQL 8.0 database (with a persistent Docker volume mapping to prevent data loss upon container restart) and one hosting the Spring Boot executable JAR running on a Java 17 Alpine Linux runtime. An **Nginx Reverse Proxy** container sits in front of the application, handling SSL/TLS encryption termination (using self-signed certificates for local demo purposes), caching static CSS/JS assets, and routing API traffic cleanly to the underlying Spring Boot server.

---

## Step 16 — Development Standards & Governance

To guarantee that the codebase remains clean, readable, and architecturally consistent throughout the semester, all software engineering must adhere to explicit development standards.

### 1. Naming Conventions & Code Style

* **Classes:** PascalCase, explicitly indicating their architectural layer (e.g., `ResolutionController`, `GraphTraversalService`, `CustomerProfileRepository`).
* **Methods & Variables:** camelCase, using descriptive action verbs for methods (`calculateLevenshteinDistance()`, `exportSarDocument()`).
* **Constants:** UPPER_SNAKE_CASE (`MAX_GRAPH_NODES`, `DEFAULT_AUTO_MERGE_THRESHOLD`).
* **Database Objects:** snake_case for all table names and columns (`customer_profiles`, `sender_account_id`).

### 2. Git Workflow & Version Control Governance

* **Branching Strategy:** Enforce a lightweight **Feature Branching / GitFlow** model.
* `main`: The highly stable, production-ready branch utilized exclusively for academic demonstrations and releases.
* `develop`: The primary integration branch where completed features are merged and tested.
* `feature/ingestion-pipeline` or `feature/graph-visualizer`: Dedicated short-lived branches created for individual module development, merged into `develop` via Pull Requests.


* **Commit Message Standards:** Commit messages must strictly follow the **Conventional Commits** specification to maintain an intelligible version history:
* `feat(resolution): implement weighted Levenshtein similarity math`
* `fix(graph): resolve N+1 select query problem during node traversal`
* `docs(api): update OpenAPI Swagger schemas for case management endpoints`
* `refactor(security): migrate JWT token extraction to filter chain`



### 3. Exception Handling & Logging Governance

* **Centralized Exception Handling:** Standard `try-catch` blocks that silently swallow exceptions or print stack traces to console (`e.printStackTrace()`) are strictly prohibited in service and controller code. All custom domain exceptions extend a base `RuntimeException` hierarchy and are intercepted globally by `GlobalExceptionHandler.java` annotated with `@ControllerAdvice`. This class formats all thrown exceptions into a standardized JSON error response payload (`ApiResponse<Object>`) returning appropriate HTTP status codes (`400 Bad Request`, `404 Not Found`, `403 Forbidden`).
* **Structured Logging Standards:** Logging must utilize injected SLF4J loggers (`private static final Logger log = LoggerFactory.getLogger(...)`).
* `log.error()`: Reserved exclusively for system crashes, data ingestion parsing failures, and security breaches. Must include the exception stack trace.
* `log.warn()`: Utilized for business rule anomalies, such as an investigator attempting to export an SAR for an unapproved case or an account triggering a structuring alert.
* `log.info()`: Used to track major operational milestones: batch ingestion start/completion, user logins, entity merges, and case status transitions.
* `log.debug()`: Verbose step-by-step mathematical scoring details and raw SQL parameter bindings, enabled exclusively in `application-dev.properties`.



---

## Step 17 — Scalability Roadmap

FinTrace is architected as an evolutionary system. The clean modular boundaries established in Version 1 allow the application to scale horizontally and integrate advanced computing paradigms over time without discarding foundational code.

```
+---------------------------------------------------------------------------------------------------+
|                                     FINTRACE EVOLUTIONARY ROADMAP                                 |
|                                                                                                   |
|   +-------------------------------------------------------------------------------------------+   |
|   | Version 1: The Semester VI MVP (Current Target Architecture)                              |   |
|   | • Modular Monolith | Spring Boot 3 | MySQL 8.0 | Levenshtein Math | Vis.js 2D Graphs      |   |
|   +-------------------------------------------------------------------------------------------+   |
|                                                 │                                                 |
|                                                 ▼                                                 |
|   +-------------------------------------------------------------------------------------------+   |
|   | Version 2: Post-Graduation Portfolio Polish (Months 1–6)                                  |   |
|   | • Geospatial Mapping (Leaflet.js spatial coordinates for branch fraud hotspots)           |   |
|   | • Graph Data Exporting (.GraphML / .GEXF files for Gephi interoperability)               |   |
|   | • Inter-Case Cross-Referencing Engine (Automated shared-suspect collision alerting)      |   |
|   +-------------------------------------------------------------------------------------------+   |
|                                                 │                                                 |
|                                                 ▼                                                 |
|   +-------------------------------------------------------------------------------------------+   |
|   | Version 3: Distributed Cloud Engineering (Months 6–12)                                    |   |
|   | • Microservices Decoupling (Deconstruct monolith via Docker, Kubernetes & Spring Cloud)   |   |
|   | • Real-Time Event Streaming (Replace batch CSVs with Apache Kafka live gateway feeds)     |   |
|   | • Native Graph Database Migration (Replace MySQL CTEs with Neo4j / Cypher query engine)   |   |
|   +-------------------------------------------------------------------------------------------+   |
|                                                 │                                                 |
|                                                 ▼                                                 |
|   +-------------------------------------------------------------------------------------------+   |
|   | Enterprise Vision: Autonomous AI Intelligence (Years 2+)                                  |   |
|   | • Graph Neural Networks (GNN Python microservices for predictive fraud ring scoring)      |   |
|   | • Unstructured NLP Ingestion (LLMs extracting entities from subpoenaed PDFs & emails)     |   |
|   | • Multi-Tenant SaaS Cloud Architecture (Isolated institutional schemas via AWS/GCP)       |   |
|   +-------------------------------------------------------------------------------------------+   |
+---------------------------------------------------------------------------------------------------+

```

---

## Step 18 — Architecture Review & Trade-Off Analysis

A rigorous architectural evaluation reveals that the Modular Monolith design represents the optimal technical compromise for this specific academic and professional context. However, a responsible software architect must explicitly acknowledge system trade-offs and potential bottlenecks.

### Architectural Strengths

* **Zero Infrastructure bloat:** Eliminates the operational nightmare of managing distributed service discovery, network latency, and eventual consistency on a single student laptop.
* **High Academic & Recruiting Impact:** Proves advanced architectural discipline (layer decoupling, design patterns, algorithmic data processing, security filter chains) without getting bogged down in boilerplate configuration.
* **Unbroken Evidentiary Integrity:** The combination of ACID transactional database wrapping (`@Transactional`), append-only audit logging, and strict state-machine enforcement guarantees legal compliance rigor.

### Known Architectural Weaknesses & Trade-Offs

* **Relational Graph Query Scale Limit:** While MySQL 8.0 Common Table Expressions (CTEs) can easily traverse 3 degrees of separation across 50,000 records in under 2.5 seconds, this architecture will experience severe exponential query degradation if scaled beyond **500,000 historical transaction rows**. At enterprise cloud scale, relational joins cannot compete with native graph databases (Neo4j) where relationship traversals are direct memory pointers ($O(1)$ complexity vs $O(\log N)$ index lookups).
* **Vertical Scaling Bottleneck:** Because all modules execute within a single JVM memory heap, an extremely heavy batch CSV ingestion job (e.g., parsing a 100MB ledger file) could temporarily spike server CPU and RAM usage, causing brief latency increases for analysts interacting with the graph visualizer on the same server.

### Risk Mitigation Summary

To neutralize these known weaknesses for Version 1 delivery, two hard architectural circuit breakers are embedded directly into the codebase:

1. **The Graph Traversal Circuit Breaker:** The `GraphTraversalService` enforces a strict hardcoded limit capping graph queries at a maximum of **3 degrees of separation** and returning a maximum payload of **150 connected nodes**. If a query exceeds this bound, the system aborts further traversal and instructs the user to apply tighter date or monetary filters, preventing browser UI freezing and database memory exhaustion.
2. **The Chunked Streaming Ingestion Circuit Breaker:** The `IngestionService` explicitly rejects file uploads exceeding **50MB**. During parsing, it utilizes chunked stream reading and JDBC batch execution (`executeBatch()` every 500 records) with Hibernate auto-flushing disabled, ensuring memory consumption remains flat regardless of total file row counts.

---

## Step 19 — Architecture Decision Record (ADR) Summary

This section consolidates all major architectural decisions made for the FinTrace platform, providing the final technical blueprint and engineering justifications for software scaffolding.

| ADR ID | Architectural Dimension | Selected Technology / Design Pattern | Engineering & Business Justification |
| --- | --- | --- | --- |
| **ADR-01** | **System Architecture Style** | **Modular Monolith** | Combines single-node deployment simplicity (essential for a solo 16-week undergraduate project) with strict enterprise separation of concerns, providing high code maintainability and a clean evolutionary migration path to future microservices. |
| **ADR-02** | **Backend Core Framework** | **Spring Boot 3.x (Java 17+)** | Aligns directly with coursework training while providing industry-standard enterprise tooling: robust Dependency Injection, embedded Tomcat server, and rapid REST API scaffolding. |
| **ADR-03** | **Relational Database Engine** | **MySQL 8.0 Community Server** | Reliable, ACID-compliant relational storage supporting Common Table Expressions (CTEs) required for 2D network relationship traversals without requiring immediate native graph database complexity. |
| **ADR-04** | **Data Persistence & ORM Layer** | **Spring Data JPA + Hibernate ORM** | Eliminates boilerplate SQL for standard domain CRUD operations while enabling native parameterized SQL queries for specialized recursive network graph queries. |
| **ADR-05** | **Authentication & Authorization** | **Spring Security 6 + Stateless JWT** | Enforces robust, stateless authentication without server memory session overhead, utilizing method-level Role-Based Access Control (`@PreAuthorize`) to restrict access across 6 distinct user roles. |
| **ADR-06** | **Password & Data Security** | **Bcrypt Hashing + Parameterized SQL** | Prevents credential theft via Bcrypt 12-round cryptographic salting and eliminates SQL Injection vulnerabilities through strict parameterized ORM query bindings. |
| **ADR-07** | **Frontend Presentation Layer** | **Thymeleaf + Bootstrap 5 + ES6 JS** | Aligns with Java full-stack curriculum; eliminates complex separate Node.js/Webpack frontend build pipelines while supporting responsive layout styling and dynamic server-side data binding. |
| **ADR-08** | **Interactive Graph Visualization** | **Vis.js (Network Module)** | Lightweight, open-source JavaScript library optimized for rendering interactive nodes and edges using HTML5 Canvas, supporting drag-and-drop physics simulation up to 300 nodes smoothly. |
| **ADR-09** | **Analytical Charting & Dashboards** | **Chart.js** | Clean, responsive HTML5 Canvas charting library providing animated transitions and minimal JavaScript footprint for rendering operational risk heatmaps and crime typology breakdowns. |
| **ADR-10** | **Regulatory Report Generation** | **OpenPDF (LibrePDF)** | Pure Java library allowing programmatic generation of clean, tabular Suspicious Activity Report (SAR) PDF documents without requiring external report design studio dependencies. |
| **ADR-11** | **Database Connection Pooling** | **HikariCP** | High-performance, zero-overhead JDBC connection pool integrated into Spring Boot, configured with strict thread limits to prevent database connection starvation under concurrency. |
| **ADR-12** | **File Ingestion Engine Pattern** | **Factory Pattern + Chunked Streaming** | Dynamically instantiates file parsers based on upload formats and reads large CSV ledgers in 1,000-row streaming chunks, preventing JVM `OutOfMemoryError` server crashes. |
| **ADR-13** | **Algorithmic Resolution Pattern** | **Strategy Pattern (Levenshtein Math)** | Isolates probabilistic identity deduplication calculations into interchangeable strategy classes, allowing runtime adjustment of demographic attribute similarity weights. |
| **ADR-14** | **Evidentiary Audit Trail** | **Spring AOP + Immutable Database Logs** | Intercepts critical system actions transparently across modules, recording timestamped, append-only before/after JSON payloads to guarantee legal chain-of-custody compliance. |
| **ADR-15** | **API Documentation & Testing** | **SpringDoc OpenAPI 3 (Swagger UI)** | Automatically generates interactive HTML API documentation directly from Spring REST controller annotations, eliminating manual documentation drift and enabling live endpoint testing. |
| **ADR-16** | **Containerized Deployment Setup** | **Docker Compose + Nginx Reverse Proxy** | Packages application executable JAR, MySQL database, and Nginx SSL termination into isolated containers, ensuring identical, error-free execution during university live evaluations. |