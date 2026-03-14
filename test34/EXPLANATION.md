# Test 34: AWS App Runner (The Easiest way to Deploy)

## 🏃 1. What is App Runner? (Simple Explanation)
If ECS and EKS are too confusing, use **App Runner**. It is designed specifically for Web Apps. You just point it to your Github repo, and it handles the Load Balancer, the SSL, the Auto Scaling, and the Deployment automatically.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Deploying from code:

### Step 1: Navigate
- Search for **"App Runner"** in the AWS Console.

### Step 2: Source
- Select **"Source code repository"**.
- Connect your **Github** account and pick your Java/React project.

### Step 3: Build Settings
- **Runtime**: Select `Java 17` or `Node.js 18`.
- **Build Command**: `mvn clean install` (for Java).
- **Start Command**: `java -jar target/app.jar`.

### Step 4: Create & Deploy
- Click Create. AWS will give you a **URL** in about 5 minutes. No manual Load Balancer needed!

---

## 🛠️ 3. CLI Check
```bash
aws apprunner list-services
```
