# Test 26: AWS Athena (Query S3 with SQL)

## 🔍 1. What is Athena? (Simple Explanation)
Athena is "Magic SQL." Usually, to run SQL, you need a database server. Athena lets you run **SQL queries directly on files in S3**. If you have a CSV file sitting in S3, you can query it with `SELECT * FROM ...` without moving it!

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Querying a CSV file:

### Step 1: Navigate
- Search for **"Athena"** in the AWS Console.

### Step 2: Set Query Result Location (CRITICAL!)
- Click **"Settings" -> "Manage"**.
- Select an S3 bucket where Athena can save the results of your queries. Athena won't run until you do this!

### Step 3: Create Table
- Use the **"Glue Crawler"** (from Test 18) to scan your CSV file first.
- Once finished, the table will show up in the Athena sidebar.

### Step 4: Run SQL
- In the Query Editor, type:
  ```sql
  SELECT * FROM MyCsvTable WHERE price > 100 LIMIT 10;
  ```
- Click **"Run"**. You get the results instantly!

---

## 🛠️ 3. CLI Check
```bash
aws athena start-query-execution --query-string "SELECT * FROM db.table" ...
```
