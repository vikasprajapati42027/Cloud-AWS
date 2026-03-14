# Test 41: AWS Macie (Data Privacy)

## 🔍 1. What is Macie? (Simple Explanation)
If you have millions of files in S3, you might accidentally have a file with **Credit Card numbers** or **Passwords** in it. Macie uses AI to scan your S3 buckets and warns you: "Hey, I found sensitive data in this file!"

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Scanning for secrets:

### Step 1: Navigate
- Search for **"Macie"** in the AWS Console.

### Step 2: Get Started
- Click **"Enable Macie"**. (Note: Macie has a 30-day free trial).

### Step 3: Jobs
- Click **"Jobs" -> "Create job"**.
- Select the **S3 bucket** you want to scan.

### Step 4: Managed Data Identifiers
- Tell Macie what to look for: `Credit Card`, `SSN`, `Passport Number`.

### Step 5: Results
- Once the scan finishes, click **"Findings"**. If anything shows up, you should encrypt or delete those files immediately!

---

## 🛠️ 3. CLI Check
```bash
aws macie2 list-findings
```
