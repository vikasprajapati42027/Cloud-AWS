# Test 30: AWS Backup (Centralized Backup)

## 📦 1. What is AWS Backup? (Simple Explanation)
Usually, you have to go to RDS to set RDS backups and EC2 to set EBS backups. AWS Backup is a **Single Dashboard** that manages backups for everything in your account automatically.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Automatically protecting your work:

### Step 1: Navigate
- Search for **"AWS Backup"** in the AWS Console.

### Step 2: Backup Plan
- Click **"Backup plans" -> "Create backup plan"**.
- Choose **"Start with a template"** (e.g., Daily backups).

### Step 3: Assign Resources
- Click **"Assign resources"**.
- You can say: "Backup everything that has a Tag `Environment = Production`."
- Now, whenever you create a new DB or Server with that tag, AWS Backup protects it automatically!

### Step 4: Checking Backups
- Click **"Protected resources"** to see a list of everything that has a successful recovery point.

---

## 🛠️ 3. CLI Check
```bash
aws backup list-backup-plans
```
