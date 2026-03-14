# Test 16: AWS SNS (Simple Notification Service)

## 🔔 1. What is SNS? (Simple Explanation)
SNS is a **"Post Office"** for your app. It works on a **Pub/Sub** (Publisher/Subscriber) model. 
- **Publisher**: Your app says, "A new order happened!"
- **Subscribers**: SNS instantly tells the Email service, the SMS service, and the Slack channel all at once.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Sending an email blast:

### Step 1: Navigate
- Search for **"SNS"** in the AWS Console.

### Step 2: Create Topic
- Click **"Topics" -> "Create topic"**.
- Select **"Standard"**.
- Name: `Order-Alerts`.

### Step 3: Create Subscription (Who gets the news?)
- Click on your new topic -> **"Create subscription"**.
- **Protocol**: Select **"Email"**.
- **Endpoint**: Type your personal email address.

### Step 4: Confirm Email (CRITICAL!)
- Check your inbox. You will see an email from AWS. Click **"Confirm Subscription"**. SNS will not send you anything until you click this!

### Step 5: Publish Message (The Test)
- Click **"Publish message"**.
- **Subject**: "System Alert".
- **Message**: "Vikas, the system is working perfectly."
- Click Publish. You will get the email instantly!

---

## 🛠️ 3. CLI Check
```bash
aws sns publish --topic-arn [arn] --message "Broadcast Test"
```
