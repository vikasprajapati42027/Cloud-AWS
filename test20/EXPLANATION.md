# Test 20: AWS Cognito (User Authentication)

## 🔐 1. What is Cognito? (Simple Explanation)
Cognito is the **"Login Page"** for your app. Instead of you writing code for "Forgot Password," "Email Verification," and "MFA," you use Cognito. It handles the secure storage of passwords and logins for you.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Setting up a User Pool:

### Step 1: Navigate
- Search for **"Cognito"** in the AWS Console.

### Step 2: Create User Pool
- Click **"Create user pool"**.

### Step 3: Login Options
- Select **"Email"**. This means users log in with their email address.

### Step 4: Password Policy
- Select **"Cognito defaults"**. (Must have 8 chars, 1 number, 1 special char).

### Step 5: Hosted UI (The Shortcut)
- Cognito can even give you a pre-made Login Page!
- Click **"App integration"** -> **"Create app client"**.
- Now you have a URL like `my-app.auth.aws.com/login`. You send your users there, they sign up, and AWS tells your app when they are logged in.

---

## 🛠️ 3. CLI Check
```bash
aws cognito-idp list-user-pools
```
