# Test 1: AWS EC2 (Elastic Compute Cloud)

## ☁️ 1. What is EC2? (Simple Explanation)
Imagine you want a powerful computer to run your Java app, but you don't want to buy a physical laptop. EC2 is a **Virtual Computer** that lives in Amazon's data center. You can rent it for 1 hour or 1 year.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
If you are new, follow these exact steps to create your first server:

### Step 1: Login
- Go to [https://aws.amazon.com/console/](https://aws.amazon.com/console/) and click **"Sign In"**.

### Step 2: Navigate
- In the search bar at the top, type **"EC2"** and click on the first result.

### Step 3: Launch Instance
- Look for the big orange button that says **"Launch Instance"** and click it.

### Step 4: Name and OS (AMI)
- **Name**: Give it a name like `Vikas-Development-Server`.
- **Application and OS**: Select **"Amazon Linux"**. This is the standard template (image) that has the OS ready.

### Step 5: Instance Type (Hardware)
- Select **`t2.micro`**. 
- *Why?* Because this is **Free Tier eligible**. It means you won't be charged for your first 750 hours!

### Step 6: Key Pair (Login Password)
- Click **"Create new key pair"**.
- Name it `my-key`.
- **Download the file!** This is the only way to log into your server later. If you lose this, you can't get in.

### Step 7: Network & Security (Firewall)
- Ensure **"Allow SSH traffic from Anyware"** is checked. This allows you to connect from your terminal.
- Check **"Allow HTTP traffic"** if you are running a website.

### Step 8: Final Click
- Click the orange **"Launch Instance"** button at the bottom right. 
- Wait 1 minute, and your server is live!

---

## 💻 3. CLI Walkthrough (For Automation)
Once you are comfortable with the mouse, you can do the same thing with code:

```bash
aws ec2 run-instances \
    --image-id ami-xxxx \      # This is Step 4 (The Linux OS)
    --count 1 \                # How many computers?
    --instance-type t2.micro \ # This is Step 5 (The Hardware)
    --key-name my-key \        # This is Step 6 (The Login file)
    --security-group-ids sg-x  # This is Step 7 (The Firewall)
```

## ⚠️ 4. Beginner Warning: DON'T FORGET!
When you are done practicing, **Terminate (Delete)** the instance. If you leave it running for months, you might accidentally leave the free tier range and get a bill. 
- **Action**: Select your instance > Instance State > **Terminate Instance**.
