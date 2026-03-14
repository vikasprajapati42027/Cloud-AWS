# Test 42: AWS GuardDuty (Threat Detection)

## 🕵️ 1. What is GuardDuty? (Simple Explanation)
GuardDuty is your **Security Alarm**. It watches your network traffic and logs. If it sees someone from North Korea trying to login to your server, or if your server starts sending out BitCoin spam, GuardDuty alerts you.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Activating protection:

### Step 1: Navigate
- Search for **"GuardDuty"** in the AWS Console.

### Step 2: Enable
- Click **"Get started" -> "Enable GuardDuty"**.
- That's it! There is no configuration needed. GuardDuty will immediately start analyzing.

### Step 3: Findings
- If you see a finding like `UnauthorizedAccess:EC2/sshBruteForce`, it means someone is trying to guess your password. 
- **Action**: Change your Security Group to only allow your IP!

---

## 🛠️ 3. CLI Check
```bash
aws guardduty list-detectors
```
