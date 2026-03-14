# Test 2: AWS S3 (Simple Storage Service)

## ☁️ 1. What is S3? (Simple Explanation)
S3 is like a **Infinite Hard Drive** (or a massive Google Drive) in the sky. You can store any file (Images, Videos, Logs, Backups) and access it from anywhere.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Follow these steps to upload your first file:

### Step 1: Navigate to S3
- Login to the AWS Console.
- Search for **"S3"** at the top and click it.

### Step 2: Create a Bucket
- A "Bucket" is like a folder.
- Click the orange **"Create bucket"** button.
- **Bucket name**: must be unique globally (like `vikas-first-bucket-2024`).
- **Region**: Pick the one closest to you (e.g., Mumbai or US East).

### Step 3: Security (Block Public Access)
- By default, AWS covers everything so your files are private. Leave **"Block all public access"** checked unless you are hosting a public website.

### Step 4: Finalize
- Scroll to the bottom and click **"Create bucket"**.

### Step 5: Upload a File
- Click on the name of your new bucket.
- Click the orange **"Upload"** button.
- Drag and drop any file from your laptop and click **"Upload"**.

---

## 🛠️ 3. CLI Walkthrough
Once you are a pro, you can upload millions of files with one command:

```bash
aws s3 cp my-photo.jpg s3://vikas-bucket-name/  # Step 5 (The Upload)
```

## 🔐 4. Access Control
- **IAM Policy**: "Vikas can access this bucket."
- **Bucket Policy**: "Anyone from this IP address can see files in this bucket."
