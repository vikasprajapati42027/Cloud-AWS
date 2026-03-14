# Test 14: AWS CloudFront (Content Delivery Network)

## 🚀 1. What is CloudFront? (Simple Explanation)
If your server is in **USA**, a user in **India** will see a slow website because data has to travel across the ocean. CloudFront copies your photos and videos to **"Edge Locations"** in Mumbai, Delhi, etc. The user in India gets the data from Mumbai instantly!

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Speeding up your S3 bucket:

### Step 1: Navigate
- Search for **"CloudFront"** in the AWS Console.

### Step 2: Create Distribution
- Click **"Create CloudFront distribution"**.

### Step 3: Origin Domain
- Select your S3 bucket (from Test 2) as the "Origin."

### Step 4: OAC (Security)
- Select **"Origin access control settings"**.
- This tells S3: "Only allow CloudFront to see my private files."

### Step 5: Geographic Restrictions
- You can tell AWS: "Only show my website to people in India and USA" to save money.

### Step 6: Wait
- It takes about 5-10 minutes to "Deploy" your files to 400+ locations around the world. You will get a NEW URL like `d123.cloudfront.net`. Use this for your app!

---

## 🛠️ 3. CLI Check
```bash
aws cloudfront list-distributions
```
