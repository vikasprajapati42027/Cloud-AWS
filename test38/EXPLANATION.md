# Test 38: AWS Storage Gateway (Hybrid Cloud)

## ☁️ 1. What is Storage Gateway? (Simple Explanation)
Storage Gateway connects your **Physical Office** to the **AWS Cloud**. 
- **Example**: You have a local folder in your office server. When you save a file there, Storage Gateway automatically uploads it to **S3** in the background. It's like a "Magic Portal" for your files.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Setting up a File Gateway:

### Step 1: Navigate
- Search for **"Storage Gateway"** in the AWS Console.

### Step 2: Create Gateway
- Click **"Create gateway"**.
- Choose **"S3 File Gateway"**.

### Step 3: Select Hosting
- Select **"VMware"** or **"EC2"**. (This is where the gateway software will run).

### Step 4: Connect to S3
- Tell the gateway which S3 bucket it should upload to.

### Step 5: Mount as NFS
- On your office computers, you simply "Mount" the gateway like a network drive. 

---

## 🛠️ 3. CLI Check
```bash
aws storagegateway list-gateways
```
