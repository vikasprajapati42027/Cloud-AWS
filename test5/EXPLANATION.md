# Test 5: AWS RDS (Relational Database Service)

## 🗄️ 1. What is RDS? (Simple Explanation)
In the old days, you had to install MySQL on a computer, manage backups, and update the software yourself. RDS is a **Managed Database**. AWS does the boring stuff (backups, security patches) while you just write SQL queries.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Setting up your first MySQL database:

### Step 1: Navigate to RDS
- Search for **"RDS"** in the AWS Console and click it.

### Step 2: Create Database
- Click the orange **"Create database"** button.
- Choose **"Standard create"**.

### Step 3: Select Engine
- Select **"MySQL"**. 

### Step 4: Templates (CRITICAL!)
- Select **"Free Tier"**. 
- *Why?* If you select "Production," AWS will give you a very expensive database ($100+/mo). Free tier is free for 1 year.

### Step 5: Settings
- **DB instance identifier**: `my-test-db`.
- **Master username**: `admin`.
- **Master password**: Give it a strong password (like `Vikas#123`).

### Step 6: Connectivity
- **Public access**: Select **"Yes"**. 
- *Note*: Usually, we select "No" for security, but as a beginner, you need "Yes" to connect from your laptop (using MySQL Workbench).

### Step 7: Final Click
- Scroll to the bottom and click **"Create database"**. 
- It takes about 5-10 minutes to "Provision." Once it says "Available," you can use it!

---

## 🚀 3. Scaling Options
- **Multi-AZ**: If Building A catches fire, Building B takes over automatically.
- **Read Replicas**: If your website is too popular, create 5 "Copies" of the DB to handle read traffic.

## 🛠️ 4. CLI Check
```bash
aws rds describe-db-instances # Shows your DB status (Step 7)
```
