# Phase 5: Algorithms & Core Business Logic Audit 

This document details the exact reverse-engineered mechanics of Tessera's intelligence and data-processing algorithms, identifying how features actually calculate results and exposing any technical gaps. 

# ## 1. ENTITY RESOLUTION 

**Location:** `ResolutionService.java` / `LevenshteinDistanceUtil.java` 

- **Normalization:** Inputs (names, addresses) are converted to lowercase. 

*   **Candidate Generation:** A cron job (`@Scheduled(fixedDelay = 60000)`) fetches all profiles where `is_golden_record = true`. It executes a Cartesian product (`for i=0... for j=i+1...`) comparing every golden record against every other golden record. 

*   **Math / String Comparison:** Implements a strict Dynamic Programming 2D-matrix Levenshtein algorithm. The similarity percentage formula is: 

`((maxLength - distance) / maxLength) * 100` 

- **Scoring (Attribute Weights):** 

- Full Name: 50% weight 

- Phone Number: 30% weight 

- Address: 20% weight 

- **Thresholds & Handling:** 

*   **Score >= 90% (Auto-Merge):** The target profile's `isGoldenRecord` is flipped to `false`. Target's properties are logged into `EntityAlias`. Bank accounts are reparented to the Source profile via `bankAccountRepository.reassignCustomer()`. 

*   **Score 70% - 89% (Review Queue):** Creates an `EntityMatchCandidate` row with `status='PENDING'`. 

*Example:* "Pranav Chikanis" (Source) vs "Pranv Chikanis" (Target). Levenshtein distance is 1. Max length 15. Score = 93%. Auto-merges Target into Source. 

--- 

# ## 2. GRAPH TRAVERSAL 

**Location:** `GraphTraversalService.java` 

- **Model & Traversal:** Relies entirely on MySQL 8.0 `WITH RECURSIVE` Common Table Expressions. It avoids loading thousands of Java objects. 

- **N-Hop Limits:** Hard-capped circuit breaker at `maxDepth = 3`. 

- **Node/Edge Limits:** Global limit `LIMIT 150` rows. 

- **Cycle Handling:** Uses `NOT FIND_IN_SET(CONCAT(t.sender, '-', t.receiver), p.path)`. This explicitly prevents the recursion engine from entering infinite loops if funds bounce back and forth between two accounts. 

- **Visual Logic:** Any transaction `amount >= 50000` is colored crimson 

- (`#F43F5E`) on the graph. The rest are grey. Accounts are `box` shapes, People are 

- `ellipse` shapes. 

--- 

# ## 3. TIMELINE / STRUCTURING DETECTION 

**Location:** `TimelineService.java` 

- **Ordering:** `ORDER BY t.tx_timestamp ASC LIMIT 500`. 

- **Velocity Logic:** Evaluates transactions chronologically. 

- **Structuring Rule:** Looks for **>= 3 transactions** that collectively sum to 

- **between ₹45,000 and ₹50,000** within a **48-hour window**. 

- **Alert Generation:** Upon triggering, it injects an artificial `TimelineEventDTO` into the return payload with a crimson `Structuring Alert!` badge. 

*   *Implementation Note (Flaw):* The sliding window resets its start time completely when an alert is fired or a 48-hour gap occurs. This is a "jumping window", not a true "sliding window", meaning overlapping structuring events (e.g., tx at hr 1, hr 47, hr 49) might be missed as false negatives. 

--- 

# ## 4. CASE STATE MACHINE 

**Location:** `CaseManagementService.java` 

The platform enforces strict state transitions and role validations: 

| Current State | Action | Next State | Actor | Validation | 

|---|---|---|---|---| 

| ANY | Create | `NEW` | Any | None | 

| ANY (not CLOSED)| Update | `UNDER_INVESTIGATION`| Analyst | Must not be `CLOSED` | 

| ANY (not CLOSED)| Update | `PENDING_REVIEW` | Analyst | Must not be `CLOSED` | 

| ANY (not CLOSED)| Update | `CLOSED` | Admin/Supervisor| Validates 

`ROLE_ADMIN`. Records `sarApprovedAt` timestamp. | 

| `CLOSED` | Update | *Blocked* | Any | Throws "Cannot modify a closed case" Exception. | 

--- 

# ## 5. HASHING / EVIDENTIARY INTEGRITY 

**Location:** `SarExportService.java` / `CryptoUtil.java` 

- **What is hashed:** The raw byte array of the OpenPDF document generation (`byte[] pdfBytes`). 

- **Algorithm:** `SHA-256` via Java's `MessageDigest`. 

- **When:** Immediately before the PDF is returned to the client controller. 

*   **Status/Storage (Deviation):** The hash is successfully generated, but it is currently only output to standard logging (`log.info("Generated SAR PDF for Case {} with SHA256: {}", caseId, sha256);`). It is **not** persisted to a database table. Thus, long-term cryptographic non-repudiation is theoretically possible via splunk/log-search, but fails immediate DB integrity checks. 

--- 

# ## 6. OTHER SIGNIFICANT ALGORITHMS 

# **1. OWASP HTML Sanitization** 

- **PURPOSE:** Prevent Stored Cross-Site Scripting (XSS) in investigator rich-text notes. 

- **PROCESS:** Runs user input through an `HtmlPolicyBuilder` factory. 

- **LOGIC:** Strips all `<script>`, `<object>`, `<iframe>` tags, leaving only structural markup (`<b>`, `<ul>`, `<a>`). 

# **2. Anomaly Intelligence Seeding** 

- **PURPOSE:** Ensure demos/presentations have immediate visual data. 

*   **PROCESS:** Inside `IngestionService.processBatch()`, the system identifies the highest value transaction in the uploaded CSV, dynamically creates a `HIGH` priority case ("AI Anomaly Detected"), assigns it to the Admin, and pushes two random customers into the Pending Resolution Queue to guarantee the dashboard populates. 

--- 

# ## 7. ALGORITHM QUALITY REVIEW 

**Strengths:** 

- **Graph Defense:** The CTE cycle detection and hard limits (`LIMIT 150`, 

- `maxDepth = 3`) are exceptionally well thought out, preventing database crashes on dense networks. 

- **Ingestion Defense:** `jdbcTemplate.batchUpdate()` chunks avoid `OutOfMemoryError` conditions that usually plague JPA-based file parsers. 

**Weaknesses / Technical Debt:** 

- **Entity Resolution (Performance Risk):** The N^2 algorithmic loop comparing every Golden Record to every Golden Record will experience exponential time degradation. 10,000 records = ~50,000,000 comparisons every 60 seconds. Needs refactoring to compare only "dirty" or "newly inserted" records. 

- **Entity Resolution (False Negatives):** Levenshtein distance does not understand phonetic similarities (e.g., "Geoffrey" vs "Jeffrey"). A Soundex or Metaphone algorithm pass is needed prior to Levenshtein. 

- **Structuring (False Negatives):** The chronological jumping window will miss edgecase overlapping structuring events due to index resetting. 

**Hard-coded Thresholds to externalize later:** 

- Structuring Window: `48 hours` 

- Structuring Target: `₹45,000 - ₹50,000` 

- Graph Limits: `150 nodes / 3 depth` 

- Auto-Merge Logic: `70% review / 90% auto-merge` 

