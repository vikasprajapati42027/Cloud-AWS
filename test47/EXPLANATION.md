# Test 47: AWS Resource Groups

## 📁 1. What is Resource Groups? (Simple Explanation)
If you have 50 servers, 20 databases, and 10 S3 buckets, it's a mess. Resource Groups allows you to **Bundle** them together based on a project. 
- **Example**: Group all things for "Project-Vikas" so you can see them on one page.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Bundling your items:

### Step 1: Navigate
- Search for **"Resource Groups & Tag Editor"** in the AWS Console.

### Step 2: Create Query
- Click **"Create resource group"**.
- Choose **"Tag based"**.

### Step 3: Set Tag
- Tag Key: `Project`.
- Tag Value: `VikasApp`.

### Step 4: Group Results
- Click **"Preview results"**. AWS will find every EC2, S3, and DB that has this tag and put them in a list for you. Now you can manage them as one unit!

---

## 🛠️ 3. CLI Check
```bash
aws resource-groups list-groups
```
