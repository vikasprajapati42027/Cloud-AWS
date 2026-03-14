# Test 3: AWS IAM (Identity & Access Management)

## 🛡️ 1. What is IAM? (Simple Explanation)
IAM is the **Security Guard** of your AWS account. By default, AWS is like a locked house. IAM allows you to give keys to different people (Developers, Admins) and decide who can enter the Kitchen (S3) or the Garage (EC2).

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
How to create a safe user for yourself (Never use your "Root" account for daily work!):

### Step 1: Navigate to IAM
- Search for **"IAM"** in the AWS Console and click it.

### Step 2: Create a User
- On the left sidebar, click **"Users"**.
- Click the orange **"Create user"** button.
- **User name**: e.g., `Vikas_Dev`.

### Step 3: Permissions (The Key)
- Select **"Attach policies directly"**.
- Search for **`AmazonS3FullAccess`** or `AdministratorAccess` (if you are the only dev).
- Check the box next to it.

### Step 4: Security Credentials
- Once the user is created, click on the **User Name**.
- Go to the **"Security credentials"** tab.
- Click **"Create access key"**.
- Select **"Command Line Interface"**.
- **CRITICAL**: Copy the **Access Key ID** and **Secret Access Key**. If you close the window, you lose the secret forever!

---

## 🛡️ 3. The 3 Pillars of IAM
1. **Users**: Individual people (Vikas).
2. **Groups**: Team of people (e.g., `Backend_Team`). Every member gets the same permissions.
3. **Roles**: For **Services**. (e.g., Give the EC2 server a "Role" so it can talk to S3 without needing a password).

## 📝 4. CLI Setup
Open your terminal and type:
```bash
aws configure
```
- Paste your **Access Key ID**.
- Paste your **Secret Access Key**.
- Done! Your terminal is now connected to AWS.
