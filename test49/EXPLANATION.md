# Test 49: AWS License Manager

## 🔑 1. What is License Manager? (Simple Explanation)
If you use paid software like **Windows Server** or **Oracle DB**, you have licenses. If you use more than you paid for, the software company might sue you. License Manager tracks your licenses and **Blocks** you from starting a new server if you've reached your limit.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Tracking your licenses:

### Step 1: Navigate
- Search for **"License Manager"** in the AWS Console.

### Step 2: Create Customer Managed License
- Type the name (e.g., "Microsoft SQL Server").

### Step 3: Set Limit
- Tell AWS: "I only have **1 license**."

### Step 4: Associate Resource
- Link your EC2 server to this license. Now, if you try to start a second server, AWS will say "Stop! You don't have enough licenses."

---

## 🛠️ 3. CLI Check
```bash
aws license-manager list-license-configurations
```
