# Test 17: AWS SES (Simple Email Service)

## 📧 1. What is SES? (Simple Explanation)
SES is used to send **Massive amounts of professional emails**. If you built a website and want to send "Welcome" emails to 1 million users, you use SES. It is much cheaper and more reliable than using a personal Gmail account for your app.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Verifying your identity:

### Step 1: Navigate
- Search for **"SES"** in the AWS Console.

### Step 2: Verified Identities
- Click **"Verified identities" -> "Create identity"**.
- Select **"Email address"**.
- Type your email.

### Step 3: Verification Link
- Check your email and click the link from AWS. Now AWS knows you "Own" this email and won't let hackers use it.

### Step 4: Sandbox Mode (Warning)
- Every NEW SES account starts in a **"Sandbox"**. This means:
  - You can only send 200 emails per day.
  - You can ONLY send emails to other "Verified" addresses (like your own).
- To send emails to real strangers, you must click **"Request production access"** and explain what you are building.

---

## ��️ 5. CLI Check
```bash
aws ses send-email --from v@test.com --destination "ToAddresses=x@test.com" --message ...
```
