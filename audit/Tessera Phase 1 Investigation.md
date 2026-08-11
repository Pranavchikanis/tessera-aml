# Tessera (FinTrace) Documentation Baseline 

**Note:** This baseline represents the *Documented Specification* (Source A). It uses the documented name "FinTrace" conceptually, but maps entirely to the current platform "Tessera". 

## 1. Functional Requirements 

| ID | Requirement | Expected Behavior | Source Document | Section | 

|---|---|---|---|---| 

| REQ-F-001 | Authentication | Secure login via email/password using Spring Security & Bcrypt. | PRD | Func Reqs (SEC-01) | 

| REQ-F-002 | Authorization | Role-Based Access Control (Admin, Analyst, Investigator, Supervisor, Operator, Auditor). | PRD | Func Reqs (SEC-02) | 

| REQ-F-003 | Session Mgmt | Auto-terminate session after 30 mins inactivity. | PRD | Func Reqs (SEC-03) | 

| REQ-F-004 | Data Ingestion | Upload structured batch files (CSV/JSON) up to 50MB. | PRD | Func Reqs (ING-01) | 

| REQ-F-005 | Schema Mapping | Visually map uploaded columns to DB schema before import. | PRD | Func Reqs (ING-02) | 

| REQ-F-006 | Error Logging | Capture parsing errors without halting valid row imports. | PRD | Func Reqs (ING-03) | 

| REQ-F-007 | Algorithmic Dedup | Background fuzzy matching (Levenshtein) on customer attributes. | PRD | Func Reqs (RES-01) | 

| REQ-F-008 | Confidence Scoring | Assign 0-100% confidence score based on weighted similarity. | PRD | Func Reqs (RES-02) | 

| REQ-F-009 | Merge Review UI | Side-by-side comparison for Analyst review on 70-89% matches. | PRD | Func Reqs (RES-03) | 

| REQ-F-010 | Auto-Merge Rules | Automatically merge profiles into Golden Record if score >= 90%. | PRD | Func Reqs (RES-04) | 

| REQ-F-011 | Graph Visualizer | Interactive 2D network graph of entities and transactions. | PRD | Func Reqs (MAP-01) | 

| REQ-F-012 | Network Expansion | Expand relationships up to 3 degrees (N-hop traversal). | PRD | Func Reqs (MAP-02) | 

| REQ-F-013 | Edge Filtering | Filter graph edges by amount, date, and relationship type. | PRD | Func Reqs (MAP-03) | 

| REQ-F-014 | Graph Snapshot | Capture visual state of graph to case folder evidence. | PRD | Func Reqs (MAP-04) | 

| REQ-F-015 | Chrono Timeline | Interactive chronological timeline of txs and entity events. | PRD | Func Reqs (TIM-01) | 

| REQ-F-016 | Velocity Alerting | Highlight tx frequency/volume bursts (e.g. structuring spikes). | PRD | Func Reqs (TIM-02) | 

| REQ-F-017 | Case Creation | Create case with ID, title, priority, and narrative. | PRD | Func Reqs (CAS-01) | 

| REQ-F-018 | Evidence Tagging | Attach txs, profiles, graphs, and PDFs as evidence to case. | PRD | Func Reqs (CAS-02) | 

| REQ-F-019 | Analyst Notes | Collaborative, timestamped, immutable note-taking interface. | PRD | Func Reqs (CAS-03) | 

| REQ-F-020 | State Workflow | Enforce state machine (New -> Inv -> Pending -> Approved). | PRD | Func Reqs (CAS-04) | 

| REQ-F-021 | Supervisory Review | Restrict Case Approval to Supervisors/Admins only. | PRD | Func Reqs (CAS-05) | 

| REQ-F-022 | Boolean Search | Global search with compound boolean (AND, OR, NOT). | PRD | Func Reqs (SCH-01) | 

| REQ-F-023 | Filtered Querying | Multi-parameter filtering on search results. | PRD | Func Reqs (SCH-02) | 

