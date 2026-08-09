# Tessera Platform Usage Flow Document

Welcome to **Tessera**, an enterprise-grade Anti-Money Laundering (AML) and Financial Crime Intelligence platform. This document will guide you step-by-step through the system, demonstrating how Tessera ingests data, automatically detects anomalies, resolves hidden entity networks, and empowers human analysts to investigate and report suspicious financial activity.

---

## 1. Authentication & Access
### Step 1: Login
- **Where to go:** Open your browser and navigate to the Tessera web application URL.
- **What to do:** Enter your credentials (e.g., `admin@tessera.com` and `password`). Click **Sign In**.
- **What happens:** The frontend authenticates with the Spring Boot backend using JWT (JSON Web Tokens). Upon successful authentication, you are securely routed to the Dashboard.

---

## 2. Platform Overview
### Step 2: The Dashboard
- **Where to go:** You are automatically landed here upon login. (Or click **Dashboard** in the left sidebar).
- **What it does:** Provides a high-level operational overview of the entire AML platform.
- **What you see:** 
  - **Metric Cards:** Real-time counts of total processed transactions, pending entity merges, and active investigation cases.
  - **Risk Heatmap:** A visual distribution of system risk levels.
- **Expected Result:** The user understands the current operational volume and workload of the system at a glance.

---

## 3. Data Ingestion & AI Anomaly Detection
### Step 3: Uploading Transaction Data
- **Where to go:** Click **Data Ingestion** on the left sidebar.
- **What to do:** 
  1. Click the file upload box and select `test_transactions.csv`.
  2. Click **Start Ingestion**.
- **What happens:** The file is streamed to the backend. The Ingestion Engine parses the transactions, checks for missing Customer Profiles, and creates them as "Unknown Entities." Simultaneously, the **AI Anomaly Detection Engine** scans the batch for suspicious structuring or high-value anomalies.
- **Expected Result:** A success message appears. Behind the scenes, if an anomaly is detected, the AI engine automatically creates an **Investigation Case Dossier** and tags the suspicious transaction as evidence.

---

## 4. Entity Resolution (Deduplication Queue)
### Step 4: Resolving Hidden Criminal Aliases
- **Where to go:** Click **Deduplication Queue** on the left sidebar.
- **What it does:** Criminals often open multiple accounts using slight name variations (e.g., "Michael Bolton" vs "Mike Bolton") to avoid detection. This queue flags suspected duplicates using Levenshtein distance algorithms.
- **What to do:**
  1. Locate the pending match (e.g., matching "Michael Bolton" and "Mike Bolton").
  2. Review the side-by-side comparison to verify they are the same person.
  3. Type a justification (e.g., "Confirmed alias based on identical phone number").
  4. Click **Approve & Merge**.
- **What happens:** The system instantly merges the duplicate alias into a single **"Golden Record"**. All bank accounts associated with the fake profile are permanently reassigned to the true criminal identity, exposing their hidden financial network.

---

## 5. Visual Intelligence & Forensic Tracing
### Step 5: Tracing the Money Flow (Graph Workspace)
- **Where to go:** Click **Graph Workspace** on the left sidebar.
- **What it does:** Renders an interactive, node-based "spiderweb" to visually trace money flowing through complex account networks.
- **What to do:**
  1. Enter a suspected Account ID (e.g., `800`) into the search bar.
  2. Click **Expand Network** (or Refresh).
- **What happens:** Cytoscape.js dynamically draws the financial network. Because you just merged the entities in Step 4, you will now visually see the single "Golden Record" identity owning multiple connected bank accounts that are secretly wiring money to each other.
- **Next Action:** Click on the arrow (transaction edge) connecting two accounts. A **Transaction Details** panel opens on the right, showing the exact amount (e.g., ₹15,000).

### Step 6: Deep Forensic Timeline Analysis
- **Where to go:** In the Transaction Details panel (from Step 5), click the **View Full Trace** button.
- **What it does:** Automatically routes the analyst to the Timeline Workspace and queries the exact Customer ID to pull deep forensic metadata.
- **What happens:** You are taken to the **Timeline Workspace**. The timeline dynamically populates with chronological events for that customer, including exact timestamps and clearing codes.
- **Expected Result:** The analyst can visually see the chronological sequence of the crime, proving illegal structuring or rapid fund movement.

---

## 7. Case Management & Legal Reporting
### Step 7: Building the SAR Dossier
- **Where to go:** Click **Active Cases** on the left sidebar, then click **Open Dossier** on the automatically generated case (e.g., `CASE-39C249: AI Anomaly Detected`).
- **What it does:** This is the centralized workspace where analysts build the official Suspicious Activity Report (SAR) for government regulators.
- **What to do (Evidentiary Vault):**
  1. Click the **Evidentiary Vault** tab.
  2. Observe that the AI Engine already automatically tagged the suspicious transaction (`TX-004`) to the case as hard evidence, saving the analyst hours of manual data entry.
- **What to do (Case Narrative):**
  1. Click the **Case Narrative** tab.
  2. Use the Rich Text Editor to write a formal legal summary (using bolding and lists to format the report properly).
  3. Click **Append Note**.
- **What to do (Case Closure & Export):**
  1. In the top right, change the Status dropdown from **Under Investigation** to **Approve & Close (SAR)**.
  2. Enter a mandatory justification for closing the case.
  3. Once closed, the case is permanently locked. Click the new **Export SAR PDF** button to download the finalized government report.

---

## 8. Zero-Trust Security & Accountability
### Step 8: The Immutable Audit Log
- **Where to go:** Click **Audit Logs** on the bottom left sidebar.
- **What it does:** Proves that the platform complies with strict financial data protection laws by monitoring the bank's own employees.
- **What to do:**
  1. Locate the action you took in Step 4 (`ResolutionService.processManualMerge`).
  2. Click **View** on the payload details.
- **What you see:** An Aspect-Oriented Programming (AOP) interceptor runs silently in the background of the Spring Boot application. It intercepted your merge request and immutably saved the exact JSON payload (including your typed justification text) into the database. 
- **Expected Result:** Total accountability. No employee can commit internal fraud without leaving an immutable digital footprint.

---

## 🏁 End-to-End Walkthrough Checklist for Mentor
To experience the full power of Tessera, please complete the following steps in order:

- [ ] **Login** to the application using standard credentials.
- [ ] **Data Ingestion:** Upload the `test_transactions.csv` file and start ingestion to trigger the AI Anomaly engine.
- [ ] **Deduplication:** Navigate to the Deduplication Queue and Approve the pending merge for the suspicious entities.
- [ ] **Graph Workspace:** Search for Account `800`. Notice how the newly merged "Golden Record" identity is now visibly connected to multiple accounts wiring money.
- [ ] **Timeline:** Click the transaction arrow on the graph, then click **View Full Trace** to see the chronological forensics.
- [ ] **Case Dossier:** Open the Active Case generated during ingestion. Note the automatically tagged evidence in the vault. Write a rich-text narrative note, update the case status to Closed, and export the SAR PDF.
- [ ] **Audit Log:** Visit the Audit Logs to verify that your exact actions and API payloads were secretly and immutably recorded by the AOP security interceptor.
