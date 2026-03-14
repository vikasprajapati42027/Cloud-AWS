# Test 11: AWS ASG (Auto Scaling Group)

## 📈 1. What is Auto Scaling? (Simple Explanation)
Imagine you have a website. Usually, 10 people use it. But on Sunday, 10,000 people use it. Auto Scaling is like a **Rubber Band**. It stretches (adds more servers) when there's a crowd, and shrinks (deletes servers) when it's quiet to save money.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
How to automate your server growth:

### Step 1: Create a Launch Template
- Go to the **EC2 Console -> Launch Templates**.
- This is the "Blueprint." Tell AWS "Whenever you make a new server, use Linux, t2.micro, and my-key."

### Step 2: Create Auto Scaling Group
- In the EC2 Console, scroll to **"Auto Scaling" -> "Auto Scaling Groups"**.
- Click **"Create Auto Scaling Group"**.
- Select your **Launch Template** from Step 1.

### Step 3: Capacity Settings
- **Desired Capacity**: 2 (Keep 2 servers running minimum).
- **Minimum Capacity**: 1 (Never go below 1).
- **Maximum Capacity**: 10 (Stop at 10 so I don't go bankrupt).

### Step 4: Scaling Policy (The Trigger)
- Click **"Add scaling policy"**.
- Select **"Target tracking"**.
- Set it to **CPU Utilization -> 70%**.
- *Logic*: If the current servers hit 70% CPU, AWS will automatically launch a new one.

---

## 🛠️ 3. CLI Check
```bash
aws autoscaling describe-auto-scaling-groups
```
