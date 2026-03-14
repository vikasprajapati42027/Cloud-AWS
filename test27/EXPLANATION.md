# Test 27: AWS Kinesis (Real-time Streaming)

## 🌊 1. What is Kinesis? (Simple Explanation)
SQS (Test 15) is for "Messages." Kinesis is for **"Streaming Data."** 
- **Example**: If you want to track 1 million people using your app and see where they are clicking *right now*, Kinesis collects that massive "river" of data and processes it in real-time.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Creating a Data Stream:

### Step 1: Navigate
- Search for **"Kinesis"** in the AWS Console.

### Step 2: Create Data Stream
- Click **"Create data stream"**.
- **Name**: `Clickstream-Collector`.

### Step 3: Capacity
- Choose **"On-demand"**. (AWS will handle the scaling for you).

### Step 4: Shards
- A "Shard" is like a lane on a highway. More shards = more data per second. 1 shard can handle 1MB/sec.

### Step 5: Viewing Data
- Use the **"Kinesis Data Viewer"** in the console to watch the raw binary data as it flows into AWS from your app!

---

## ��️ 3. CLI Check
```bash
aws kinesis list-streams
```
