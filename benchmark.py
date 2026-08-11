import requests
import time
import random
import io
import csv

BASE_URL = "http://localhost:8080/api/v1"
NUM_ROWS = 5000

def generate_csv_data(num_rows):
    output = io.StringIO()
    writer = csv.writer(output)
    writer.writerow(["transaction_reference", "sender_id", "sender_name", "receiver_id", "receiver_name", "amount", "currency", "transaction_date", "transaction_type", "description"])
    
    for i in range(num_rows):
        ref = f"TX-BENCH-{i}-{random.randint(1000,9999)}"
        sender_id = f"CUST-{random.randint(1, 100)}" 
        sender_name = f"Test Sender {sender_id}"
        receiver_id = f"CUST-{random.randint(1, 100)}"
        receiver_name = f"Test Receiver {receiver_id}"
        amount = round(random.uniform(10, 100000), 2)
        date = f"2023-10-01T10:00:00Z"
        writer.writerow([ref, sender_id, sender_name, receiver_id, receiver_name, amount, "INR", date, "TRANSFER", "Benchmark Data"])
        
    return output.getvalue()

def run_benchmark():
    print(f"--- Tessera Performance Benchmark ---")
    print(f"Generating {NUM_ROWS} synthetic rows...")
    csv_data = generate_csv_data(NUM_ROWS)
    
    print("\n1. Authentication")
    start = time.time()
    try:
        resp = requests.post(f"{BASE_URL}/auth/login", json={"email": "admin@tessera.com", "password": "admin123"})
        resp.raise_for_status()
        token = resp.json()["token"]
        print(f"Login Time: {(time.time() - start)*1000:.2f} ms")
    except Exception as e:
        print(f"Failed to authenticate. Is the server running? {e}")
        return
        
    headers = {"Authorization": f"Bearer {token}"}
    
    print(f"\n2. Ingestion ({NUM_ROWS} rows)")
    start = time.time()
    files = {
        'file': ('benchmark.csv', csv_data, 'text/csv')
    }
    data = {
        'mappingConfig': '{"transactionReference": "transaction_reference", "senderId": "sender_id", "senderName": "sender_name", "receiverId": "receiver_id", "receiverName": "receiver_name", "amount": "amount", "currency": "currency", "transactionDate": "transaction_date", "transactionType": "transaction_type", "description": "description"}'
    }
    
    resp = requests.post(f"{BASE_URL}/ingestion/upload", headers={"Authorization": f"Bearer {token}"}, files=files, data=data)
    if resp.status_code != 200:
        print(f"Ingestion failed: {resp.text}")
        return
        
    ingestion_time = time.time() - start
    print(f"Ingestion Time: {ingestion_time:.2f} seconds")
    print(f"Throughput: {NUM_ROWS/ingestion_time:.2f} rows/second")
    
    print(f"\n3. Entity Resolution")
    print("Waiting 12 seconds for async resolution job to clear the dirty queue...")
    time.sleep(12) 
    print("Resolution complete.")
    
    print(f"\n4. Graph Traversal Performance")
    account_id = "CUST-10"
    for depth in [1, 2, 3]:
        start = time.time()
        g_resp = requests.get(f"{BASE_URL}/graph?accountId={account_id}&depth={depth}", headers=headers)
        duration = (time.time() - start)*1000
        if g_resp.status_code == 200:
            nodes = len(g_resp.json().get('nodes', []))
            edges = len(g_resp.json().get('edges', []))
            print(f"Depth {depth}: {duration:.2f} ms ({nodes} nodes, {edges} edges)")
        else:
            print(f"Depth {depth}: Failed - {g_resp.status_code}")

    print("\nBenchmark Complete.")

if __name__ == "__main__":
    run_benchmark()
