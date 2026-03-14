# Test 15: AWS SQS (Simple Queue Service)

## ✉️ 1. What is SQS? (Simple Explanation)
SQS is like a **Buffered Mailbox**. If your "Order Service" creates 1,000 orders but your "Email Service" can only send 1 email per second, the orders will pile up and crash the app. SQS stores the orders in a queue, and the Email service picks them up one-by-one whenever it's ready.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Creating a work queue:

### Step 1: Navigate
- Search for **"SQS"** in the AWS Console.

### Step 2: Create Queue
- Click **"Create queue"**.

### Step 3: Type (Standard vs FIFO)
- **Standard**: Faster, but messages might arrive slightly out of order.
- **FIFO**: First-In-First-Out. Guaranteed order, but a bit slower. (Pick **Standard** for practice).

### Step 4: Visibility Timeout
- Set this to **30 seconds**. 
- *Logic*: When Service A picks up a message, it "Disappears" for 30 seconds so nobody else takes it. If Service A crashes, the message reappears after 30s so someone else can try.

### Step 5: Send a Test Message
- Select your queue -> **"Send and receive messages"**.
- Type "Order #101" and click Send.
- Click **"Poll for messages"** to see it arrived!

---

## 🛠️ 3. CLI Check
```bash
aws sqs send-message --queue-url [url] --message-body "Hello Vikas"
```
