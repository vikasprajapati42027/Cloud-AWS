# Test 9: AWS ELB (Elastic Load Balancing)

## ⚖️ 1. What is ELB? (Simple Explanation)
Imagine you have a very popular website. One server can't handle 10,000 users. You buy 5 servers. ELB is the **Receptionist** who stands at the door and says "User 1, go to Server A. User 2, go to Server B."

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Setting up a Load Balancer:

### Step 1: Navigate
- Go to the **EC2 Console**.
- Scroll down the left sidebar to **"Load Balancing" -> "Load Balancers"**.

### Step 2: Create Load Balancer
- Click **"Create load balancer"**.
- Select **"Application Load Balancer (ALB)"**. (This is the best one for websites).

### Step 3: Listeners
- Set it to **HTTP Port 80**. This is where users connect.

### Step 4: Target Groups (The Servers)
- You must tell the ELB which servers it is managing.
- Click **"Create target group"**.
- Select your 2 or 3 EC2 servers.

### Step 5: Health Checks
- The ELB will ping your servers every 30 seconds. If a server doesn't respond, the ELB will **stop sending users there** so the website doesn't crash for them.

---

## 🛠️ 3. CLI Check
```bash
aws elbv2 describe-load-balancers
```
