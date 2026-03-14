# Test 22: AWS WAF (Web Application Firewall)

## 🛡️ 1. What is WAF? (Simple Explanation)
WAF is like an **Inspector** that stands in front of your Load Balancer. It looks at every user coming to your site. If it sees a hacker trying to send a malicious script or an "SQL Injection," WAF blocks them instantly.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Blocking a bad IP address:

### Step 1: Navigate
- Search for **"WAF & Shield"** in the AWS Console.

### Step 2: Web ACL
- Click **"Web ACLs" -> "Create web ACL"**.
- **Resource Type**: Select "CloudFront" or "Application Load Balancer".

### Step 3: Rules
- Click **"Add rules" -> "Add managed rule groups"**.
- Select **"AWS Managed Rules - Common Rule Set"**. AWS already knows 99% of how hackers think and will block them for you.

### Step 4: IP Set (Manual Blocking)
- If you see a specific IP (e.g., `103.55.x.x`) attacking your site:
- Go to **"IP Sets" -> "Create IP Set"**.
- Add the IP. 
- In your Web ACL, add a rule to **BLOCK** that IP Set.

---

## 🛠️ 3. CLI Check
```bash
aws wafv2 list-web-acls --scope REGIONAL
```
