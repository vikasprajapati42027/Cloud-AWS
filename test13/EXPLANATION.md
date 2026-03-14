# Test 13: AWS ElastiCache (Redis/Memcached)

## ⚡ 1. What is ElastiCache? (Simple Explanation)
If your website is slow because the Database is slow, you use a **Cache**. ElastiCache stores your most popular data in **RAM** (Super fast). It's like a "Quick Access" tray on your desk.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Setting up a Redis cluster:

### Step 1: Navigate
- Search for **"ElastiCache"** in the AWS Console.

### Step 2: Create Cluster
- Click **"Create Redis cluster"**.
- **Cluster mode**: Keep it disabled for now (simpler for beginners).

### Step 3: Node Type (Hardware)
- Select `cache.t2.micro` or `cache.t3.micro`. (Small and cheap).

### Step 4: Security
- **CRITICAL**: Redis uses Port **6379**. You must go to the **VPC Security Group** of your Redis and "Allow" traffic from your EC2 server's IP. 

### Step 5: Connecting
- Your app will use a "Primary Endpoint" (like `my-redis.xxxx.cache.aws.com`).
- Paste this into your Java `application.properties`.

---

## 🛠️ 3. CLI Check
```bash
aws elasticache describe-cache-clusters
```
