# Test 18: AWS Glue (Data Integration)

## 🧹 1. What is Glue? (Simple Explanation)
Glue is the **"janitor"** of your data.
- **E (Extract)**: Takes messy data from S3, MySQL, and logs.
- **T (Transform)**: Cleans it (e.g., changes dates to a standard format).
- **L (Load)**: Saves it into a "Data Warehouse" (Redshift) so you can make graphs.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Scanning your data:

### Step 1: Navigate
- Search for **"Glue"** in the AWS Console.

### Step 2: Create a Crawler
- A "Crawler" is a robot that looks at your files in S3 and guesses what the table layout should be.
- Click **"Crawlers" -> "Create crawler"**.

### Step 3: Data Source
- Select your S3 bucket (with a CSV or JSON file inside).

### Step 4: Database
- Select a **"Database"** (This is just a logical folder in Glue, not a real MySQL DB).

### Step 5: Run!
- Click **"Run crawler"**. Wait 2 minutes. Glue will tell you: "I found a table with 5 columns: Name, Age, Salary..."

---

## 🛠️ 3. CLI Check
```bash
aws glue get-tables --database-name my-data
```
