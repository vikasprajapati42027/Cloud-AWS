# Test 12: AWS EBS (Elastic Block Store)

## 💾 1. What is EBS? (Simple Explanation)
EBS is like a **Hard Drive** or **USB Flash Drive** for your EC2 server. When you "Terminate" a server, the computer is gone, but the EBS drive can stay. You can unplug it from one server and plug it into another.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Creating extra storage:

### Step 1: Navigate
- Go to the **EC2 Console**.
- Scroll to **"Elastic Block Store" -> "Volumes"**.

### Step 2: Create Volume
- Click **"Create volume"**.
- **Size**: 10 GB (GP3 is the standard type).
- **Availability Zone**: **CRITICAL!** It must be the SAME as your EC2 server (e.g., `us-east-1a`). You can't plug a drive into a computer in a different building!

### Step 3: Attach to Instance
- Once created, right-click the Volume -> **"Attach volume"**.
- Select your running EC2 server.

### Step 4: Login and Format (Inside Linux)
- Even after attaching, you must tell Linux to use it.
- `lsblk` (See the new drive).
- `mkfs -t xfs /dev/xvdf` (Format it).
- `mount /dev/xvdf /data` (Now you can save files!).

---

## 🛠️ 3. CLI Check
```bash
aws ec2 create-volume --size 10 --availability-zone us-east-1a
```
