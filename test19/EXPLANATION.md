# Test 19: AWS DynamoDB (Key-Value Database)

## ⚡ 1. What is DynamoDB? (Simple Explanation)
DynamoDB is a **NoSQL Database**. It doesn't use "Tables and Joins" like MySQL. It's like a giant, super-fast JSON file. 
- **The Best Part**: It scale to ANY size. Even if you have 100 billion rows, it will respond in **10 milliseconds**. Used by Amazon.com for Prime Day!

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Creating your first NoSQL table:

### Step 1: Navigate
- Search for **"DynamoDB"** in the AWS Console.

### Step 2: Create Table
- Click **"Create table"**.
- **Table name**: `Users`.
- **Partition Key**: `user_id` (String). This is the unique ID.

### Step 3: Table Settings
- Keep **"Default settings"** for now.
- Click **"Create table"**.

### Step 4: Explore Items
- Click on your table name -> **"Explore table items"**.
- Click **"Create item"**.
- You can add anything you want! `id: 1`, `name: Vikas`, `is_senior: true`.
- In NoSQL, Row 1 can have "Age" and Row 2 can have "Address" - it doesn't have to be the same!

---

## 🛠️ 3. CLI Check
```bash
aws dynamodb put-item --table-name Users --item '{"user_id": {"S": "1"}}'
```
