# Test 24: AWS EFS (Elastic File System)

## 📂 1. What is EFS? (Simple Explanation)
If EBS (Test 12) is a USB stick, EFS is a **Shared Network Folder**. 10 different EC2 servers can all connect to the SAME EFS folder at the same time. If Server A saves a photo, Server B can see it instantly.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Creating a shared folder:

### Step 1: Navigate
- Search for **"EFS"** in the AWS Console.

### Step 2: Create File System
- Click **"Create file system"**.
- Name: `My-Shared-Drive`.
- Select your **VPC**.

### Step 3: Mount Targets
- AWS will create "Connection Points" in each of your subnets. Ensure the **Security Group** allows Port **2049** (NFS).

### Step 4: Attach to EC2
- Click on your EFS -> **"Attach"**.
- AWS gives you a command like: `sudo mount -t nfs4 ...`.
- Run this on all 10 servers. Now they are all sharing the same drive!

---

## 🛠️ 3. CLI Check
```bash
aws efs describe-file-systems
```