| REQ-F-024 | Ops Dashboard | Display KPIs: Active cases, pending alerts, close times, etc. | PRD | Func Reqs (DSH-01) | 

| REQ-F-025 | Risk Heatmaps | Visual charts categorizing cases by severity and typology. | PRD | Func Reqs (DSH-02) | 

| REQ-F-026 | SAR Generation | Auto-generate standardized Suspicious Activity Report (SAR). | PRD | Func Reqs (REP-01) | 

| REQ-F-027 | PDF/CSV Export | Export SARs and evidentiary ledgers as read-only files. | PRD | Func Reqs (REP-02) | 

| REQ-F-028 | System Alerting | In-app notifications for assignments, matches, status changes. | PRD | Func Reqs (NOT-01) | 

| REQ-F-029 | User Management | Admin interface for provisioning and role assignments. | PRD | Func Reqs (ADM-01) | 

| REQ-F-030 | Threshold Config | Admin interface to modify system-wide matching thresholds. | PRD | Func Reqs (ADM-02) | 

| REQ-F-031 | Immutable Audit | Record timestamped logs of all critical system actions. | PRD | Func Reqs (AUD-01) | 

| REQ-F-032 | Audit Inspection | Dedicated read-only view of audit logs for Admins/Auditors. | PRD | Func Reqs (AUD-02) | 

--- 

## 2. Technical Requirements 

| ID | Technical Requirement | Expected Implementation | Source | 

|---|---|---|---| 

| REQ-T-001 | Architecture Style | Modular Monolith with 9-layer strict boundary separation. | SAD (Step 3/5) | 

| REQ-T-002 | Backend Framework | Spring Boot 3.x, Java 17+ | SAD (Step 4) | 

| REQ-T-003 | Frontend Framework | Angular 17+, Bootstrap 5, ES6+ | UIUX Spec (Header) | 

| REQ-T-004 | Database | MySQL 8.0 Community Server | SAD / DB Design | 

| REQ-T-005 | ORM / Persistence | Spring Data JPA, Hibernate ORM | SAD (Step 4) | 

| REQ-T-006 | API Architecture | RESTful JSON endpoints communicating with Angular. | SAD (Step 2) | 

| REQ-T-007 | Authentication Tech | Spring Security 6, JWT, Bcrypt | SAD (Step 4) | | REQ-T-008 | Graph Library | Vis.js (Network Module) HTML5 Canvas | SAD (Step 4) | | REQ-T-009 | Charting Library | Chart.js for Dashboards and Heatmaps | SAD (Step 4) | 

| REQ-T-010 | Reporting Lib | OpenPDF (LibrePDF) for SAR generation | SAD (Step 4) | 

| REQ-T-011 | Connection Pool | HikariCP | SAD (Step 4) | 

| REQ-T-012 | Testing Stack | JUnit 5, Mockito | SAD (Step 4) | 

| REQ-T-013 | Deployment | Docker, Docker Compose | SAD (Step 4) | 

--- 

## 3. UI/UX Requirements 

| ID | UI/UX Requirement | Description | Source | 

|---|---|---|---| 

| REQ-U-001 | Desktop-First | Optimized for 1080p+ horizontal resolution workspaces. | UIUX (Step 1) | 

