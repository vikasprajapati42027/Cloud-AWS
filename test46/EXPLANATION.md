# Test 46: AWS Artifact (Compliance Docs)

## �� 1. What is Artifact? (Simple Explanation)
If you are building a Medical or Banking app, the government will ask: "Is AWS secure? Show me proof!" AWS Artifact is a **Document Portal** where you can download official security certificates (ISO, SOC, HIPAA) to show your auditors.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Downloading a report:

### Step 1: Navigate
- Search for **"Artifact"** in the AWS Console.

### Step 2: View Reports
- Click **"View reports"**.

### Step 3: Search
- Type **"ISO 27001"** (This is the most common safety certificate).

### Step 4: Download
- Click on the report. You might need to click "Accept Terms." 
- Now you have a PDF you can send to your bank or government as proof that your cloud is safe!

---

## 🛠️ 3. CLI Check
(Artifact is mostly UI-based, CLI is limited).
```bash
aws artifact list-reports
```
