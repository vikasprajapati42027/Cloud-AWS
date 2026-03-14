# Test 6: AWS VPC (Virtual Private Cloud)

## 🌐 1. What is VPC? (Simple Explanation)
VPC is your own **Private Corner** of the internet. It is like having your own physical data center, with your own routers and security, but entirely in the cloud.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
How to create a simple network for your servers:

### Step 1: Navigate to VPC
- Search for **"VPC"** in the AWS Console.

### Step 2: Create VPC
- Click the orange **"Create VPC"** button.
- Select **"VPC only"**.
- **Name**: `Vikas-VPC`.
- **IPv4 CIDR**: Type **`10.0.0.0/16`**. This means you have 65,536 available internal IP addresses.

### Step 3: Create Subnets (Small Rooms)
- On the left sidebar, click **"Subnets"**.
- Click **"Create subnet"**. Select your `Vikas-VPC`.
- **Subnet 1 (Public)**: CIDR `10.0.1.0/24`. This is for web servers.
- **Subnet 2 (Private)**: CIDR `10.0.2.0/24`. This is for databases.

### Step 4: Internet Gateway (The Gate)
- On the left, click **"Internet Gateways"**.
- Click **"Create internet gateway"** and name it `Vikas-IGW`.
- Select it and click **"Actions" -> "Attach to VPC"**. Pick your `Vikas-VPC`.

### Step 5: Route Table (The Signal)
- A Route Table tells data where to go.
- Click **"Route Tables"** -> Select the one for your VPC.
- Click **"Routes" -> "Edit routes"**.
- Add a route: `0.0.0.0/0` (The Internet) -> Target: `Internet Gateway` (Pick your `Vikas-IGW`).

---

## 🧱 3. Security (SG vs NACL)
- **Security Groups**: Firewall for your computer (Stateful).
- **Network ACL**: Firewall for the entire subnet (Stateless).

## 🛠️ 4. CLI Check
```bash
aws ec2 describe-vpcs # Shows Step 2
```
