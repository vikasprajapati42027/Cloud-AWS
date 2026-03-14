# Test 43: AWS Inspector (Vulnerability Scanner)

## 🩺 1. What is Inspector? (Simple Explanation)
Inspector looks at your **installed software** inside EC2. 
- **Example**: If you are using an old version of Java or Linux that has a known bug/virus risk, Inspector will tell you: "Your server is at risk! Please update to Java 21."

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Checking for holes:

### Step 1: Navigate
- Search for **"Inspector"** in the AWS Console.

### Step 2: Enable
- Click **"Enable Inspector"**.

### Step 3: Scanning
- Inspector will automatically scan every EC2 server that has the **Systems Manager (SSM) Agent** installed.

### Step 4: Vulnerabilities
- Click **"All findings"**.
- It will show you a "Score" (Critical, High, Medium).
- **Action**: Run `sudo yum update` on your servers to fix the "Critical" ones!

---

## 🛠️ 3. CLI Check
```bash
aws inspector2 list-findings
```
