# Test 35: AWS Lightsail (The "Small Business" AWS)

## 🕯️ 1. What is Lightsail? (Simple Explanation)
AWS can be scary with hidden costs. Lightsail is **AWS on a Budget**. You get a fixed monthly price (e.g., $3.50/month) for a server, a database, and a static IP. It's like buying a meal deal instead of an expensive buffet.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Creating a WordPress site:

### Step 1: Navigate
- Search for **"Lightsail"** (It has its own separate simple console!).

### Step 2: Create Instance
- Click **"Create instance"**.

### Step 3: Pick your Blueprint
- Select **"WordPress"**. AWS will pre-install everything (OS, Web Server, Database) for you.

### Step 4: Choose Plan
- Select the **$3.50 / month** plan.
- Click **"Create instance"**.
- Your WordPress site will be ready in 2 minutes!

---

## 🛠️ 3. CLI Check
```bash
aws lightsail get-instances
```