| REQ-U-002 | Dark Mode Theme | Obsidian Dark Mode (#0B0F19) default for eye strain mitigation. | UIUX (Step 1) | 

| REQ-U-003 | Global Navigation | Left vertical sidebar (collapsible) and Top global header. | UIUX (Step 4) | 

| REQ-U-004 | Keyboard Shortcuts | Action shortcuts (e.g., `/` for search, `G+W` for graph). | UIUX (Step 2) | 

| REQ-U-005 | Dashboard Layout | KPI cards, Alerts queue, Risk doughnut chart, Velocity bar/line chart. | UIUX (Step 5) | 

| REQ-U-006 | Dedup Queue UI | Split-screen: Match list on left, Side-by-side diff comparison on right. | UIUX (Step 6) | 

| REQ-U-007 | Graph Workspace | Full-viewport canvas, left tool palette (physics, depth), top filters. | UIUX (Step 6) | 

| REQ-U-008 | Timeline UI | Multi-track horizontal timeline plotting deposits/withdrawals/alerts. | UIUX (Step 6) | 

| REQ-U-009 | Case Dossier Tabs | Tabbed view: Overview, Transactions, Investigator Notes, Visual/PDF. | UIUX (Step 6) | 

| REQ-U-010 | Data Tables | High-density (8px padding), sticky headers, right-aligned numbers. | UIUX (Step 7) | 

| REQ-U-011 | Contextual Drawers | Right-hand slide-out overlays for details without losing context. | UIUX (Step 7) | 

| REQ-U-012 | Accessibility | WCAG 2.2 AA Contrast, focus trapping, semantic ARIA attributes. | UIUX (Step 13) | 

--- 

## 4. Database Requirements 

| ID | DB Requirement | Description | Source | 

|---|---|---|---| 

| REQ-D-001 | Normalization | Strict 3rd Normal Form (3NF) for core transactional ledger. | DB Design | 

| REQ-D-002 | Primary Keys | Surrogate `BIGINT AUTO_INCREMENT` for all tables. | DB Design | 

| REQ-D-003 | Indexing | Composite B-Trees on (sender, time), (receiver, time), (amount, time). | DB Design (Step 8) | 

| REQ-D-004 | Graph Querying | Custom recursive Common Table Expressions (CTEs) for N-hop paths. | DB Design (Step 8) | 

| REQ-D-005 | Soft Deletion | Profiles use `is_deleted = true` instead of physical `DELETE`. | DB Design (Step 9) | 

| REQ-D-006 | Optimistic Locking | Case management uses `version` column to prevent lost updates. | DB Design (Step 9) | 

| REQ-D-007 | Fetch Strategy | Lazy loading by default; explicitly use JPQL `JOIN FETCH` to fix N+1. | DB Design (Step 10)| 

| REQ-D-008 | Audit Columns | System-wide `@MappedSuperclass` with 

`created_at/updated_at`. | DB Design (Step 9) | 

--- 

## 5. Security Requirements 

| ID | Security Requirement | Description | Source | 

|---|---|---|---| 

| REQ-S-001 | Password Hashing | Bcrypt algorithm with min work factor of 10. | PRD (Step 8) | 

| REQ-S-002 | Authentication | Stateless JWT validation at the Spring Security Filter Chain. | SAD (Step 4) | 

| REQ-S-003 | RBAC Enforcement | Method/Endpoint level authorization via roles (Admin, Analyst, etc). | PRD (SEC-02) | 

| REQ-S-004 | Input Sanitization | Parameterized queries, Hibernate binding to prevent SQLi/XSS. | PRD (Step 8) | 

| REQ-S-005 | Immutable Audit | AOP-intercepted, append-only JSON logging of critical actions. | SAD (Step 6) | 

| REQ-S-006 | Data Masking | UI-level PII masking for low-tier operator roles. | PRD (Step 8) | 

--- 

## 6. Algorithmic Requirements 

| ID | Algorithmic Requirement | Description | Source | 

|---|---|---|---| 

| REQ-A-001 | Fuzzy Matching | Levenshtein distance calculation for string similarity (Names, Address).| PRD (RES-01) | 

| REQ-A-002 | Weighted Scoring | Confidence score calculation based on configured weights (e.g. Phone 30%).| PRD (RES-02) | 

| REQ-A-003 | Auto-Merge Logic | Score >= 90% triggers automated Golden Record consolidation. | PRD (RES-04) | 

| REQ-A-004 | Graph Traversal | N-hop traversal logic (up to 3 degrees) with cycle detection. | SAD (Step 6) | 

| REQ-A-005 | Structuring Detection | Velocity logic grouping transactions < 50k within a rolling 48hr window. | PRD (TIM-02) | 

--- 

## 7. Acceptance Criteria 

| ID | Feature | Acceptance Criterion | Source | 

|---|---|---|---| 

| AC-001 | Data Ingestion | Process 10,000 transaction CSV records within 60s without failure. | PRD (Step 8) | 

| AC-002 | Entity Resolution | Link 85% of test records containing typos in <30s (10k dataset). | PRD (Step 10) | 

| AC-003 | Graph Rendering | N-hop (up to 2-deg, 100 nodes/edges) compute & render in < 2.5s. | PRD (Step 8) | 

| AC-004 | DB Scalability | <15% performance degradation when scaling from 10k to 250k rows. | PRD (Step 8) | 

| AC-005 | System Uptime | 99.5% availability during business hours. | PRD (Step 8) | 

--- 

## 8. Master Requirements Register & Scope Separation 

*Note: Scope classification maps directly to PRD Step 9 (MVP Prioritization)* 

| ID | Category | Requirement | Source | Priority | Current Scope? | 

|---|---|---|---|---|---| 

| REQ-F-001 | Security | JWT RBAC Authentication | PRD | Critical | CURRENT MVP | 

| REQ-F-004 | Ingestion | Batch CSV/JSON Upload & Staging | PRD | High | CURRENT MVP | 

| REQ-F-007 | Algorithm | Levenshtein Entity Deduping | PRD | High | CURRENT MVP | 

| REQ-F-009 | UI/UX | Side-by-Side Dedup Review Queue | PRD | High | CURRENT MVP | 

| REQ-F-011 | Visualization| 2D Network Graph (Vis.js up to 2-hop) | PRD | High | CURRENT MVP | 

| REQ-F-015 | Visualization| Chronological Transaction Timeline | PRD | High | CURRENT MVP | 

| REQ-F-017 | Investigation| Core Case Mgmt (Create, Tag, Workflow) | PRD | High | CURRENT MVP | 

| REQ-F-022 | Search | Compound Boolean Search | PRD | High | CURRENT MVP | 

| REQ-F-026 | Reporting | Standardized PDF SAR Export | PRD | High | CURRENT MVP | 

| REQ-F-031 | Audit | Immutable System Audit Log | PRD | Critical | CURRENT MVP | 

| REQ-F-016 | Algorithm | Automated Structuring Velocity Rules | PRD | High | CURRENT MVP (Should Have) | 

| REQ-F-024 | UI/UX | Ops Summary Dashboard w/ Heatmaps | PRD | Med | CURRENT MVP (Should Have) | 

| REQ-F-028 | Workflow | In-App Toast Notifications | PRD | Low | CURRENT MVP (Should Have) | 

| REQ-F-030 | Admin | Config UI for Matching Thresholds | PRD | Med | CURRENT MVP (Should Have) | 

| REQ-F-014 | Investigation| Visual Graph Snapshot to Case Folder | PRD | Med | CURRENT MVP (Should Have) | 

| REQ-U-002 | UI/UX | Dark Mode UI Theme | UIUX | Med | CURRENT MVP (Could Have/Default)| 

- | FUTURE-01 | Reporting | Export Graphs as GraphML/GEXF | PRD | Low | FUTURE ROADMAP | 

- | FUTURE-02 | Visualization| Geo-Tagging Map View | PRD | Low | FUTURE ROADMAP | 

- | FUTURE-03 | Investigation| Inter-Case Cross-Referencing | PRD | Low | FUTURE ROADMAP | 

- | FUTURE-04 | Architecture | Kafka Live Gateway Streaming | PRD | None | OUT OF SCOPE | 

- | FUTURE-05 | Algorithm | GNN / Deep Learning Risk Models | PRD | None | OUT OF SCOPE | 

| FUTURE-06 | Database | Native Neo4j Graph DB Integration | PRD | None | OUT OF SCOPE | 

| FUTURE-07 | Security | OAuth2 / AD LDAP SSO | PRD | None | OUT OF SCOPE | 

| FUTURE-08 | Reporting | Automated XML Gov API Integration | PRD | None | OUT OF SCOPE | 

