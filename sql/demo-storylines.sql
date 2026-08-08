-- Tessera AML Platform Demo Storylines Seeding Script
-- This script safely inserts realistic demo data into an empty database.

-- Insert Admin User if not exists (Password: admin123)
INSERT INTO system_users (id, email, password_hash, role, is_active, failed_login_attempts) 
SELECT 1, 'admin@tessera.com', '$2a$12$t4zHwJv4a2O/52FkK3T6/erG4s5Q.zV4r02d84d14jBqK69d10eK.', 'ROLE_ADMIN', 1, 0 
WHERE NOT EXISTS (SELECT * FROM system_users WHERE id = 1);

-- Storyline A: Suspicious Structuring (Smurfing)
-- "R. K. Verma" layering storyline
INSERT INTO customer_profiles (id, national_id, first_name, last_name, phone_number, physical_address, is_golden_record, is_deleted)
SELECT 100, 'UID-A-100', 'R. K.', 'Verma', '+91-9876543210', 'Mumbai, India', 1, 0
WHERE NOT EXISTS (SELECT * FROM customer_profiles WHERE id = 100);

INSERT INTO customer_profiles (id, national_id, first_name, last_name, phone_number, physical_address, is_golden_record, is_deleted)
SELECT 101, 'UID-A-101', 'Rahul K.', 'Verma', '+91-9876543210', 'Mumbai, India', 0, 0
WHERE NOT EXISTS (SELECT * FROM customer_profiles WHERE id = 101);

-- Bank Accounts for Structuring
INSERT INTO bank_accounts (id, customer_id, account_number, account_type, balance)
SELECT 200, 100, 'ACC-SMURF-1', 'SAVINGS', 150000.00
WHERE NOT EXISTS (SELECT * FROM bank_accounts WHERE id = 200);

INSERT INTO bank_accounts (id, customer_id, account_number, account_type, balance)
SELECT 201, 101, 'ACC-SMURF-2', 'CHECKING', 120000.00
WHERE NOT EXISTS (SELECT * FROM bank_accounts WHERE id = 201);

-- Shell Company Account
INSERT INTO customer_profiles (id, national_id, first_name, last_name, phone_number, physical_address, is_golden_record, is_deleted)
SELECT 102, 'UID-CORP-01', 'Verma', 'Enterprises Ltd', '+91-9998887776', 'Delhi, India', 1, 0
WHERE NOT EXISTS (SELECT * FROM customer_profiles WHERE id = 102);

INSERT INTO bank_accounts (id, customer_id, account_number, account_type, balance)
SELECT 202, 102, 'ACC-SHELL-HQ', 'CORPORATE', 5000000.00
WHERE NOT EXISTS (SELECT * FROM bank_accounts WHERE id = 202);

-- Transactions: Structuring just below the 50,000 threshold
-- Transactions: Structuring just below the 50,000 threshold
INSERT INTO transaction_logs (id, sender_account_id, receiver_account_id, amount, tx_timestamp, transaction_reference, ingestion_batch_id)
SELECT 300, 200, 202, 49500.00, DATE_SUB(NOW(), INTERVAL 2 DAY), 'TX-STR-01', 'DEMO-BATCH'
WHERE NOT EXISTS (SELECT * FROM transaction_logs WHERE id = 300);

INSERT INTO transaction_logs (id, sender_account_id, receiver_account_id, amount, tx_timestamp, transaction_reference, ingestion_batch_id)
SELECT 301, 201, 202, 49900.00, DATE_SUB(NOW(), INTERVAL 2 DAY), 'TX-STR-02', 'DEMO-BATCH'
WHERE NOT EXISTS (SELECT * FROM transaction_logs WHERE id = 301);

INSERT INTO transaction_logs (id, sender_account_id, receiver_account_id, amount, tx_timestamp, transaction_reference, ingestion_batch_id)
SELECT 302, 200, 202, 48500.00, DATE_SUB(NOW(), INTERVAL 1 DAY), 'TX-STR-03', 'DEMO-BATCH'
WHERE NOT EXISTS (SELECT * FROM transaction_logs WHERE id = 302);


-- Storyline B: Offshore Layering Network
-- Target Offshore Entity
INSERT INTO customer_profiles (id, national_id, first_name, last_name, phone_number, physical_address, is_golden_record, is_deleted)
SELECT 103, 'UID-OFF-99', 'Global', 'Ventures LLC', '+44-20-12345678', 'Cayman Islands', 1, 0
WHERE NOT EXISTS (SELECT * FROM customer_profiles WHERE id = 103);

INSERT INTO bank_accounts (id, customer_id, account_number, account_type, balance)
SELECT 203, 103, 'ACC-OFFSHORE', 'CORPORATE', 10000000.00
WHERE NOT EXISTS (SELECT * FROM bank_accounts WHERE id = 203);

-- Large transfer to offshore
INSERT INTO transaction_logs (id, sender_account_id, receiver_account_id, amount, tx_timestamp, transaction_reference, ingestion_batch_id)
SELECT 303, 202, 203, 2500000.00, NOW(), 'TX-LAY-01', 'DEMO-BATCH'
WHERE NOT EXISTS (SELECT * FROM transaction_logs WHERE id = 303);

-- Generate Cases
INSERT INTO investigation_cases (id, title, status, priority, case_reference, assigned_user_id, version)
SELECT 400, 'Suspicious Structuring Network: R.K. Verma', 'OPEN', 'CRITICAL', 'CASE-400', 1, 0
WHERE NOT EXISTS (SELECT * FROM investigation_cases WHERE id = 400);

INSERT INTO investigation_cases (id, title, status, priority, case_reference, assigned_user_id, version)
SELECT 401, 'Offshore Layering: Global Ventures LLC', 'PENDING', 'HIGH', 'CASE-401', 1, 0
WHERE NOT EXISTS (SELECT * FROM investigation_cases WHERE id = 401);

-- Link Evidences to Case 400
INSERT INTO case_evidences (id, case_id, description, file_url)
SELECT 500, 400, 'Structuring Pattern Analysis', 'System Generated Report'
WHERE NOT EXISTS (SELECT * FROM case_evidences WHERE id = 500);

INSERT INTO case_evidence_transactions (evidence_id, transaction_id)
SELECT 500, 300 WHERE NOT EXISTS (SELECT * FROM case_evidence_transactions WHERE evidence_id = 500 AND transaction_id = 300);
INSERT INTO case_evidence_transactions (evidence_id, transaction_id)
SELECT 500, 301 WHERE NOT EXISTS (SELECT * FROM case_evidence_transactions WHERE evidence_id = 500 AND transaction_id = 301);
INSERT INTO case_evidence_transactions (evidence_id, transaction_id)
SELECT 500, 302 WHERE NOT EXISTS (SELECT * FROM case_evidence_transactions WHERE evidence_id = 500 AND transaction_id = 302);
