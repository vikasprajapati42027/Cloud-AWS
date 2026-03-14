# Test 21: AWS KMS (Key Management Service)

## 🔑 1. What is KMS? (Simple Explanation)
KMS is like a **Digital Safe**. You use it to create and manage the "Keys" that encrypt your data. If you have sensitive files in S3, you "Lock" them with a KMS Key. Even if someone steals the file, they can't read it without the Key.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Creating your first encryption key:

### Step 1: Navigate
- Search for **"KMS"** in the AWS Console.

### Step 2: Create Key
- Click **"Customer managed keys" -> "Create key"**.
- Select **"Symmetric"** (standard for beginners).

### Step 3: Alias (The Name)
- Give it a name like `my-standard-key`.

### Step 4: Key Administrators
- Select your own IAM user. (This means you can delete the key later).

### Step 5: Key Usage
- Tell AWS who can use this key to encrypt/decrypt data. Select your app's IAM Role.

### Step 6: Use it in S3
- Go to your S3 bucket -> Properties -> Default Encryption.
- Select **"AWS KMS"** and pick your `my-standard-key`. Now every file you upload is automatically locked with your safe!

---

## 🛠️ 3. CLI Check
```bash
aws kms list-keys
```
