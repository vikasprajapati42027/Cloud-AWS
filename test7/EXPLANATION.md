# Test 7: AWS Route 53 (Global DNS)

## �� 1. What is Route 53? (Simple Explanation)
Route 53 is the **Internet's Address Book**. When you type `google.com`, Route 53 looks up the IP address (like `1.2.3.4`) so your browser can find the server.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Setting up a domain name:

### Step 1: Navigate to Route 53
- Search for **"Route 53"** in the AWS Console.

### Step 2: Register a Domain (Optional/Paid)
- Click **"Registered domains"**.
- You can buy a name like `vikas-java-app.com`.

### Step 3: Create a Hosted Zone
- If you already have a domain, click **"Create hosted zone"**.
- Type your domain name (e.g., `vikas.com`).

### Step 4: Create a Record
- This links your name to a server.
- Click **"Create record"**.
- **Record type**: `A - IPv4 address`.
- **Value**: Type the IP of your EC2 server (from Test 1).
- Now, when someone types `vikas.com`, they reach your computer!

---

## 🏥 3. Health Checks
- You can tell Route 53 to "Watch" your server. If the server dies, Route 53 can automatically send users to a "Backup" server. This is called **Failover**.

## 🛠️ 4. CLI Check
```bash
aws route53 list-hosted-zones # Shows Step 3
```
