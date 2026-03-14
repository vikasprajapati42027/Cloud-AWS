# Test 44: AWS Shield (DDoS Protection)

## ��️ 1. What is Shield? (Simple Explanation)
A **DDoS Attack** is when a million "robot" computers try to access your site at once to crash it. AWS Shield is the **Super-Shield** that blocks these high-volume attacks automatically.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Standard vs Advanced:

### Step 1: Shield Standard (The Default)
- **Good News**: Every AWS customer has Shield Standard **enabled by default for free**. You don't have to do anything! 

### Step 2: Shield Advanced (The Paid Version)
- If you are a big company like Netflix, you pay **$3,000 / month**.
- In the AWS Console, search for **"Shield" -> "AWS Shield Advanced"**.
- It gives you 24/7 access to the **"DDoS Response Team"** (the world's best security engineers).

---

## 🛠️ 3. CLI Check
```bash
aws shield describe-protection
```
