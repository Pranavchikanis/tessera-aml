Product Requirements Document (PRD) 
Product Name: FinTrace: Enterprise Financial Crime Intelligence & Entity Resolution Platform 
Document Version: 1.0 
Status: Approved for Engineering Design 
Target Delivery: B.C.A. Final Year Major Project (Semester VI) 
Step 1 — Executive Summary Product Name 
FinTrace (Enterprise Financial Crime Intelligence & Entity Resolution Platform) Tagline 
Transforming Fragmented Financial Ledgers into Actionable Crime Intelligence. 
Elevator Pitch 
FinTrace is an enterprise-grade financial intelligence platform engineered for antimoney laundering (AML) compliance officers, forensic accountants, and banking risk analysts. By ingesting disparate, multi-source financial transaction logs and customer registries, FinTrace applies algorithmic entity resolution to uncover individuals operating under multiple identities or aliases. The platform synthesizes complex financial flows into intuitive network relationship graphs and chronological timelines, enabling investigators to detect structuring, trace circular money laundering rings, and generate automated, regulatory-compliant Suspicious Activity Reports (SARs) in a unified collaborative workspace. 
Vision Statement 
To eliminate data silos within financial crime investigation teams, empowering organizations to detect and disrupt complex illicit financial networks through automated identity resolution and multi-hop link analysis. 
Mission Statement 
To provide forensic investigators and compliance professionals with an intuitive, analytical workspace that automates data normalization, deduplicates concealed identities, maps financial networks, and accelerates regulatory reporting without relying on expensive, proprietary third-party ecosystems. 
Core Objectives 
•	Automate Identity Consolidation: Reduce manual cross-referencing by automatically merging customer profiles with fuzzy matching algorithms across disparate transactional systems. 
•	Expose Hidden Financial Networks: Provide interactive link analysis to visualize multi-hop fund transfers and uncover circular or layered financial crime topologies. 
•	Streamline Regulatory Compliance: Compress the time required to compile evidence, construct investigation timelines, and export standardized Suspicious Activity Reports from weeks to hours. 
•	Maintain Immutable Evidentiary Integrity: Establish a strict, audit-logged chain of custody for all ingested records, analyst annotations, and case status transitions. 
Expected Outcomes 
•	A fully functional, web-based intelligence platform capable of processing over 50,000 simulated transaction records with sub-second analytical querying. 
•	An algorithmic entity resolution engine achieving a minimum of 85% accuracy in linking concealed or misspelled identities across distinct data schemas. 
•	A comprehensive project portfolio asset demonstrating enterprise-grade software engineering competencies beyond traditional CRUD operations. 
Step 2 — Problem Statement The Real-World Problem 
Modern financial institutions operate across fragmented IT infrastructures. Customer identities and transaction records are distributed across legacy core banking systems, credit card ledgers, wire transfer gateways, and international payment networks. Money launderers and financial criminals actively exploit these institutional data silos using three primary tactics: 
1.	Identity Masking: Altering spelling, swapping first and middle names, or varying contact information across different branch accounts to prevent traditional exact-match database queries from linking their profiles. 
2.	Structuring (Smurfing): Breaking large sums of illicit cash into numerous smaller deposits across multiple accounts and branches to stay below statutory mandatory reporting thresholds (e.g., making multiple deposits of ₹49,000 to evade ₹50,000 reporting limits). 
3.	Layering & Circular Transfers: Moving funds rapidly through complex networks of shell companies, pass-through accounts, and related-party transfers to obscure the original illicit source of capital. Why Existing Solutions Are Insufficient 
•	Traditional Core Banking Systems: Rely almost exclusively on exact-matching relational database queries (e.g., matching exact National ID numbers or exact name strings). They fail when encountering minor typos, phonetic variations, or multi-account smurfing schemes. 
•	Basic Business Intelligence (BI) Dashboards: Offer static bar charts and aggregated summary tables but lack graph-based link analysis, preventing analysts from visually tracing multi-hop fund movements across extended networks. 
•	Enterprise Intelligence Platforms (e.g., Palantir, Actimize): While functionally robust, these commercial suites cost millions of dollars in licensing, require proprietary training, and operate as closed ecosystems inaccessible to mid-tier financial institutions, regional banks, and academic researchers. 
Why This Product Is Valuable 
FinTrace bridges the gap between basic relational databases and high-cost intelligence platforms. It provides an accessible, standalone investigative environment that applies advanced algorithmic matching and graph network principles to standard structured data. By automating entity deduplication and relationship discovery, FinTrace allows human analysts to focus on high-level forensic judgment rather than manual spreadsheet collation. 
Primary Beneficiaries 
•	Commercial Banks & Credit Unions: For internal AML compliance, Know Your Customer (KYC) continuous monitoring, and transaction monitoring alert triage. 
•	Forensic Accounting & Audit Firms: For conducting corporate fraud investigations, insolvency asset tracing, and internal embezzlement audits. 
•	State & Federal Regulatory Units: For analyzing subpoenaed financial ledgers to build prosecution timelines and evidentiary dossiers against organized financial crime syndicates. 
Step 3 — Product Goals Business Goals 
•	Reduce Regulatory Exposure: Minimize institutional risk of financial penalties by improving the detection rate of layered money laundering and structuring schemes. 
•	Accelerate Investigation Triage: Decrease the average time required to review, investigate, and either clear or escalate suspicious transaction alerts by 50%. 
•	Standardize Evidence Management: Establish a standardized, auditable protocol for compiling investigation files and exporting regulatory documentation. User Goals 
•	Unified Workspace: Eliminate the need for analysts to switch between multiple terminal screens, spreadsheets, and reporting tools during an investigation. 
•	Visual Clarity: Enable investigators to understand complex financial relationships in seconds via interactive network graphs rather than reading thousands of tabular database rows. 
•	Collaborative Case Tracking: Allow multiple team members to attach field notes, tag evidence, and assign risk ratings within a centralized case folder without version control conflicts. Technical Goals 
•	Algorithmic Performance: Implement efficient fuzzy matching algorithms (e.g., Levenshtein distance, Jaro-Winkler) in standard Java to process and resolve entity aliases without excessive memory overhead. 
•	Relational Graph Mapping: Model multi-degree relationship networks within a standard relational database engine (MySQL) using optimized indexing, adjacency tables, and recursive querying techniques. 
•	Enterprise Security Framework: Implement role-based access control (RBAC), secure authentication, and end-to-end audit logging to protect sensitive financial records. Academic Goals 
•	Demonstrate Architectural Complexity: Showcase the ability to design and deliver a modular, multi-layered Java Full Stack application that solves an industry-relevant domain problem. 
•	Go Beyond Basic CRUD: Prove mastery of advanced software engineering concepts—such as data normalization, algorithmic data processing, graph visualization, and workflow state machines—to stand out in technical recruiting pipelines. 
Step 4 — Stakeholders 
Stakeholder Role 	Primary 
Responsibilities 	System 
Permissions 	Success Objectives 
System 
Administrator 	Infrastructure maintenance, user provisioning, system security configuration, database backup/recovery management, audit log oversight. 	Full 
Administrative Access: Can create/disable users, assign roles, configure system-wide matching thresholds, view all system audit logs, and trigger database maintenance tasks. 	Zero unauthorized system breaches; 
99.9% application uptime during business hours; seamless deployment and user onboarding. 
AML 
Compliance 
Analyst 	Daily triage of transaction monitoring alerts, manual review of algorithmic entity resolution suggestions, preliminary investigation of flagged accounts. 	Standard 
Operational Access: Can upload raw data feeds, view 
dashboards, 
initiate entity resolution runs, create preliminary cases, and attach transaction evidence. 	Swift and accurate triage of false-positive alerts; timely 
identification of genuine suspicious activity for supervisor escalation. 
Lead Forensic Investigator 	Deep-dive forensic analysis of escalated cases, multi-hop relationship graph tracing, timeline 	Advanced 
Investigative 
Access: All Analyst permissions plus the ability to 	Comprehensive reconstruction of illicit financial networks; creation of legally defensible, error-

Stakeholder Role 	Primary 
Responsibilities 	System 
Permissions 	Success Objectives 
 	
reconstruction, drafting formal Suspicious Activity Reports (SARs). 	modify case ownership, merge complex entity networks, override algorithmic confidence scores, and generate regulatory SAR exports. 	free regulatory reports. 

Compliance Supervisor 	Team caseload allocation, review and approval of formal SAR filings, oversight of institutional risk exposure, regulatory audit liaison. 	Supervisory Access: Can view all active and archived cases, assign cases to investigators, approve/reject SAR export requests, and access high-level executive risk dashboards. 	Compliance with statutory SAR filing deadlines; consistent quality control across all team investigation dossiers. 
Data 
Ingestion 
Operator 	Managing batch ingestion pipelines, validating raw 
CSV/JSON ledger formats, monitoring data parsing error logs, maintaining data schema mappings. 	Data Operations Access: Can execute data import jobs, view 
parsing error logs, manage data source staging tables, and purge corrupted staging batches. Cannot view active investigation 	Error-free ingestion of external financial ledgers; zero data loss or corruption during data transformation processes. 

Stakeholder Role 
	
Primary 
Responsibilities 
	
System 
Permissions 
notes or SAR drafts. 
	
