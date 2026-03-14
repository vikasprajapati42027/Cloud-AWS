# Test 40: AWS CloudTrail (User Activity Audit)

## 🕵️ 1. What is CloudTrail? (Simple Explanation)
CloudTrail is the **Security Camera** of AWS. Every time someone logs in, clicks a button, or deletes a server, CloudTrail writes down:
1. **Who** did it? (User: Vikas)
2. **When**? (10:00 AM)
3. **What** were they using? (Console or CLI)

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Checking the logs:

### Step 1: Navigate
- Search for **"CloudTrail"** in the AWS Console.

### Step 2: Event History
- Click **"Event history"**.
- You can filter by **"Event name"** (e.g., `TerminateInstances`).
- This will show you exactly who deleted your server!

### Step 3: Create a Trail
- By default, CloudTrail only keeps 90 days. To keep logs forever, click **"Create trail"** and tell it to save logs to an **S3 bucket**.

---

## 🛠️ 4. CLI Check
```bash
aws cloudtrail lookup-events --lookup-attributes AttributeKey=EventName,AttributeValue=RunInstances
```
