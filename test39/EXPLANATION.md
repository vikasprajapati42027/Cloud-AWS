# Test 39: AWS Config (Compliance Auditor)

## 📋 1. What is AWS Config? (Simple Explanation)
AWS Config is the **Internal Auditor**. It records every change in your account. 
- **Example**: If Vikas changes a Security Group to "Public" (dangerous!), AWS Config will notice and can automatically change it back to "Private."

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Recording your history:

### Step 1: Navigate
- Search for **"Config"** in the AWS Console.

### Step 2: Set up Recorder
- Click **"Settings"**.
- Turn on the **"Recording"** button. This will start tracking every EC2, S3, and DB change.

### Step 3: Rules
- Click **"Rules" -> "Add rule"**.
- Search for `s3-bucket-public-read-prohibited`.
- Now, if anyone makes a bucket public, the rule will turn **Red**, alerting you!

---

## 🛠️ 4. CLI Check
```bash
aws configservice describe-configuration-recorders
```