Success Objectives 

 		 
Regulatory 
Auditor 
(Guest) 	Independent review of closed investigation 
cases, verification of AML compliance adherence, inspection of evidentiary chain of custody. 	Read-Only Audit Access: Can view closed cases, approved SAR documents, and read-only entity relationship graphs. Cannot edit, add, or delete any system records. 	Unhindered 
verification of 
institutional compliance; 
clear visibility into the historical chain of custody for all reported cases. 
Step 5 — User Personas Persona 1: The Alert Triager 
•	Name: Ananya Sharma 
•	Title: Junior AML Compliance Analyst 
•	Background: 2 years of experience in retail banking compliance. Holds a Bachelor of Commerce degree. Highly detail-oriented but easily overwhelmed by massive spreadsheet files. 
•	Goals: Quickly determine whether a flagged transaction is a false positive or a genuine suspicious event. Meet her daily quota of clearing or escalating 30 alerts. 
•	Pain Points: Spending hours logging into three different legacy banking screens just to check if "A. Kumar" in the savings ledger is the same person as "Anil Kumar" in the credit card system. 
•	Technical Skill Level: Intermediate user of office productivity software; zero coding or database query knowledge. 
•	Daily Workflow: Logs into the dashboard, reviews the automated alert queue, examines automated entity resolution suggestions, validates customer 
identities, and either dismisses the alert with a rationale or opens a preliminary case. 
•	Product Interaction: Uses the Dashboard, Alert Queue, Entity Resolution Review Screen, and Basic Case Creation forms. Persona 2: The Network Hunter 
•	Name: Vikramaditya Deshmukh 
•	Title: Senior Forensic Investigator 
•	Background: 8 years of experience in financial intelligence and corporate fraud investigation. Former professional accountant (CA). Specialized in tracking trade-based money laundering and shell company networks. 
•	Goals: Uncover complex, multi-layered financial topologies that evade standard detection rules. Trace the ultimate beneficial ownership (UBO) of concealed corporate entities. 
•	Pain Points: Traditional reporting tools only show point-to-point transactions (A paid B). They cannot visualize circular loops (A paid B, B paid C, C paid back to A) without hours of manual drawing in external charting software. 
•	Technical Skill Level: Power user; understands SQL concepts and boolean search logic, but prefers visual drag-and-drop interfaces for complex link analysis. 
•	Daily Workflow: Takes ownership of escalated cases, launches the Relationship Network Visualizer, expands node connections up to 3 degrees of separation, applies time-series filters to observe fund velocity, and builds visual evidentiary dossiers. 
•	Product Interaction: Power user of the Relationship Mapping Workspace, Timeline Analysis Module, Advanced Boolean Search, and Evidentiary Tagging systems. 
Persona 3: The Risk Gatekeeper 
•	Name: Rajeshwari Patil 
•	Title: Compliance Supervisor / Chief Risk Officer (CRO) 
•	Background: 15 years in banking regulatory oversight. Directly responsible for the institution's legal compliance with Reserve Bank of India (RBI) / Financial Action Task Force (FATF) AML guidelines. 
•	Goals: Ensure all statutory Suspicious Activity Reports (SARs) are submitted within mandatory deadlines. Monitor overall team productivity and institutional risk exposure. 
•	Pain Points: Lack of visibility into bottlenecks within the investigation pipeline. Reviewing poorly formatted, inconsistent investigation reports prepared in word processors by junior analysts. 
•	Technical Skill Level: Basic technical proficiency; relies heavily on high-level visual dashboards, summary metrics, and standardized document exports. 
•	Daily Workflow: Monitors the Executive Operational Dashboard, reviews highrisk cases pending SAR approval, inspects evidentiary timelines for accuracy, digitally signs off on regulatory exports, and monitors audit logs for compliance breaches. 
•	Product Interaction: Interacts primarily with Operational Dashboards, Case Approval Workflows, SAR Export Modules, and System Audit Logs. Persona 4: The Data Pipeline Manager 
•	Name: Siddharth Joshi 
•	Title: Data Ingestion & Systems Operator 
•	Background: 4 years of experience as a database administrator and ETL specialist. Holds a BCA degree. Responsible for ensuring external data streams are correctly loaded into analytical systems. 
•	Goals: Ensure daily batch transaction ledgers from branch networks and external payment gateways are ingested, normalized, and indexed without system crashes or data corruption. 
•	Pain Points: Dealing with inconsistently formatted CSV files provided by partner banks (e.g., date formats changing from DD/MM/YYYY to MM/DD/YYYY without warning), leading to failed database imports. 
•	Technical Skill Level: Highly technical; proficient in SQL, data formatting, command-line operations, and understanding data schemas. 
•	Daily Workflow: Uploads batch transaction files via the Ingestion Module, monitors parsing status, reviews staging tables for schema validation errors, resolves data type mismatches, and triggers algorithmic indexing routines. 
•	Product Interaction: Exclusively utilizes the Data Ingestion Portal, Schema Mapping Interface, Data Parsing Error Logs, and System Batch Administration screens. 
Persona 5: The External Auditor 
•	Name: Elena Rostova 
•	Title: Senior Regulatory Auditor (Financial Intelligence Unit) 
•	Background: 10 years of experience auditing financial institutions for government regulatory bodies. Specializes in verifying that banks maintain robust AML detection controls and preserve strict evidentiary chains of custody. 
•	Goals: Verify that the institution correctly identified, investigated, and reported suspicious financial activities in compliance with federal law. Ensure no historical records have been tampered with or retroactively altered. 
•	Pain Points: Navigating messy, disorganized shared folders containing thousands of disconnected PDF files and spreadsheets while trying to reconstruct how an analyst reached a specific conclusion two years prior. 
•	Technical Skill Level: Moderate; skilled at navigating standardized enterprise software and audit dashboards, but requires clear, structured read-only interfaces without complex technical configurations. 
•	Daily Workflow: Logs into the guest audit portal, queries historical cases by date range or regulatory filing ID, reviews the attached transaction evidence and network graphs, and exports read-only audit dossiers for state records. 
•	Product Interaction: Uses Read-Only Case Search, Historical Timeline Viewers, Approved SAR Document Reviewers, and Immutable Audit Log Inspectors. 
Step 6 — User Journey Primary User Journey: End-to-End Investigation Workflow 
[Data Ingestion Operator]         [AML Compliance Analyst]             [Senior Forensic Investigator]         [Compliance Supervisor] 
         │                                   │                                       │                                   │ 
         ▼                                   │                                       │                                   │ 
1.	Upload Raw Ledgers                       │                                       │                                   │ 
 (CSV/JSON Transaction Files)                │                                       │                                   │ 
         │                                   │                                       │                                   │ 
         ▼                                   │                                       │                                   │ 
2.	System Executes Automated                │                                       │                                   │ 
    Parsing & Schema Mapping                 │                                       │                                   │ 
         │                                   │                                       │                                   │ 
         ▼                                   ▼                                       │                                   │ 
3.	Algorithmic Entity Resolution ──► 4. Review Resolution Queue                     │                                   │ 
    (Fuzzy Matching & Deduping)          (Approve/Reject Merges)                     │                                   │ 
                                             │                                       │                                   │ 
                                             ▼                                       │                                   │ 
5.	Analyze Automated Alert                     │                                   │ 
                                         (Structuring / Velocity)                    │                                   │ 
                                             │                                       │                                   │ 
                                             ▼                                       ▼                                   │ 
6.	Open Preliminary Case ──────────► 7. Take Ownership of Case                     │ 
                                         (Attach Initial Flags)               (Deep-Dive Investigation)                  │ 
                                                                                     │                                   │ 
                                                                                     ▼                                   │ 
8.	Launch Relationship Graph                  │ 
                                                                              (Expand Multi-Hop Network)                 │ 
                                                                                     │                                   │ 
                                                                                     ▼                                   │ 
9.	Analyze Event Timeline                     │ 
                                                                              (Correlate Timestamps)                     │ 
                                                                                     │                                   │ 
                                                                                     ▼                                   │ 
10.	Tag Evidentiary Records                    │ 
                                                                              (Add Analyst Annotations)                  │ 
                                                                                     │                                   │ 
                                                                                     ▼                                   ▼ 
11.	Draft Standardized SAR ──────────► 12. 
Review & Approve Case 
                                                                              (Submit for Approval)                  (Digital Sign-Off) 
                                                                                                                         │ 
                                                                                                                         ▼ 
                                                                                                                 13. Export Regulatory File 
                                                                                                                     (Archive Case Folder) 
Detailed Step-by-Step Flow Description 
1.	Data Ingestion & Normalization: The Data Ingestion Operator uploads raw, unindexed CSV/JSON transaction ledgers and customer registry files via the Ingestion Portal. The system validates the schema, maps columns to standardized system attributes, and loads the data into staging tables. 
2.	Automated Entity Resolution: The background processing engine runs fuzzy matching algorithms across all newly ingested records against the historical customer database. It computes confidence scores for potential duplicate identities based on string similarity, shared phone numbers, and common physical addresses. 
3.	Alert Triage & Deduplication Review: The AML Compliance Analyst logs into the system dashboard. They first review the Entity Resolution Queue, confirming or rejecting probabilistic profile merges. Next, they review automated system alerts flagged for high-velocity transfers or potential structuring patterns. 
4.	Case Initiation: Identifying a suspicious cluster of transactions involving an individual operating under two slightly different name spellings, the Analyst clicks "Initiate Investigation Case." They tag the merged entity profile and attach the initial transaction records as primary evidence. 
5.	Network Link Analysis: The Senior Forensic Investigator takes over the active case. Opening the Relationship Mapping workspace, they select the primary suspect node and click "Expand 2 Degrees." The visualizer renders a multi-hop graph revealing that funds deposited by the suspect were systematically transferred to three commercial shell companies, which subsequently wired the combined total to an offshore account. 
6.	Timeline Reconstruction: To verify the sequence of events, the Investigator switches to the Timeline Analysis module. The system plots all transactions, phone number updates, and account openings on an interactive chronological timeline, clearly illustrating a structured deposit spike immediately preceding the offshore wire transfers. 
7.	Evidence Tagging & SAR Drafting: The Investigator selects the specific network visualization snapshot and the corresponding transaction cluster, tagging them as "Formal Evidence." They initiate the "Generate SAR Draft" workflow, where the system pre-populates customer identifiers, transaction totals, and chronological tables into a standardized regulatory report template. The Investigator adds their narrative analysis and submits the case for supervisory review. 
8.	Supervisorial Approval & Case Closure: The Compliance Supervisor receives an automated notification. They review the attached evidence, verify the network graph, and read the investigator's narrative. Confirmed, the Supervisor applies their digital sign-off, locking the case from further editing and generating an immutable, encrypted PDF SAR export for submission to the government Financial Intelligence Unit (FIU). 
Step 7 — Functional Requirements 
Req 
ID 	Module 	Requirement Description 	Priori ty 	User Role(s) 	Dependen
cies 
SEC
-01 	Authentica tion 	The system shall authenticate users via secure 
email/password 
login utilizing Spring Security, Bcrypt password hashing, and session-based authentication. 	High 	All Users 	None 
SEC
-02 	Authorizati on 	The system shall enforce Role-Based Access Control (RBAC) to restrict module access based on assigned user roles (Admin, 
Analyst, 
Investigator, 	High 	All Users 	SEC-01 
 

 	
Requirement Description 
Supervisor, 
Operator, Auditor). 
	 
SEC
-03 	Session Mgmt 	The system shall automatically terminate user sessions after 30 minutes of inactivity and require reauthentication. 	Med 	All Users 	SEC-01 
ING
-01 	Data 
Ingestion 	The system shall provide an interface for Data Operators to upload structured batch files (CSV and JSON) containing transaction ledgers 
and customer 
registries up to 50MB per file. 	High 	Data 
Operator
, Admin 	SEC-02 
ING
-02 	Schema Mapping 	The system shall allow users to visually map uploaded file columns (e.g., tx_amt, sender_name) to standardized system database schema attributes 	High 	Data 
Operator
, Admin 	ING-01 

 	
Requirement Description 
before committing import jobs. 
	 
ING
-03 	Error 
Logging 	The system shall capture and display detailed parsing error logs during batch ingestion, 
highlighting specific row numbers and data type mismatch failures without halting valid row imports. 	Med 	Data 
Operator
, Admin 	ING-01 
RES
-01 	Algorithmi c Dedup 	The system shall execute background fuzzy matching algorithms (Levenshtein distance) on customer names, email addresses, and phone numbers to identify potential duplicate entity profiles. 	High 	System Automat ed 	ING-01 
RES
-02 	Confidenc e Scoring 	The system shall assign a percentage confidence score (0% to 100%) to every identified entity match based 	High 	System Automat ed 	RES-01 

 	
on weighted similarity rules across profile attributes. 
	 
RES
-03 	Merge 
Review UI 	The system shall provide a dedicated review queue where Analysts can manually inspect side-by-side profile comparisons and either "Approve Merge" or "Reject Match" for matches scoring between 70% and 89%. 	High 	Analyst, Investiga tor 	RES-02 
RES
-04 	AutoMerge 
Rules 	The system shall automatically merge entity profiles into a single unified Golden Record when the algorithmic confidence score equals or exceeds 90%, logging the automatic merge in the audit trail. 	Med 	System Automat ed 	RES-02 
MA
P01 	Graph 
Visualizer 	The system shall render an interactive 2D network graph 	High 	Analyst, Investiga
tor, 	RES-04 
 
Requirement Description 
 	
visualizer (using lightweight frontend libraries such as Vis.js or 
Cytoscape.js) displaying entities as nodes and financial transactions/relatio nships as edges. 
	 	
Supervis
or 
	 
