# Test 8: AWS CloudWatch (Monitoring & Logs)

## 📊 1. What is CloudWatch? (Simple Explanation)
CloudWatch is the **CCTV System** of AWS. It watches your servers and tells you if they are healthy, if they are out of RAM, or if hackers are trying to log in.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Setting an alarm for high CPU:

### Step 1: Navigate to CloudWatch
- Search for **"CloudWatch"** in the AWS Console.

### Step 2: View Metrics
- Click **"All metrics"** -> **"EC2"**.
- You can see a graph of how hard your computer is working.

### Step 3: Create an Alarm (The Alert)
- Click **"Alarms"** on the left -> **"All alarms"** -> **"Create alarm"**.
- Select the metric `CPUUtilization` for your server.
- **Threshold**: Set it to `80`. (This means "Alert me if CPU > 80%").

### Step 4: Notification (The Phone Call)
- Select **"In alarm"**.
- Under "Select an SNS topic," type your email address.
- AWS will send you an email if your server is about to crash!

### Step 5: Check Logs
- Click **"Logs" -> "Log groups"**.
- This is where your Java app's `System.out.println` errors show up in the cloud.

---

## 🛠️ 3. CLI Check
```bash
aws logs filter-log-events --log-group-name my-app --filter-pattern "ERROR"
```
