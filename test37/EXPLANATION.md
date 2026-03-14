# Test 37: AWS Snowball (Physical Data Transfer)

## 🧊 1. What is Snowball? (Simple Explanation)
If you have **100 Terabytes** of data, it would take years to upload over the internet. Snowball is a **Rugged Physical Hard Drive** (about the size of a suitcase) that Amazon mails to your house. You plug it in, copy your files, and mail it back to Amazon. 

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Ordering a Snowball:

### Step 1: Navigate
- Search for **"AWS Snow Family"** in the AWS Console.

### Step 2: Create Job
- Click **"Create job" -> "Import into S3"**.

### Step 3: Choose Device
- Select **"Snowball Edge"**.

### Step 4: Shipping Address
- Type your office/home address.

### Step 5: Transfer
- When the box arrives, plug it into your network. Use a tool called **"Snowball Client"** to move your files.
- Once done, the screen on the box will change to a shipping label automatically. Just give it to the courier!

---

## 🛠️ 3. CLI Check
```bash
aws snowballedging list-jobs
```
