# Test 25: AWS Redshift (Data Warehousing)

## 📊 1. What is Redshift? (Simple Explanation)
MySQL (RDS) is for small everyday data. Redshift is for **Big Data Analysis**. If you have 10 years of sales data (billions of rows) and you want to ask: "Which city spent the most money in July?", Redshift will answer in seconds while MySQL would crash.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Launching a cluster:

### Step 1: Navigate
- Search for **"Redshift"** in the AWS Console.

### Step 2: Create Cluster
- Click **"Create cluster"**.
- **Node Type**: Choose the smallest (like `dc2.large`).

### Step 3: Database Details
- **Admin username**: `awsadmin`.
- **Admin password**: `VikasPass#123`.

### Step 4: Loading Data (COPY Command)
- Redshift doesn't like individual `INSERT` commands.
- You upload your big CSV file to **S3** first.
- Run the `COPY` command inside Redshift to suck the data from S3 at light speed.

---

## 🛠️ 3. CLI Check
```bash
aws redshift describe-clusters
```