MA
P02 	Network Expansion 	The system shall allow users to click any entity node within the graph visualizer and expand 
relationships up to three degrees of separation (N-hop traversal) in real time. 	High 	Analyst, Investiga tor 	MAP-01 
MA
P03 	Edge 
Filtering 	The system shall allow users to filter relationship edges dynamically within the graph based on transaction amount thresholds, date ranges, and relationship types (e.g., "Wire 
Transfer," "Shared Address"). 	Med 	Analyst, Investiga tor 	MAP-01 

MA
P04 	Graph 
Snapshot 	The system shall allow users to capture a visual snapshot of the current network graph state and save it directly into an active investigation case folder as static evidence. 	Med 	Investiga tor 	MAP-01, CAS-01 
TIM
-01 	Chrono Timeline 	The system shall generate an interactive chronological timeline plotting all financial transactions, account modifications, and entity relationship events associated with selected entities. 	High 	Analyst, Investiga tor 	RES-04 
TIM
-02 	Velocity Alerting 	The system shall highlight time periods on the timeline where transaction frequency or volume exceeds statutory thresholds (e.g., flagging structuring 	High 	Analyst, Investiga tor 	TIM-01 

 	
Requirement Description 
spikes of >3 cash deposits within 48 hours). 
	 
CA
S01 	Case 
Creation 	The system shall allow authorized users to create a new Investigation Case, assigning a unique Case ID, 
title, initial priority 
level (Low, Medium, High, Critical), and 
primary investigative narrative. 	High 	Analyst, Investiga tor 	SEC-02 
CA
S02 	Evidence Tagging 	The system shall allow users to attach specific transaction records, entity profiles, network graph snapshots, and external uploaded documents (PDFs) to an active case as tagged evidence. 	High 	Analyst, Investiga tor 	CAS-01 
CA
S03 	Analyst Notes 	The system shall provide a 
collaborative, timestamped notetaking interface 	Med 	Analyst, Investiga
tor, 
Supervis
or 	CAS-01 
 

 	
within each case where investigators 
can log field observations, interview summaries, and analytical hypotheses. 
	 
CA
S04 	State 
Workflow 	The system shall enforce a formal 
case status state machine: New ──► 
Under Investigation 
──► Pending 
Supervisor Review 
──► Approved / Closed (or Rejected / Reopened). 	High 	Investiga
tor, 
Supervis
or 	CAS-01 
CA
S05 	Supervisor y Review 	The system shall restrict the ability to transition a case to Approved / Closed exclusively to users 
holding the Compliance 
Supervisor or 
Administrator role. 	High 	Supervis
or, 
Admin 	CAS-04 
SC
H-
01 	Boolean Search 	The system shall provide a global search interface allowing users to query entities, 	High 	All Users 	ING-01 

 	
transactions, and cases using compound boolean operators (AND, OR, NOT) across multiple data fields. 
	 
SC
H-
02 	Filtered Querying 	The system shall support multiparameter filtering on search results, including numeric date ranges, 
minimum/maximu
m transaction amounts, and specific sending/receiving banking institutions. 	Med 	All Users 	SCH-01 
DS
H-
01 	Ops 
Dashboard 	The system shall present an operational dashboard displaying aggregated KPI metrics: Total Active Cases, Alerts 
Pending Review, 
Average Case Resolution Time, and Total 
Suspicious Value Tracked. 	High 	All Users 
(RoleScoped) 	CAS-01 

DS
H-
02 	Risk 
Heatmaps 	The system shall display visual statistical charts (bar charts, pie charts via Chart.js) categorizing active investigations by risk severity, branch origin, and financial crime typology. 	Med 	Supervis
or, 
Admin 	DSH-01 
REP
-01 	SAR 
Generation 	The system shall automatically generate a standardized Suspicious Activity Report (SAR) document prepopulated with case evidence, transaction ledgers, and entity profiles upon investigator request. 	High 	Investiga
tor, 
Supervis
or 	CAS-02, CAS-05 
REP
-02 	PDF/CSV 
Export 	The system shall allow supervisors to export approved SAR documents and underlying evidentiary transaction ledgers into encrypted, read-only PDF and CSV file formats. 	High 	Supervis
or, 
Auditor 	REP-01 
 

NO
T-01 	System 
Alerting 	The system shall generate inapplication notifications for users when a case is assigned to them, when an algorithmic match requires review, or when a case status changes. 	Low 	All Users 	CAS-04 
AD
M-
01 	User 
Manageme
nt 	The system shall provide an administrative interface to create, edit, suspend, and assign role permissions to user accounts. 	High 	Admin 	SEC-02 
AD
M-
02 	Threshold Config 	The system shall allow administrators to modify systemwide algorithmic matching thresholds (e.g., changing the automerge similarity threshold from 90% to 92%). 	Med 	Admin 	RES-02 
AU
D-
01 	Immutable 
Audit 	The system shall record an immutable, timestamped audit log of every critical system action: user logins, data file uploads, entity merges, case status changes, and report exports. 	High 	System Automat ed 	All 
Modules 
AU
D-
02 	Audit 
Inspection 	The system shall provide a dedicated, readonly audit log inspection interface where 
Administrators and External Auditors can filter and review historical system activity logs. 	High 	Admin, Auditor 	AUD-01 
Step 8 — Non-Functional Requirements Performance & Latency 
•	Query Response Time: Standard database queries, dashboard metric aggregations, and single-entity profile retrievals must execute and render in less than 1,000 milliseconds (1 second) under normal operational loads. 
•	Graph Rendering Latency: Multi-hop relationship graph expansions (up to 2 degrees of separation involving up to 100 connected nodes and edges) must compute and render in the frontend browser in less than 2,500 milliseconds (2.5 seconds). 
•	Batch Processing Throughput: The data ingestion engine must be capable of parsing, validating, and staging a structured CSV file containing 10,000 transaction records within 60 seconds on standard server hardware. Scalability 
•	Data Volume Scaling: The relational database architecture must be optimized via proper primary key design, foreign key indexing, and composite indexing to maintain performance degradation below 15% when scaled from 10,000 to 250,000 historical transaction records. 
•	Concurrent User Support: The application backend must support a minimum of 25 concurrent active user sessions executing simultaneous investigative queries and graph visualizer rendering without thread pool starvation or session drops. 
Reliability & Availability 
•	System Availability: The platform must achieve a target operational uptime of 99.5% during scheduled business working hours (8:00 AM to 8:00 PM IST), excluding scheduled maintenance windows. 
•	Transactional Integrity: All database operations modifying case states, entity merges, or financial ledger imports must be wrapped in strict ACID-compliant relational transactions (@Transactional). If any step in a multi-record merge or case status update fails, the entire transaction must cleanly roll back without leaving orphaned records or partial state mutations. Security & Data Protection 
•	Cryptographic Security: User passwords must never be stored in plain text; all credentials must be salted and hashed using industry-standard Bcrypt algorithm with a minimum work factor of 10. 
•	Transport Layer Security: All data transmitted between the client web browser and the Spring Boot backend must be encrypted in transit via HTTPS / TLS 1.3 protocols (simulated in local development environments via self-signed SSL certificates). 
•	Input Sanitization & Injection Defense: All user inputs across search bars, login forms, and case notes must be rigorously validated and sanitized using parameterized JDBC prepared statements and Hibernate ORM bindings to prevent SQL Injection (SQLi) and Cross-Site Scripting (XSS) attacks. 
•	Sensitive Data Masking: Personally Identifiable Information (PII) such as national identity numbers or bank account strings must be dynamically masked 
 
on the UI (e.g., displaying XXXX-XXXX-1234) for users holding the low-tier Data Operator or Guest Auditor roles. Accessibility & Usability 
•	Visual Clarity: The user interface must adhere to WCAG 2.1 Level AA color contrast ratios, ensuring that critical alerts, risk heatmaps, and network relationship nodes remain clearly distinguishable for users with color vision deficiencies. 
•	Error Communication: System error messages (e.g., failed file uploads, invalid login attempts, malformed search queries) must be displayed via clear, nontechnical human-readable toast notifications or alert banners, explicitly guiding the user on how to resolve the error. Maintainability & Extensibility 
•	Architectural Decoupling: The codebase must strictly adhere to Layered 
Architecture principles, separating Presentation (Controllers/JSP/HTML), Business Logic (Service Layer), Data Access (JPA/Hibernate Repositories), and Domain Models (Entities). 
•	Code Documentation: All core algorithmic classes (particularly the entity resolution math and graph traversal services) must include detailed JavaDoc annotations explaining method inputs, outputs, mathematical weights, and thrown exceptions. 
•	Configuration Externalization: All system parameters—such as database connection strings, file upload directory paths, JWT secret keys, and algorithmic confidence percentage thresholds—must be externalized into application configuration properties (application.properties or .yaml), allowing system tuning without recompiling Java source code. Browser Compatibility & Responsiveness 
•	Modern Browser Support: The web interface must be fully tested and operational across the latest stable releases of Google Chrome, Mozilla Firefox, Microsoft Edge, and Apple Safari without layout breaking or JavaScript script errors. 
•	Responsive Layout: While optimized for 1080p desktop monitors (the primary display environment for financial analysts), all administrative dashboards, search portals, and case management tables must utilize Bootstrap 5 responsive grid layouts to remain functional and readable on standard tablet resolutions (768px minimum width). 
Step 9 — MVP Scope (MoSCoW Prioritization) 
The following matrix establishes the exact scope boundaries for Version 1 (The Semester VI Undergraduate Major Project MVP), distinguishing mandatory academic deliverables from future production-scale enhancements. 
+-----------------------------------------------------------------------------------+ 
|                                   MUST HAVE (MVP)                                 | 
|  • Spring Security RBAC Authentication (Admin, Analyst, Investigator, Supervisor) | 
|  • Batch CSV/JSON Ledger Upload & Staging Table Mapping                           | 
|  • Levenshtein Distance Algorithmic Entity Deduping & Confidence Scoring          | 
|  • Side-by-Side Entity Resolution Review Queue (Approve/Reject Merges)            | 
|  • Interactive 2D Network Graph Visualizer (Vis.js / Cytoscape.js up to 2-hop)    | 
|  • Chronological Transaction & Event Timeline Visualizer                          | 
|  • Core Case Management (Create Case, Attach Evidence, State Machine Workflow)    | 
|  • Compound Boolean Search & Multi-Parameter Transaction Filtering                | 
|  • Standardized PDF Suspicious Activity Report (SAR) Export                       | |  • Immutable System Audit Log & Read-Only Auditor View                            | 
+-----------------------------------------------------------------------------------+ 
                                          │ 
+-----------------------------------------▼-----------------------------------------+ 
|                                  SHOULD HAVE (MVP)                                | 
|  • Automated Structuring / Smurfing Velocity Alert Rules                          | 
|  • Operational Summary Dashboard with Chart.js Risk Heatmaps                      | 
|  • In-Application Toast Notifications for Case Assignments                        | 
|  • Administrative UI for Configuring Matching Threshold Weights                   | 
|  • Visual Graph Snapshot Capture to Case Evidence Folder                          | 
+-----------------------------------------------------------------------------------+ 
                                          │ 
+-----------------------------------------▼-----------------------------------------+ 
|                                 COULD HAVE (Bonus)                                | 
|  • Exporting Network Relationship Graphs as GraphML or GEXF files                 | 
|  • Advanced Geo-Tagging Map View of Branch Transaction Locations                  | 
|  • Inter-Case Cross-Referencing (Flagging entities shared across distinct cases)  | 
|  • Dark Mode UI Theme for Low-Light Analyst Workspaces                            | 
+-----------------------------------------------------------------------------------+ 
                                          │ 
+-----------------------------------------▼-----------------------------------------+ 
|                                 WON'T HAVE (Version 1)                            | 
|  • Real-time Apache Kafka / RabbitMQ Live Payment Gateway Streaming               | 
|  • Deep Learning / Graph Neural Network (GNN) Risk Scoring Models                 | 
|  • Native Graph Database Integration (Neo4j / Amazon Neptune migration)           | 
|  • Enterprise Active Directory / LDAP / SSO OAuth2 Identity Provider Integration  | 
|  • Direct Automated XML Integration with Government Regulatory API Endpoints      | 
+-----------------------------------------------------------------------------------+ 
Step 10 — Feature Breakdown Feature 1: Algorithmic Entity Resolution Engine 
•	Purpose: To identify and consolidate fragmented customer identities across independent financial ledgers by calculating probabilistic string similarity and attribute overlap. 
•	Description: A background Java service that executes automated comparisons between newly ingested customer records and existing system records. It evaluates Full Names, Phone Numbers, Email Addresses, and Physical 
Addresses using a weighted Levenshtein distance algorithm to generate a unified similarity score between 0% and 100%. 
•	Inputs: Raw customer demographic strings from ingested staging tables (first_name, last_name, phone_number, email_address, national_id_string). 
•	Outputs: A database record in the entity_match_candidates table containing: source_entity_id, target_entity_id, confidence_score, match_status 
(PENDING_REVIEW, AUTO_MERGED, MANUAL_MERGED, REJECTED), and attribute-level match breakdown. 
•	Business Rules: 
1.	If confidence_score ≥ 90%, the system automatically merges the records into a single Golden Entity profile and logs the automated action. 
2.	If 70% ≤ confidence_score < 90%, the system flags the pair as PENDING_REVIEW and routes it to the AML Analyst Review Queue. 
3.	If confidence_score < 70%, the match is discarded as distinct individuals. 
4.	Exact matches on unique statutory identifiers (e.g., National Tax ID) automatically trigger a 100% confidence score regardless of minor name spelling variations. 
•	Success Criteria: The engine must correctly link at least 85% of simulated test records containing intentional typographical errors (e.g., "Anil Kumar" vs "A. Kumar" sharing identical phone numbers) within a 10,000-record dataset in under 30 seconds. 
•	Validation Rules: Strings must be normalized prior to algorithmic comparison (converting to lowercase, stripping leading/trailing whitespace, removing standard punctuation and honorifics such as "Mr.", "Mrs.", "Dr."). 
•	Error Handling: If an ingested record contains null or malformed data in primary comparison fields (e.g., missing both name and phone number), the engine must log a DataNormalizationException to the system parsing log and skip the record without halting the batch processing queue. 
Feature 2: Multi-Hop Relationship Network Visualizer 
•	Purpose: To empower investigators to visually discover hidden connections, circular fund movements, and indirect relationships between suspicious financial entities. 
•	Description: An interactive graphical workspace embedded within the browser presentation layer. Utilizing lightweight JavaScript graph libraries (Vis.js / Cytoscape.js), it dynamically translates relational database records (entities and transaction foreign keys) into visual nodes and directional edges, allowing interactive drag-and-drop manipulation and network expansions. 
•	Inputs: A primary selected entity_id and user-selected filter parameters (number of traversal hops 𝑁 ∈ {1,2,3}, date range bounds, minimum transaction value threshold). 
•	Outputs: A visual interactive HTML5 canvas displaying: 
o	Nodes: Styled icons representing Persons (blue circles), 
Organizations/Shell Companies (purple squares), and Bank Accounts (green hexagons). 
o	Edges: Directional arrows connecting nodes, labeled with relationship types ("Wired Funds To", "Shared Director", "Shared Address") and aggregated transaction values. 
•	Business Rules: 
1.	The initial rendering must display the primary selected entity (Degree 0) and all directly connected entities (Degree 1). 
2.	Clicking an unexpanded node and selecting "Expand Network" queries the database for Degree 𝑁 + 1 connections and dynamically appends them to the existing graph. 
3.	Edges representing financial transactions exceeding statutory reporting thresholds (e.g., >₹50,000) must be visually highlighted in bold crimson red. 
•	Success Criteria: The canvas must render a 2-degree network expansion comprising up to 50 distinct nodes and 100 inter-connecting edges in under 2.5 seconds without UI freezing or browser memory leaks. 
•	Validation Rules: The backend traversal service must enforce cycle detection during recursive SQL queries/CTEs to prevent infinite loops when mapping circular financial transactions (e.g., Account A → Account B → Account C → Account A). 
•	Error Handling: If an investigator requests a 3-degree expansion that results in a result set exceeding 200 nodes (which would cause visual clutter and rendering lag), the backend must intercept the query, abort rendering, and display a warning toast: "Network expansion exceeds visual limits (200+ connected nodes). Please apply stricter date or amount filters." 
Feature 3: Collaborative Case Management & SAR Export 
•	Purpose: To provide a secure, auditable, centralized workspace where analysts and investigators can compile evidentiary dossiers and generate standardized government compliance reports. 
•	Description: A workflow-driven module that bundles suspicious entities, flagged transactions, network graph snapshots, and investigative narratives into a formal Case object governed by strict state transitions. Once approved by a supervisor, the module compiles the dossier into an immutable, regulatory-compliant Suspicious Activity Report (SAR) PDF. 
•	Inputs: Case metadata (Title, Priority, Narrative), tagged database records (list of transaction_ids and entity_ids), uploaded external evidence files, and supervisory digital approval signatures. 
•	Outputs: 
1.	An active Case Workspace with timestamped collaboration logs. 
2.	An exported, standardized PDF Suspicious Activity Report containing formatted header data, summary metrics, tabular transaction schedules, and attached visual network graphs. 
•	Business Rules: 
1.	A case must follow a strict linear progression: New → Under Investigation → Pending Supervisor Review → Approved/Closed (or Rejected/Reopened). 
2.	Only users assigned the Compliance Supervisor or System 
Administrator role can transition a case from Pending Supervisor Review to Approved/Closed. 
3.	Once a case transitions to Approved/Closed, all underlying tagged evidence, investigator narratives, and attached records are permanently locked against further modification or deletion. 
4.	An SAR export cannot be generated for any case that has not reached the Approved/Closed state. 
•	Success Criteria: An investigator must be able to select 10 tagged transaction records, attach a relationship graph snapshot, draft a 500-word narrative, and generate a fully formatted, print-ready PDF SAR document in less than 5 seconds upon supervisory approval. 
•	Validation Rules: The case submission form must validate that at least one primary suspect entity and at least one supporting evidentiary transaction record are attached before allowing transition to Pending Supervisor Review. 
•	Error Handling: If an investigator attempts to export an SAR for an unapproved case, the system must block the export action and display an access denial message: "Regulatory SAR export restricted: Case #CAS-XXXX has not received required supervisory approval sign-off." 
Step 11 — User Stories 
 

US-
01 	Security 	As an Admin, I want to create user accounts and assign specific role permissions, so that system access is restricted based on organizational responsibilities. 	1.	Admin can access user creation form. 
  
2.	Form requires Email, Full Name, Password, and Role selection. 
  
3.	System prevents creation of duplicate email addresses. 
  
4.	Newly created user can immediately log in with assigned role permissions. 
US-
02 	Security 	As a User, I want to log into the platform using my secure credentials, so that I can access my role-specific workspace and tools. 	1.	Login page accepts valid email and password. 
  
2.	Invalid credentials display an error: "Invalid username or password." 
  
3.	Account locks for 15 minutes after 5 consecutive failed login attempts. 

 	
 
 
4. Successful login redirects to the appropriate role dashboard. 

US-
03 	Security 	As a User, I want my active session to automatically log out after 30 minutes of 
inactivity, so that unauthorized individuals cannot access sensitive data if I leave my desk. 	1.	System monitors user activity (mouse movement, clicks, keyboard input). 
 
 
2.	Warning modal appears at 28 minutes of inactivity. 
 
 
3.	At 30 minutes, session terminates and redirects to login page. 
  
4.	Attempting to navigate back requires reauthentication. 
US-
04 	Security 	As an Admin, I want to force a password reset for any user account, so that I can secure the platform if an employee's credentials are compromised. 	1. Admin dashboard includes a "Force Password Reset" action button. 
  

 	
2.	Triggering the action invalidates the user's current session. 
  
3.	User is forced to create a new password upon their next login attempt. 

US-
05 	Ingestion 	As a Data Operator, I want to upload batch CSV transaction ledgers via a web interface, so that external banking data can be loaded into the intelligence system without manual SQL insertions. 	1.	Interface supports dragand-drop or file browser upload for .csv files up to 50MB. 
  
2.	Upload displays a realtime progress bar. 
  
3.	System rejects nonCSV/JSON file extensions with an clear error message. 
US-
06 	Ingestion 	As a Data Operator, I want to visually map columns from uploaded CSV files to system database fields, so that differently formatted banking ledgers can be standardized during import. 	1.	System displays a preview of the first 5 rows of the uploaded file. 
 
 
2.	Dropdown menus allow mapping CSV headers (e.g., Amt, TxDate) to schema 

 	
fields (transaction_amount, timestamp). 
  
3. System prevents submission if mandatory fields (e.g., Amount, Sender, Receiver) are unmapped. 

US-
07 	Ingestion 	As a Data Operator, I want to view detailed parsing error logs after a batch import, so that I can identify and fix specific rows that failed to load due to data formatting issues. 	1.	System displays an import summary modal: Total Rows, Successfully Inserted, Failed Rows. 
  
2.	Failed rows are listed with specific row numbers and explicit error descriptions (e.g., "Row 452: Invalid date format"). 
  
3.	Valid rows are committed to the database even if other rows fail. 
US-
08 	Ingestion 	As an Admin, I want to view a historical log of all batch data ingestion 
jobs, so that I can track when data was updated and by whom. 	1.	Admin UI displays an Ingestion History table. 
  
2.	Table shows Job ID, 
Timestamp, Operator Name, 

 	
Source File Name, Total Records, and Status. 
  
3. Table supports sorting by date and filtering by operator name. 

US-
09 	Ingestion 	As a Data Operator, I want to purge corrupted or erroneously uploaded batch staging datasets, so that bad data does not pollute analytical algorithms. 	1.	Operator can select a specific Batch ID from the staging tables and click "Purge Batch." 
 
 
2.	System requires confirmation via a secondary prompt modal. 
  
3.	All records linked to that specific Batch ID are completely removed from staging tables. 
US-
10 	Deduping 	As an Analyst, I want the system to automatically identify potential duplicate customer profiles using fuzzy string matching, so that I don't have to manually search for misspelled names 	1. Background task evaluates new records against existing records. 
 
 
 

 	
across thousands of records. 
	
2.	Calculates Levenshtein distance on names, emails, and phone numbers. 
  
3.	Generates match candidate pairs with percentage confidence scores between 0% and 100%. 

US-
11 	Deduping 	As an Analyst, I want to review a dedicated queue of potential entity matches scoring between 70% and 89%, 
so that I can apply human judgment to ambiguous identity overlaps. 	1.	Dedicated "Resolution 
Queue" UI lists all pending match candidates. 
  
2.	Clicking a candidate displays a side-by-side comparison table highlighting matching and conflicting attributes. 
 
 
3.	Includes clear "Approve Merge" and "Reject Match" action buttons. 
US-
12 	Deduping 	As an Analyst, I want the system to automatically merge profile records scoring 
90% or higher confidence, so that 	1. System automatically merges candidate pairs where score ≥ 90%. 
  

 	
obvious duplicates are consolidated instantly without wasting my time on manual review. 
	
2.	A single Golden Record is created combining all unique transaction foreign keys and contact attributes. 
 
 
3.	The action is recorded in the audit log as 
"AUTO_MERGED by System 
Algorithm." 

US-
13 	Deduping 	As an Investigator, I want to manually initiate a force-merge between two entity profiles that algorithmic scoring missed, so that I can consolidate identities when I uncover external intelligence confirming they are the same person. 	1.	Investigator can search and select two distinct Entity IDs in the manual merge tool. 
  
2.	System displays side-byside profiles and requires a mandatory text rationale for the merge. 
  
3.	Upon confirmation, profiles merge into a single Golden Record and update all linked graphs. 
US-
14 	Deduping 	As an Admin, I want to configure the percentage threshold weights for algorithmic entity resolution, so that I can tune system 	1. Admin settings interface displays adjustable sliders or number inputs for matching rules. 

 	
sensitivity to reduce false positives or false negatives. 
	
 
 
2.	Allows setting custom weights for Name (e.g., 50%), Phone (e.g., 30%), Address (e.g., 20%). 
  
3.	Allows adjusting automerge threshold (default 90%) and manual review threshold (default 70%). 

US-
15 	Mapping 	As an Investigator, I want to view an interactive 2D network graph of an entity's financial relationships, 
so that I can visually understand who they are transacting with. 	1.	Selecting an entity and clicking "View Network" launches the graph workspace. 
  
2.	Selected entity renders as a central node. 
  
3.	All entities that sent or received funds to/from the central entity render as connected nodes with directional arrows. 
US-
16 	Mapping 	As an Investigator, I want to click a node on the network graph and 	1. Right-clicking or selecting an unexpanded node reveals 

 	
expand its relationships up to 3 degrees of separation, so that I can trace multi-hop fund transfers across shell company networks. 
	
an "Expand Connections" option. 
  
2.	Clicking expands the graph to fetch and render Degree 2 and Degree 3 connected nodes. 
 
 
3.	New nodes animate smoothly into the layout without resetting existing node positions. 

US-
17 	Mapping 	As an Investigator, I want to filter the network graph edges by transaction amount and date range, so that I can hide low-value noise and focus on major financial transfers during a specific crime window. 	1.	Graph workspace includes a sidebar with filter controls: Minimum Amount slider, Start/End Date pickers. 
 
 
2.	Applying filters 
dynamically hides edges and orphan nodes that do not meet criteria. 
  
3.	Clicking "Reset Filters" restores the complete unfiltered network view. 
 

US-
18 	Mapping 	As an Investigator, I want edges exceeding statutory reporting thresholds to be visually highlighted on the graph, so that highvalue suspicious transfers immediately draw my attention. 	1.	Any edge representing an aggregated transaction total 
≥ ₹50,000 renders in bold, thick crimson red. 
  
2.	Hovering over the edge displays a tooltip showing exact transaction count and total monetary value. 
 
 
3.	Standard edges render in thin neutral gray. 
US-
19 	Mapping 	As an Investigator, I want to capture a visual snapshot of the current network graph layout and save it directly to my active case folder, so that I can preserve visual evidence for my final report. 	1.	Graph workspace includes a "Save Snapshot to Case" button. 
 
 
2.	Clicking prompts user to select an active Case ID and enter an evidence caption. 
 
 
3.	System renders the canvas to an image (PNG/JPG) and attaches it to the selected case's evidence repository. 

US-
20 	Timeline 	As an Investigator, I want to view an interactive 
chronological timeline 
of an entity's transactions and account events, so that I can reconstruct the exact historical sequence of suspicious activities. 	1.	Selecting an entity and clicking "View Timeline" renders a chronological horizontal or vertical axis. 
 
 
2.	Plots all deposits, withdrawals, profile modifications, and linked account creations as discrete time-stamped markers. 
  
3.	Clicking a marker displays full transaction metadata in a side panel. 
US-
21 	Timeline 	As an Analyst, I want the timeline to automatically flag structuring patterns (e.g., multiple cash deposits just below statutory limits within 48 hours), so that I can quickly identify smurfing behavior. 	1.	System scans timeline data for consecutive deposits between ₹40,000 and ₹49,999 occurring within a 48-hour window. 
  
2.	Clusters meeting this rule are highlighted with a prominent yellow/red "Structuring Alert" badge on the timeline. 
  

 	
Acceptance Criteria 
3. Clicking the badge summarizes the structuring pattern details. 

US-
22 	Timeline 	As an Investigator, I want to zoom in and out on the chronological timeline (from multiyear views down to minute-by-minute views), so that I can analyze both long-term behavioral shifts and rapid same-day transfer bursts. 	1.	Timeline interface supports mouse-wheel zooming and UI scale buttons (Years, Months, Days, Hours). 
  
2.	Markers dynamically cluster when zoomed out and expand into individual events when zoomed in. 
 
 
3.	Smooth UI transitions without data dropping. 
US-
23 	Timeline 	As an Investigator, I want to compare the chronological timelines of two distinct entities stacked side-by-side, so that I can identify synchronized trading or coordinated fund transfers between coconspirators. 	1.	Timeline UI includes an "Add Entity to Compare" search bar. 
 
 
2.	Selecting a second entity renders a parallel timeline directly below the first. 
  
3.	Scrolling or zooming one timeline automatically 
 

 	
Acceptance Criteria 
synchronizes the time axis of the second timeline. 

US-
24 	Case Mgmt 	As an Analyst, I want to create a new formal investigation case from an automated alert, so that I can begin organizing evidence and tracking my analytical findings. 	1.	Alert view includes a "Create Case" button. 
 
 
2.	Form auto-populates primary entity details and alert triggers. 
 
 
3.	User inputs Case Title, 
Initial Priority 
(Low/Med/High/Critical), and Preliminary Notes. 
 
 
4.	System generates a unique Case ID (e.g., CAS-20260042). 
US-
25 	Case Mgmt 	As an Investigator, I want to attach specific transaction records and external PDF documents to my active case folder, so that all relevant proof is stored in a single, centralized evidentiary repository. 	1.	Case workspace includes an "Evidence Repository" tab. 
  
2.	Users can search system transactions and click "Tag to Case." 
 
 
Acceptance Criteria 
 	
3.	Users can upload external files (PDFs, bank statements up to 25MB). 
  
4.	All attached items display who added them and timestamped proof of attachment. 

US-
26 	Case Mgmt 	As an Investigator, I 
want to add timestamped 
investigative field notes to a case folder, so that I can document my analytical hypotheses and ongoing investigative steps for my team. 	1.	Case workspace includes a "Case Notes / Narrative" tab with a rich-text editor. 
  
2.	Adding a note timestamps the entry and attributes it to the logged-in investigator. 
  
3.	Notes are appended sequentially; existing notes cannot be retroactively edited or deleted to preserve evidentiary integrity. 
US-
27 	Case Mgmt 	As an Investigator, I want to submit my completed investigation case to my supervisor for formal review, so that the findings can be 	1. Case workspace includes a "Submit for Supervisory Review" action button. 
  
Acceptance Criteria 
 	
verified and approved for regulatory filing. 
	
2.	System validates that at least 1 entity, 1 evidentiary record, and 1 narrative note exist. 
 
 
3.	Case status transitions from Under Investigation to Pending Supervisor Review. 
  
4.	Case becomes read-only for the investigator. 

US-
28 	Case Mgmt 	As a Supervisor, I want to approve or reject cases submitted for review, so that I can maintain institutional quality control over regulatory reporting. 	1.	Supervisor dashboard features a "Cases Pending Review" queue. 
  
2.	Supervisor can review all attached evidence, notes, and graphs. 
  
3.	Clicking "Approve" transitions case to Approved/Closed. 
 
 
4.	Clicking "Reject" requires mandatory feedback text and 

 	
Acceptance Criteria 
returns case to Under Investigation status. 

US-
29 	Case Mgmt 	As a Supervisor, I want to reassign an active investigation case from one analyst to another, so that I can balance team workloads or cover for employee absences. 	1.	Supervisor can open any active case and click "Reassign Investigator." 
  
2.	Dropdown lists all active users with Analyst or Investigator roles. 
  
3.	Selecting a new user updates case ownership, logs the transfer in the audit trail, and sends an alert to the new assignee. 
US-
30 	Search 	As a User, I want to perform global boolean searches across all system entities, transactions, and cases, so that I can quickly locate specific records using complex search logic. 	1.	Global search bar supports boolean operators: AND, OR, NOT, and exact phrase quotation marks. 
 
 
2.	Search queries across 
Entity Names, IDs, Case Titles, and Transaction 
References simultaneously. 
  
 

 	
Acceptance Criteria 
3. Results are categorized into distinct tabs: Entities, Transactions, Cases. 

US-
31 	Search 	As an Investigator, I want to apply multiparameter filters to transaction search results (e.g., date ranges, minimum values, bank branch origin), so that I can isolate specific data subsets from millions of rows. 	1.	Search results page includes an expandable "Advanced Filters" panel. 
  
2.	Supports filtering by Date 
Range, Min/Max Monetary 
Amount, Sender Bank, Receiver Bank, and Transaction Type. 
  
3.	Filters execute via optimized database indexing with sub-second response times. 
US-
32 	Search 	As an Investigator, I want to save my frequently used search queries and filter parameters, so that I can re-run complex surveillance searches daily with a single click. 	1.	Search interface includes a "Save Query" button. 
 
 
2.	User inputs a custom name for the saved search (e.g., "High Value Wire - Sangli Branch"). 
  

 	
3. Saved searches appear in a dedicated "My Saved Searches" sidebar menu for instant execution. 

US-
33 	Reporting 	As an Investigator, I want the system to automatically generate a pre-populated Suspicious Activity Report (SAR) from my approved case data, so that I don't have to spend days manually typing tabular data into official reporting templates. 	1.	Within an 
Approved/Closed case, 
investigator clicks "Generate SAR Document." 
  
2.	System extracts case metadata, tagged entity details, transaction schedules, and narrative notes. 
  
3.	Populates a standardized regulatory SAR template (HTML/PDF preview). 
US-
34 	Reporting 	As a Supervisor, I want to export an approved SAR document as an encrypted, read-only PDF file, so that I can securely submit the formal filing to government regulatory authorities. 	1.	Supervisor clicks "Export PDF SAR" within an approved case. 
  
2.	System generates a clean, professional PDF document with institutional branding, page numbers, and tabular formatting. 

 	
 
 
3. PDF is generated with read-only security permissions to prevent external tampering. 

US-
35 	Reporting 	As an Investigator, I want to export tabular transaction evidence associated with a case into a clean CSV file, so that I can provide structured data schedules to external law enforcement agencies upon subpoena. 	1.	Case evidence repository includes an "Export Evidence to CSV" button. 
  
2.	System compiles all tagged transaction records into a formatted .csv file. 
 
 
3.	Exported CSV includes full metadata headers: 
Transaction ID, Timestamp, Sender, Receiver, Amount, 
Branch. 
US-
36 	Dashboard 	As a Supervisor, I want to view an operational summary dashboard displaying real-time team KPIs and risk heatmaps, so that I can monitor institutional threat levels and analyst productivity at a glance. 	1.	Dashboard displays toplevel metric cards: Total Active Cases, Pending Alerts, Avg Case Close Time (Days), Total Suspicious Value (₹). 
  
2.	Interactive Chart.js graphs display: Cases by Crime 

 	
Typology (Pie Chart), Alerts by Branch (Bar Chart). 
  
3. Data auto-refreshes every 15 minutes. 

US-
37 	Audit 	As an Admin, I want the system to automatically 
record an immutable audit trail of every critical action taken by any user, so that we maintain total transparency and evidentiary chain of custody. 	1.	System automatically captures timestamped log entries for: Logins, Logouts, File Uploads, Entity Merges, Case Status Changes, and Report Exports. 
  
2.	Log entries record: 
Timestamp, User ID, IP 
Address, Action Type, Target Record ID, and Before/After State. 
  
3.	Audit log records cannot be edited or deleted by any 
user, including 
Administrators. 
US-
38 	Audit 	As an External Auditor, I want to filter and inspect historical system audit logs by date range, user, and action type, so that I 	1. Dedicated Read-Only 
Audit Portal allows filtering by Date Bounds, User Email, and Action Category. 
 

 	
can independently verify compliance during regulatory inspections. 
	
 
 
2.	Results display in a clean, paginated table. 
 
 
3.	Auditor can click any log entry to view detailed JSON/tabular before/after data payloads. 

US-
39 	Audit 	As an External Auditor, I want to export filtered system audit logs into a verified CSV or PDF report, so that I can retain permanent proof of institutional compliance for state regulatory archives. 	1.	Audit Portal includes an "Export Audit Log" action button. 
  
2.	Exports the currently filtered log result set into a structured .csv or .pdf file. 
  
3.	Export file includes a system-generated cryptographic verification hash in the document footer. 
US-
40 	Settings 	As a User, I want to customize my personal profile settings and UI display themes (such as toggling Dark Mode), so that I can optimize my 	1. User settings interface allows updating display name and contact phone number. 
 	
workspace for long, comfortable investigative sessions. 
	
 
 
2.	Includes a toggle switch for UI Color Theme: Light Mode (default) vs. Dark Mode. 
  
3.	Toggling Dark Mode immediately updates CSS variables to high-contrast dark backgrounds without requiring a page reload. 

Step 12 — Use Cases Use Case 1: Ingesting and Resolving Disparate Customer Ledgers 
•	Primary Actor: Data Ingestion Operator (Siddharth Joshi) 
•	Secondary Actors: Automated Entity Resolution Engine, AML Compliance Analyst (Ananya Sharma) 
•	Preconditions: 
1.	The Data Operator is logged into the platform with valid operational permissions. 
2.	The operator possesses an external banking ledger CSV file 
(branch_sangli_may2026_ledgers.csv) containing 10,000 raw transaction and customer records. 
•	Main Flow: 
1.	The Operator navigates to the Data Ingestion Portal and drags branch_sangli_may2026_ledgers.csv into the upload drop-zone. 
2.	The system inspects the file header, parses the first 5 rows, and presents the Schema Mapping Interface. 
3.	The Operator maps the external CSV columns to system attributes (e.g., mapping Cust_Name → first_name + last_name, Phone_Num → phone_number, Tx_Val → transaction_amount). 
4.	The Operator clicks Execute Batch Import. 
5.	The system imports the records into database staging tables, validating data types. Valid rows are committed; 12 rows containing malformed date strings are flagged and written to the Parsing Error Log. 
6.	Upon completion of the batch import, the system automatically triggers the background Algorithmic Entity Resolution Engine. 
7.	The Resolution Engine scans newly imported customer profiles against existing database records using Levenshtein distance scoring. 
8.	The engine identifies 45 exact or high-confidence duplicates (≥ 90% match score) and automatically merges them into unified Golden Profiles. 
9.	The engine identifies 8 ambiguous matches (70% − 89% match score) and routes them to the Analyst Resolution Review Queue. 
10.	The Operator views the import summary modal confirming 9,988 records successfully ingested and indexed, with 12 errors logged. 
•	Alternative Flow (Schema Mismatch): 
o	Step 3a: If the external CSV file lacks a mandatory data column (e.g., missing transaction timestamp strings), the system disables the Execute Batch Import button and displays a schema validation warning: "Mandatory field [timestamp] is unmapped. Please map a valid date column to proceed." 
•	Exceptions: 
o	Database Connection Timeout (Step 5): If the database connection pool drops during batch insertion, the system catches the JDBC exception, executes a full database rollback for the active batch chunk, halts the import job, and alerts the operator: "Fatal database error during import. Batch insertion rolled back. No records were corrupted." 
•	Postconditions: 
1.	9,988 new transaction records are successfully normalized, indexed, and available for global searching and relationship mapping. 
2.	45 duplicate customer profiles are automatically consolidated. 
3.	8 ambiguous identity matches are queued for human analyst triage. 
 
4.	An immutable audit log entry is recorded detailing the ingestion job timestamp, file name, operator ID, and insertion counts. Use Case 2: Investigating a Multi-Hop Smurfing & Layering Ring 
•	Primary Actor: Senior Forensic Investigator (Vikramaditya Deshmukh) 
•	Secondary Actors: AML Compliance Analyst, Compliance Supervisor 
•	Preconditions: 
1.	An AML Analyst previously triaged an automated velocity alert regarding an account owned by "R. K. Verma" and elevated it by opening preliminary Case #CAS-2026-0089. 
2.	The Senior Investigator is logged into the platform and has taken formal ownership of Case #CAS-2026-0089. 
•	Main Flow: 
1.	The Investigator opens Case #CAS-2026-0089 and navigates to the Relationship Mapping Workspace. 
2.	The system renders the primary suspect node ("R. K. Verma") and displays 5 direct Degree-1 connected bank accounts. 
3.	Suspecting a layered structuring scheme, the Investigator right-clicks the primary suspect node and selects Expand 2 Degrees. 
4.	The system queries relational adjacency tables using recursive SQL CTEs and renders 18 connected nodes, revealing that R. K. Verma transferred funds to three regional commercial accounts: "Verma Trading Co.", "Sangli Logistics Pvt Ltd", and "Apex Consultancy". 
5.	The Investigator applies an edge filter: Minimum Value ≥ ₹40,000. The visualizer highlights 12 distinct transactions occurring within a single 48hour period, each valued at exactly ₹49,500 (just below the ₹50,000 mandatory cash reporting limit). 
6.	The Investigator clicks the Expand Connections option on "Apex Consultancy" (Degree 2 node). The graph expands to Degree 3, revealing that all three commercial accounts wired their exact accumulated balances into a single external corporate account: "Global Holdings LLC" located in an offshore jurisdiction. 
7.	The Investigator switches to the Chronological Timeline Module. The timeline clearly visualizes the structuring sequence: 12 cash deposits of 
₹49,500 entering Verma's personal account on Tuesday morning, 
immediately followed by three outgoing transfers to the regional shell companies on Tuesday evening, and a consolidated wire transfer to Global Holdings LLC on Wednesday afternoon. 
8.	The Investigator returns to the graph workspace, clicks Save Snapshot to Case, and names the image "Evidence Graph: 3-Hop Layering Network to Global Holdings." 
9.	The Investigator selects the 12 structured transaction rows in the database data table and clicks Tag to Case Evidence. 
10.	The Investigator opens the case narrative tab and types a detailed forensic summary explaining the structuring, layering, and ultimate beneficial ownership connection. 
11.	The Investigator clicks Submit for Supervisory Review. The system validates that all evidence criteria are met, transitions the case status to Pending Supervisor Review, and locks the case dossier from further editing. 
•	Alternative Flow (False Positive Identification): 
o	Step 6a: If expanding to Degree 3 reveals that "Apex Consultancy" is actually a verified municipal tax collection account and the outgoing payments represent standard corporate tax disbursements rather than offshore layering, the Investigator logs a case note explaining the legitimate business purpose, changes the case status to Closed - False Positive, and archives the folder. 
•	Exceptions: 
o	Cycle Detection Triggered (Step 4): If the suspect set up a circular transfer loop (e.g., Verma → Account B → Account C → Verma), the backend traversal engine detects the repeating primary key during recursive querying, terminates the loop, and renders a specialized circular arrow edge labeled "Circular Loop Detected" on the graph visualizer without crashing the UI. 
•	Postconditions: 
1.	Case #CAS-2026-0089 is populated with verified transaction evidence, visual network snapshots, and a comprehensive forensic narrative. 
2.	Case status is formally transitioned to Pending Supervisor Review. 
3.	An automated notification is dispatched to the Compliance Supervisor alerting them that a high-risk layering case is ready for sign-off. 
4.	An audit log timestamp records the submission of the investigation dossier. 
Use Case 3: Generating, Approving, and Exporting a Regulatory SAR 
•	Primary Actor: Compliance Supervisor (Rajeshwari Patil) 
•	Secondary Actors: Senior Forensic Investigator, External Regulatory Auditor 
•	Preconditions: 
1.	Case #CAS-2026-0089 is in the Pending Supervisor Review state. 
2.	The Compliance Supervisor is logged in with supervisory administrative access. 
•	Main Flow: 
1.	The Supervisor accesses the Supervisory Dashboard and clicks on Case #CAS-2026-0089 within the Pending Review Queue. 
2.	The Supervisor reviews the case overview, reads the investigator's forensic narrative, and inspects the attached "Evidence Graph: 3-Hop Layering Network" snapshot. 
3.	The Supervisor verifies the tagged transaction schedule, confirming that 12 structured deposits totaling ₹594,000 were illicitly layered out of the jurisdiction. 
4.	Satisfied with the evidentiary rigor, the Supervisor clicks the Approve Case for SAR Filing action button. 
5.	The system prompts the Supervisor to re-enter their secure login password to apply a binding digital signature. 
6.	Upon password verification, the system updates the case status to Approved / Closed, permanently freezing all internal case data and evidentiary attachments against modification or deletion. 
7.	The Supervisor clicks Generate & Export SAR Document. 
8.	The system compiles the golden entity demographics, transaction tables, narrative text, and visual graph snapshot into a standardized, government-compliant Suspicious Activity Report PDF template. 
9.	The system embeds a cryptographic SHA-256 verification hash into the footer of the generated PDF document and sets read-only file permissions. 
10.	The PDF automatically downloads to the Supervisor's local workstation for secure electronic transmission to the federal Financial Intelligence Unit (FIU). 
•	Alternative Flow (Rejection for Insufficient Evidence): 
o	Step 4a: If the Supervisor discovers that the investigator forgot to attach the official bank account opening documents for "Global Holdings LLC," the Supervisor clicks Reject Case Submission. 
o	Step 4b: The system prompts for a mandatory rejection rationale text text box. The Supervisor enters: "Please attach original KYC documents for Global Holdings LLC before re-submitting." o 	Step 4c: The system updates the case status back to Under Investigation, unlocks the dossier for editing, and sends an alert notification back to Investigator Vikramaditya Deshmukh. 
•	Exceptions: 
o 	PDF Generation Failure (Step 8): If the PDF rendering engine (e.g., Apache PDFBox or JasperReports) encounters an out-of-memory exception while embedding a high-resolution graph snapshot image, the system catches the exception, logs the rendering failure, aborts the file download, and displays an error toast: "Error rendering PDF export: Attached image exceeds memory limits. Please re-save graph snapshot at standard resolution and retry." 
•	Postconditions: 
1.	Case #CAS-2026-0089 is permanently locked in the Approved / Closed state. 
2.	A legally defensible, cryptographically signed Suspicious Activity Report (SAR) PDF is generated and exported for regulatory filing. 
3.	An immutable audit log entry is written recording the exact timestamp, supervisory user ID, digital signature verification, and SHA-256 document hash of the exported regulatory filing. 
Step 13 — Product Constraints Technical Constraints 
•	Technology Stack Architecture: The backend application must be developed strictly utilizing Java 17+ and the Spring Boot 3.x ecosystem (Spring MVC, Spring Data JPA, Spring Security). No alternate backend languages (such as Python, Node.js, or Go) or incompatible enterprise frameworks (such as .NET or Django) may be utilized for core application logic. 
•	Relational Database Engine: All structured data storage, entity profiles, relationship mappings, and audit logs must persist within a standard MySQL 8.0+ relational database. The project must not rely on specialized native graph databases (such as Neo4j or Amazon Neptune) or NoSQL document stores (such as MongoDB) for Version 1 delivery. All network graph traversals must be engineered using relational SQL JOINs, recursive Common Table Expressions (CTEs), or iterative JPA programmatic queries. 
•	Frontend Presentation Architecture: To maintain compatibility with the BCA course curriculum (which emphasizes traditional full-stack web architecture over decoupled SPA frameworks), the user interface must be constructed using JavaServer Pages (JSP) or Thymeleaf templating, HTML5, CSS3, Bootstrap 5, and standard client-side JavaScript (ES6+). Interactive graphical components must utilize lightweight, open-source JavaScript libraries (such as Vis.js, Cytoscape.js, or Chart.js) embedded directly into standard web views without requiring external Node.js/Webpack build compilation pipelines. Academic Constraints 
•	Solo Developer Execution: The entire platform—encompassing backend system architecture, algorithmic entity resolution logic, frontend UI implementation, database design, and testing—must be engineered, coded, and documented by a single undergraduate student (Pranav) without assistance from external development teams or commercial software contractors. 
•	Academic Timeline & Submission Deadlines: The complete Version 1 (MVP) platform must be designed, implemented, tested, and ready for live academic demonstration within the duration of the B.C.A. Sixth Semester (approximately 16 to 20 weeks), culminating in a formal university project evaluation and viva voce defense. 
Resource & Hardware Constraints 
•	Development & Hosting Environment: The software must be designed to compile, execute, and perform smoothly on a standard consumer-grade developer laptop (minimum specifications: Intel Core i5 / AMD Ryzen 5 processor, 16 GB RAM, 512 GB SSD storage). 
•	Zero Budget / Open-Source Tooling: The project budget is strictly ₹0.00. The platform must not utilize any commercial software licenses, paid cloud hosting APIs, proprietary icon suites, or fee-based third-party intelligence data feeds. All development tools (Eclipse / IntelliJ IDEA Community, MySQL Workbench, Git, Maven) and integrated software libraries must operate under open-source licenses (MIT, Apache 2.0, or GNU GPL). Legal & Ethical Considerations 
•	Synthetic Data Exclusivity (Zero PII): To strictly adhere to data privacy laws (such as the Indian Digital Personal Data Protection Act, 2023, and global GDPR principles) and avoid potential violations of banking confidentiality agreements, the platform must never ingest, process, or store real-world customer financial ledgers or genuine Personally Identifiable Information (PII). All datasets utilized for system development, algorithmic testing, and final academic demonstrations must be 100% synthetically generated using automated mock data scripts (e.g., Faker registries or Python data simulation scripts generating fictitious names, mock Sangli/Kolhapur addresses, and randomized transaction values). 
•	Algorithmic Transparency & Bias Mitigation: The algorithmic entity resolution engine must operate with complete transparency. Probabilistic matching formulas and attribute weights must be explicitly documented and inspectable within system settings. The matching rules must strictly evaluate objective demographic strings (Names, Addresses, Contact Numbers) and financial metadata; the algorithms must never incorporate protected demographic classifications (such as religion, caste, gender, or ethnic origin) into identity consolidation or risk-scoring formulas. 
•	Defensive Engineering & Legitimate Use: FinTrace is engineered strictly as an analytical defense and investigation tool designed to assist compliance authorities in identifying illegal financial activity. The application architecture must not contain features, automated scripts, or reverse-engineering capabilities that could be repurposed by malicious actors to design structuring schemes, test money laundering topologies against banking detection algorithms, or evade statutory financial reporting systems. 
Step 14 — Assumptions Project & Scope Assumptions 
1.	Single Undergraduate Project Scope: It is assumed that the platform will be developed, tested, and evaluated solely as an academic final-year major project for Shivaji University's B.C.A. curriculum. While architected to industry standards, it is not expected to be deployed directly into a live, production core banking datacenter without subsequent enterprise security hardening and professional QA regression testing. 
2.	Course Syllabus Adherence: It is assumed that the technologies listed in the Compcare IT Solutions Java Full Stack syllabus (Core Java, JDBC, Servlets, JSP, Hibernate JPA, Spring Boot, MySQL, Bootstrap, JavaScript) represent the primary toolset for project execution. Advanced infrastructural tools not explicitly covered in the course (e.g., Docker containerization, Kubernetes orchestration, Apache Kafka streaming brokers) are assumed to be excluded from the Semester VI development scope. 
Technical & System Assumptions 
3.	Relational Graph Feasibility: It is assumed that modeling relationship networks up to 3 degrees of separation across a localized dataset of 50,000 to 100,000 records is computationally feasible within a standard relational MySQL database engine using optimized relational indexing and recursive SQL queries, without requiring an immediate migration to a dedicated NoSQL graph database. 
4.	Local Single-Node Deployment: It is assumed that for Version 1 development and academic presentation, the Spring Boot application server, MySQL database instance, and frontend presentation layer will run concurrently on a single local development machine or a single localized intranet test server, eliminating the immediate need for distributed cloud load balancing or multi-region database clustering. 
5.	Browser Modernity: It is assumed that all end-users (analysts, investigators, supervisors, and academic evaluators) will access the platform utilizing modern, HTML5-compliant web browsers equipped with V8 or equivalent JavaScript engines (e.g., Google Chrome 115+, Mozilla Firefox 115+, Microsoft Edge 115+) running on desktop or laptop screen resolutions of 1366x768 or higher. Data & Operational Assumptions 
6.	Structured File Format Consistency: It is assumed that external data uploaded by Data Operators during batch ingestion will arrive in well-structured, UTF-8 encoded CSV or JSON file formats with consistent header delimiters, and will represent financial ledgers originating from standardized banking environments (e.g., containing discrete timestamp strings, account identifiers, transaction monetary values, and routing numbers). 
7.	Synthetic Data Realism: It is assumed that synthetically generated test datasets will be designed with intentional, realistic typographical anomalies (such as swapped initials, missing middle names, and transposed phone digits) and structured financial transaction clusters to adequately simulate real-world structuring and identity masking scenarios for algorithm verification. 
8.	English Language Workspace: It is assumed that all user interface elements, system notifications, error logging, and exported regulatory Suspicious Activity Reports (SARs) will be presented exclusively in the English language for Version 1 delivery. Localized multi-language support (e.g., Marathi or Hindi user interfaces) is assumed to be out of scope for the initial academic release. 
Step 15 — Risk Register 
Ri sk ID 	Risk Description 	Proba
bility 	Imp
act 	Prio
rity 	Mitigation Strategy 
RS
K01 	Recursive SQL 
Graph Traversal Performance Bottleneck: Executing multihop relationship queries (Degree 2 and 3 N-hop traversals) using recursive Common Table 
Expressions (CTEs) or selfjoins in MySQL may result in exponential query execution times, database locking, or UI browser freezing when analyzing highly connected entity nodes. 	High 	Hig
h 	Criti cal 	1.	Implement strict database indexing on all foreign keys (source_entity_id, target_entity_id) and timestamp columns. 
 
 
2.	Enforce a hard architectural query limit in the Spring Boot service layer restricting N-hop traversals to a maximum of 3 degrees of separation and capping visual return result sets at 150 connected nodes. 
 
 
3.	Implement simple in-memory caching (@Cacheable) for frequently queried static relationship graphs. 
 

RS
K02 	Algorithmic 
False-Positive 
Flooding in Entity Resolution: If the fuzzy matching percentage threshold is set too low (e.g., <65%), the algorithmic resolution engine may generate thousands of false-positive identity match suggestions (e.g., flagging distinct individuals named "Rahul Sharma" and "Rohit Sharma" as duplicates), 
overwhelming Analyst triage queues and rendering the auto-merge feature hazardous. 	High 	Hig
h 	Criti cal 	1.	Establish conservative default threshold weights: 
require an algorithmic similarity score ≥ 90% for automated merges, and restrict the manual review queue to scores between 70% and 89%. 
  
2.	Implement composite matching rules: require that string similarity on names must be accompanied by an exact match on at least one secondary attribute (e.g., shared Phone Number or shared Physical Address string) before triggering an automerge. 
 
 
3.	Provide an intuitive administrative UI (US-
14) allowing supervisors to dynamically tune 

 	
Mitigation Strategy 
matching weights if false-positive rates spike during testing. 

RS
K03 	Scope Creep 
Threatening 
Academic 
Semester Deadline: The ambition to build an enterprisegrade intelligence platform inspired by Palantir could lead to continuous feature expansion (e.g., attempting to build custom graph rendering engines, integrating machine learning Python models, or adding live API streaming), 
resulting in an incomplete, uncompilable project by the university submission deadline. 	High 	Hig
h 	Criti cal 	1.	Strictly enforce the 
MoSCoW MVP 
prioritization matrix defined in Step 9. 
  
2.	Utilize proven, offthe-shelf open-source frontend libraries (Vis.js / Cytoscape.js for graphs, Bootstrap 5 for UI layouts, Chart.js for dashboards) rather than attempting to write custom visualization canvases from scratch. 
 
 
3.	Establish a strict code-freeze milestone 3 weeks prior to the final academic viva examination, dedicating the final phase exclusively to bug fixing, synthetic data seeding, and documentation. 

RS
K04 	Large CSV Batch 
Ingestion 
Memory 
Exhaustion: Attempting to parse and load large transaction ledger CSV files (e.g., 50MB+ files containing 100,000+ rows) 
entirely into server RAM using standard Java string reading techniques could trigger 
java.lang.OutOfM emoryError (OOM) exceptions, crashing the local Spring Boot application server. 	Med 	Hig
h 	High 	1.	Implement chunked, stream-based file processing using java.io.BufferedReader or Spring Batch concepts to read and insert CSV rows in manageable batches of 
1,000 records at a time. 
  
2.	Utilize JDBC batch processing 
(PreparedStatement.ex ecuteBatch()) and disable Hibernate auto-flushing during ingestion loops to optimize database memory usage and transaction commit speeds. 
 
 
3.	Enforce a strict file upload size limit of 
50MB per submission in the web controller layer. 
RS
K05 	Frontend Graph 
Library DOM 
Performance 	Med 	Med 	Med 	1. Configure the frontend graph visualization library 
 

 	
Degradation: 
When rendering large relationship graphs, lightweight frontend JavaScript libraries may suffer from severe DOM layout calculation lag, frame-rate dropping, or browser tab crashes on computers with limited system RAM or integrated graphics processors. 
	 	
(e.g., Vis.js) to utilize 
HTML5 Canvas 
rendering rather than 
SVG or standard DOM node rendering, drastically improving visual rendering performance for multinode networks. 
  
2.	Implement physicssimulation stabilization timeouts: configure the network layout algorithm to run physics animations for a maximum of 150 iterations before freezing node coordinates into static positions. 
 
 
3.	Provide UI zoom and pagination controls to limit simultaneous node display. 

RS
K06 	Inconsistent 
Synthetic 
Training & Demo 
Data: If the mock 	Med 	Hig
h 	High 	1. Design and execute a structured Python or Java data-seeding script dedicated to 

 	
financial ledger datasets generated for academic testing are purely random and lack logical financial structures, the platform's relationship graphs, structuring alerts, and timeline visualizations will appear chaotic, meaningless, and un-impressive to university evaluators and recruiters. 
	 	
generating intentional, highly correlated financial crime 
"storylines" within the mock dataset. 
 
 
2.	Programmatically embed specific, repeatable test topologies: e.g., a 3hop layering ring 
involving 5 specific shell company names, and a structuring pattern involving 12 deposits of exactly ₹49,500 occurring over a 48-hour timeline. 
 
 
3.	Pre-load these validated storylines into the default system demo database prior to any live presentation. 

RS
K07 	Browser Cross-
Site Scripting (XSS) via Case Notes: 
Investigators pasting rich text or 	Low 	Hig
h 	Med 	1. Rigorously sanitize all user-submitted text inputs on the backend Spring Boot controller layer using HTML sanitization libraries 
 	
formatted content from external documents into collaborative case narrative text boxes could accidentally or maliciously inject executable 
JavaScript scripts, creating XSS vulnerabilities within the presentation layer. 
	 	
(such as OWASP Java HTML Sanitizer) before committing strings to the MySQL database. 
  
2. Enforce proper output encoding and contextual escaping within all JSP / 
Thymeleaf 
presentation templates when rendering dynamic user case notes or entity demographic strings onto the browser page. 

Step 16 — Success Metrics 
To objectively verify that FinTrace meets enterprise engineering standards and fulfills its academic project objectives, system performance and functional completion will be evaluated against six measurable Key Performance Indicators (KPIs). 
Metric 
Category 	Target KPI 	Measurement Methodology 	Success Threshold 
1. 
Algorithmic 
Matching 
Accuracy 	Entity 
Resolution 
Precision & 
Recall 	Execute the automated entity resolution engine against a standardized synthetic benchmark dataset of 10,000 customer records containing 500 known, intentional 	≥ 85% True 
Positive 
Identification 
Rate with a False 
Positive Rate <
5% on candidate matches scoring above the 70% 
 
Measurement Methodology 
 	
typographical aliases and identity duplicates. Measure the percentage of true duplicate pairs correctly identified (Recall) and the percentage of merged pairs that represent genuine matches (Precision). 
	
confidence review threshold. 

2. Query & Traversal 
Latency 	Multi-Hop 
Graph 
Rendering 
Speed 	Measure the total elapsed time from the instant an investigator clicks "Expand 2 Degrees" on a central entity node to the exact moment the frontend web browser finishes rendering the updated interactive graph canvas (comprising up to 50 nodes and 100 edges). 	≤ 2,500 milliseconds (2.5 seconds) average response time across 20 test executions on standard consumer laptop hardware. 
3. HighVolume 
Processing 
Speed 	Batch Ledger 
Ingestion 
Throughput 	Upload a structured 15MB CSV transaction ledger file containing exactly 10,000 multicolumn banking records via the Data Operator interface. Measure total processing duration from initial file upload 	≤ 60 seconds 
total processing time for 10,000 records without throwing out-ofmemory server exceptions or dropping valid data rows. 

 	
Measurement Methodology 
to final database staging, validation, and indexing commit. 
	 
4. Analytical Triage 
Efficiency 	Time-to-SAR 
Generation 
Compression 	Conduct a user workflow simulation comparing the time required to compile evidence, plot timelines, construct a relationship network, and draft a formal Suspicious Activity Report (SAR) using manual spreadsheets 
vs. utilizing the 
integrated FinTrace Case Management workspace. 	≥ 50% reduction in average case compilation time (compressing a simulated 4-hour manual collation workflow into under 20 minutes 
within the platform). 
5. System 
Operational 
Stability 	Application 
Uptime & 
Crash 
Resistance 	Execute continuous automated integration testing and simulated concurrent multi-user querying (utilizing 15 simulated active browser sessions) over a continuous 48-hour testing window prior to project submission. 	99.5% application stability with zero fatal server crashes, unhandled exceptions, or database deadlocks during active testing windows. 
6. Academic 
& Portfolio 
Impact 	Curriculum 
Feature 
Utilization 
Rate 	Conduct an architectural audit mapping implemented platform features 	≥ 85% active syllabus module utilization, ensuring the 
Measurement 
Methodology 
 	
directly against the 22 modules of the 
Compcare IT Solutions 
Java Full Stack syllabus 
(Core Java OOP, 
Concurrency, JDBC, 
Servlets/JSP, Hibernate 
JPA, Spring Boot REST, MySQL Normalization, Bootstrap UI). 
	
platform makes meaningful, demonstrable engineering use of at least 19 out of the 22 taught course modules. 

Step 17 — Future Roadmap 
To ensure successful delivery within the B.C.A. Semester VI academic timeline while preserving the long-term architectural vision, the product evolution of FinTrace is structured into four distinct development phases. 
Version 1: The Semester VI MVP (Immediate Academic Scope) 
•	Target Timeline: Weeks 1 to 16 of B.C.A. Final Semester. 
•	Core Focus: Foundational enterprise architecture, algorithmic data processing, and visual link analysis. 
•	Key Deliverables: 
o	Spring Boot 3.x RESTful backend with MySQL 8.0 relational database schema. 
o	Spring Security Role-Based Access Control (RBAC) supporting 6 distinct operational roles. o 	Batch CSV/JSON file ingestion pipeline with interactive schema column mapping and error logging. o 	Algorithmic Entity Resolution Engine utilizing Levenshtein distance matching with human-in-the-loop review queues. o 	Interactive 2D network relationship graph visualizer (Vis.js) supporting up to 2-degree N-hop expansions. o 	Interactive chronological transaction timeline visualizer with automated structuring/smurfing alert badges. 
 
o	Linear Case Management workflow state machine with collaborative timestamped investigator note-taking. o 	Automated generation and encrypted PDF export of standardized Suspicious Activity Reports (SARs). 
o	Immutable, timestamped system audit log with read-only inspection views for external regulatory auditors. 
•	Why It Belongs Here: This phase encompasses the exact functional requirements necessary to prove mastery of full-stack Java software engineering. It delivers a complete, end-to-end working platform that solves the core domain problem without over-complicating the infrastructure, guaranteeing a highly impressive, on-time submission for university evaluations. 
Version 2: Post-Graduation Portfolio Expansion (Enterprise Polish) 
•	Target Timeline: 3 to 6 months post-graduation / entry-level job portfolio refinement. 
•	Core Focus: Advanced data visualization, geo-spatial intelligence, and system usability hardening. 
•	Key Deliverables: 
o	Geospatial Intelligence Mapping: Integration of open-source mapping libraries (Leaflet.js / OpenLayers) with MySQL spatial coordinate data to plot branch transaction locations and visualize regional financial crime hotspots on an interactive map. 
o	Advanced Export Capabilities: Enabling investigators to export interactive network relationship graphs into standardized graph data formats (.GraphML, .GEXF) for cross-platform analysis in tools like Gephi or visual presentation software. 
o	Inter-Case Cross-Referencing Engine: Automated background scanning that instantly alerts investigators if an entity or bank account tagged in their active case is simultaneously under investigation in a separate, independent case folder managed by another analyst. 
o	UI Dark Mode & Accessibility Theming: Implementation of a highcontrast dark mode display theme optimized for investigators conducting long, low-light surveillance sessions, complete with WCAG 2.1 AAA accessibility compliance. 
•	Why It Belongs Here: These features add immense visual and domain polish to the platform, transforming it from an impressive academic project into a commercial-grade software portfolio piece that can be showcased during technical interviews for senior software engineering and product architecture roles. 
Version 3: High-Scale Distributed Engineering (Advanced Tech Stack) 
•	Target Timeline: 6 to 12 months post-graduation / advanced independent research project. 
•	Core Focus: Big data infrastructure, real-time event streaming, and native graph database migration. 
•	Key Deliverables: 
o	Real-Time Event Streaming Pipeline: Replacing batch CSV file ingestion with live, real-time transaction event ingestion utilizing Apache Kafka or RabbitMQ message brokers, enabling sub-second fraud alerting the moment a transaction occurs at a payment gateway. 
o	Native Graph Database Migration: Decoupling the relationship querying engine from MySQL relational joins and migrating network topologies to a dedicated, enterprise graph database engine (Neo4j or Amazon Neptune) utilizing the Cypher query language, enabling sub-second Nhop traversals across millions of nodes. 
o	Containerized Microservices Architecture: Deconstruct the monolithic 
Spring Boot application into independent, containerized microservices 
(Ingestion Service, Resolution Service, Case API Service, Reporting Service) orchestrated via Docker and Kubernetes with Spring Cloud API routing. 
o	Enterprise Identity Provider (IdP) Integration: Replacing local database authentication with industry-standard OAuth2 / OpenID Connect (OIDC) SSO integration, allowing seamless authentication against corporate Active Directory, LDAP, or Okta identity registries. 
•	Why It Belongs Here: Attempting these distributed systems architectures during a single undergraduate semester would guarantee project failure due to infrastructural complexity and time constraints. However, implementing them as a post-graduate expansion demonstrates elite systems design capabilities and mastery of modern cloud-native enterprise engineering. 
Long-Term Vision: Artificial Intelligence & Autonomous Intelligence (Years 2+) 
•	Target Timeline: Long-term product evolution / commercial startup spinoff potential. 
•	Core Focus: Autonomous machine learning, predictive crime modeling, and regulatory API interoperability. 
•	Key Deliverables: 
o	Graph Neural Network (GNN) Risk Scoring: Developing Python-based machine learning microservices utilizing Graph Neural Networks to automatically analyze relationship topologies and predict hidden money laundering rings based on structural network embeddings. 
o	Natural Language Processing (NLP) Unstructured Ingestion: Integrating LLM and NLP pipelines to ingest unstructured data—such as subpoenaed emails, wire transfer memo fields, and PDF incorporation documents— automatically extracting entity names and relationship edges into the structured graph database. 
o	Predictive Crime Trajectory Modeling: Utilizing historical time-series forecasting models to predict which high-risk accounts are statistically most likely to engage in layering or structuring activities during upcoming high-volume financial periods. 
o	Automated Regulatory API Interoperability: Building direct, secure XML/JSON API connectors to government financial intelligence unit (FIU) reporting gateways (such as FINCEN or RBI portals), enabling automated, zero-click electronic submission of approved SAR filings. 
•	Why It Belongs Here: This phase represents the cutting-edge frontier of defense and financial intelligence technology—mirroring the most advanced analytical capabilities of commercial platforms like Palantir Foundry and Gotham. It establishes a long-term roadmap for evolving FinTrace into a viable commercial enterprise product. 
Step 18 — Project Feasibility Assessment 
To ensure that FinTrace represents a realistic and achievable undertaking for a single B.C.A. final-year student during Semester VI, the project is evaluated across five critical feasibility dimensions, scored on a scale from 1 to 10. 

Feasibility Dimension 
Technical Feasibility 
	
Score (1–10) 
8.5 / 
10 
	
Detailed Justification & Evaluation 
Highly Feasible. The core engineering requirements—relational database schema design, MVC web architecture, authentication, and CRUD 

 
Detailed Justification & Evaluation 
 	
operations—align perfectly with the Compcare IT Solutions Java Full Stack syllabus (Modules 1–18 and 
22). The primary technical challenge lies in implementing the fuzzy string matching algorithm (Levenshtein distance) and the graph visualizer. However, standard Java math libraries can handle string algorithms efficiently, and robust open-source JavaScript libraries (Vis.js / Cytoscape.js) eliminate the need to write complex canvas rendering graphics from scratch. By leveraging these existing libraries within a structured Spring Boot architecture, technical execution is entirely within reach. 

Operational Feasibility 	9.0 / 
10 	Highly Feasible. The platform is designed specifically to solve an established, well-documented operational pain point in the banking sector: manual identity cross-referencing and tabular data overload. By structuring the software around intuitive visual workflows (side-by-side match reviews, drag-anddrop network graphs, and automated SAR prepopulation), the application directly mirrors the daily operational workflows of real-world compliance analysts. The UI layout is intuitive, requiring minimal onboarding effort for end-users. 
Economic 
Feasibility 	10.0 / 
10 	Exceptionally Feasible (Zero Financial Cost). The complete software stack required to build, test, and deploy FinTrace relies 100% on free, open-source enterprise tooling. Development will be executed using community editions of integrated development environments (Eclipse / IntelliJ IDEA), open-source database engines (MySQL Community Server), and open-source frameworks (Java, Spring Boot, 
Hibernate, Bootstrap, Chart.js, Vis.js). There are zero software licensing fees, zero cloud hosting costs 

 	
Detailed Justification & Evaluation 
required for local academic demonstration, and zero proprietary data purchase requirements. 

Academic 
Feasibility 	9.5 / 
10 	Exceptionally Feasible. University evaluators and interview boards consistently seek major projects that demonstrate practical industry relevance, technical depth, and architectural maturity beyond basic inventory or student management CRUD forms. 
FinTrace directly satisfies every requirement of Shivaji University's B.C.A. Semester VI curriculum while providing an extraordinary portfolio centerpiece. Furthermore, developing the project while actively completing the mandatory Semester V/VI Java Full Stack internship at Compcare IT Solutions creates an ideal synergy, allowing professional mentorship to guide architectural quality. 
Schedule Feasibility 	8.0 / 
10 	Feasible with Strict Scope Discipline. Designing and coding a multi-module enterprise platform alone within a single 16-to-20-week academic semester requires disciplined time management and strict adherence to project boundaries. Attempting to build custom visualization engines, real-time message brokers, or machine learning models would cause schedule failure. However, by strictly adhering to the MoSCoW MVP prioritization framework (Step 9)— focusing exclusively on core Spring Boot services, relational MySQL queries, Levenshtein matching, and Vis.js frontend integration—the Version 1 project can be comfortably coded, tested, and polished within a structured 14-week development schedule, leaving 2 full weeks for buffer and viva defense preparation. 
OVERALL 
FEASIBILITY 	9.0 / 
10 	RECOMMENDED FOR IMMEDIATE ENGINEERING 
EXECUTION. The project represents an outstanding 
Detailed Justification & Evaluation 
 	
balance of high technical ambition, exceptional career placement value, and absolute practical completion capability for a dedicated Java Full Stack student. 

Step 19 — Final PRD Review 
A rigorous, critical evaluation of this Product Requirements Document reveals a highly comprehensive, industry-aligned product specification. However, to ensure seamless execution before engineering design and coding begin, four potential architectural challenges and scope vulnerabilities must be addressed: 
1.	Missing Requirements & Edge-Case Identification 
•	Historical Data Purging & Retention Policies: While the PRD thoroughly defines data ingestion (ING-01 to ING-03) and immutable audit logging (AUD-01), it currently lacks explicit functional requirements governing automated data retention and record purging. In real-world financial compliance, banking records cannot be stored indefinitely due to statutory storage limits and privacy laws. 
o	Pre-Development Improvement: Add a functional requirement (ADM-03: Data Retention Management) allowing system administrators to configure automated archiving or purging rules for closed investigation cases and raw staging ledgers that exceed a statutory threshold (e.g., automatically archiving records older than 7 years). 
•	Concurrency Handling in Case State Transitions: The PRD specifies supervisory approval workflows (CAS-04, CAS-05) but does not explicitly detail concurrency locking mechanisms if two supervisors attempt to review, edit, or approve the exact same investigation case simultaneously. 
o	Pre-Development Improvement: Ensure the engineering design incorporates Optimistic Locking (utilizing a @Version timestamp attribute within the Hibernate JPA Case entity) to prevent lost updates or simultaneous state overrides during collaborative case reviews. 
2.	Potential Weaknesses & Technical Vulnerabilities 
• 	Threshold Sensitivity in Algorithmic Deduplication: Relying strictly on static Levenshtein distance percentage thresholds (RES-02, RES-04) creates a 
 
vulnerability to common cultural naming conventions. In Indian banking datasets, common surnames (e.g., "Patel", "Sharma", "Singh", "Kulkarni") shared across individuals residing in the same municipal zip code could generate falsepositive match scores exceeding 70%, cluttering the Analyst Review Queue. 
o 	Pre-Development Improvement: Refine the algorithmic matching rules in the technical specification to implement Weighted Multi-Attribute Logic. Ensure the algorithm requires a high similarity score on the Full Name string AND an exact or high-similarity match on at least one unique secondary identifier (such as Phone Number, Email Address, or Date of Birth) before calculating a candidate confidence score above 70%. 
3.	Feature Creep & Complexity Concerns 
• 	Graph Traversal Computational Overhead: The desire to allow investigators to dynamically expand relationship networks up to 3 degrees of separation (MAP02) within a relational MySQL database represents the single highest technical risk (RSK-01) for a solo undergraduate developer. Without careful database query design, recursive self-joins across 50,000 transaction rows could degrade system latency beyond the 2.5-second non-functional requirement. 
o 	Pre-Development Improvement: During the initial Sprint 1 database schema design, prioritize building and testing an optimized Adjacency List table structure or testing MySQL 8.0 Recursive Common Table Expressions (CTEs) with strict LIMIT clauses. Explicitly cap the graph visualizer return payload at a maximum of 150 connected nodes and 300 edges. If a query exceeds this limit, the backend must gracefully terminate the traversal and prompt the user to apply tighter date or monetary filter bounds. 
4.	Actionable Next Steps for Engineering Design 
This Product Requirements Document is formally approved as complete, mathematically sound, and functionally exhaustive. It provides clear, unambiguous boundaries that eliminate guesswork for software development. 
With product planning concluded, the project is ready to transition into the System Architecture & Technical Design Phase. The immediate next steps for engineering execution are: 
1.	Database Design: Constructing the normalized 3NF MySQL relational database schema, Entity-Relationship Diagrams (ERDs), and composite indexing strategies. 
2.	API Specification: Designing the RESTful Spring Boot controller endpoints, JSON request/response data transfer objects (DTOs), and Spring Security OAuth2/JWT authentication filters. 
3.	UI/UX Wireframing: Drafting visual mockups and Bootstrap 5 layout structures for the three core investigative workspaces: The Alert Triage Queue, The Relationship Graph Visualizer, and the Case Management Dossier. 
 
