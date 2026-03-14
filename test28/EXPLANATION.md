# Test 28: AWS X-Ray (Application Debugging)

## 🩺 1. What is X-Ray? (Simple Explanation)
In a microservices world, if a user clicks a button and it is slow, you don't know why. Is it the App? The Database? The S3 bucket? X-Ray is the **Stethoscope**. It draws a "Map" of the user's request and tells you exactly which service is taking too long.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Finding a bottleneck:

### Step 1: Navigate
- Search for **"CloudWatch"** (X-Ray is now part of CloudWatch) -> **"X-Ray traces"**.

### Step 2: Service Map
- Click **"Service map"**.
- You will see circles representing your services. If a circle is **Red**, that service has an error!

### Step 3: Trace Details
- Click on a slow request.
- You will see a timeline (Gantt chart).
- **Example**: 
  - Java App: 10ms
  - MySQL Query: 900ms <-- **Found it!** Your database query needs an index.

---

## 🛠️ 3. CLI Check
```bash
aws xray get-service-graph --start-time ...
```
