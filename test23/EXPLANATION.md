# Test 23: AWS Secrets Manager

## 🔒 1. What is Secrets Manager? (Simple Explanation)
**NEVER** put your Database Password in your Java code/Github. If someone sees your code, they have your password. Secrets Manager is a **Safe** where you store the password. Your app asks AWS for the password at runtime.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Storing a DB password:

### Step 1: Navigate
- Search for **"Secrets Manager"** in the AWS Console.

### Step 2: Store a New Secret
- Click **"Store a new secret"**.
- Select **"Credentials for RDS database"**.
- Type your username (`admin`) and password (`VikasSecret#123`).

### Step 3: Name the Secret
- Give it a path-like name: `prod/db/main`.

### Step 4: Rotation (The Best Part)
- You can tell AWS: "Every 30 days, change my database password automatically." AWS will change the password in the DB and update the Secret. Hackers hate this!

### Step 5: Get Code
- Click on your secret. Scroll to the bottom. AWS even gives you the **Java Code** to copy-paste into your app to read this secret!

---

## 🛠️ 3. CLI Check
```bash
aws secretsmanager get-secret-value --secret-id prod/db/main
```
