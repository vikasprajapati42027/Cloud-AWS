# Test 36: AWS Direct Connect (Dedicated Network)

## 🔌 1. What is Direct Connect? (Simple Explanation)
Usually, you connect to AWS over the Public Internet. If you are a big bank, the internet is too slow and not secure enough. Direct Connect is like a **Private Fibre-Optic Cable** that runs directly from your office to Amazon's building.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
How to get started:

### Step 1: Navigate
- Search for **"Direct Connect"** in the AWS Console.

### Step 2: Connections
- Click **"Create connection"**.
- You must pick a **Location** (e.g., "Equinix Mumbai").

### Step 3: Pick Speed
- Choose 1 Gbps or 10 Gbps.

### Step 4: Letter of Authority (LOA)
- AWS will give you a PDF. You give this to your Internet Provider (ISP). They use it to physically plug their cable into AWS.

---

## 🛠️ 3. CLI Check
```bash
aws directconnect describe-connections
```
