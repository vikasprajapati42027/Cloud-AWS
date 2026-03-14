# Test 4: AWS Lambda (Serverless Computing)

## ⚡ 1. What is Lambda? (Simple Explanation)
Lambda is **"Code as a Service."** Imagine writing a Java function and just uploading it. You don't care about the computer, the RAM, or the OS. AWS handles everything. You only pay when someone actually calls your function.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Create your first "Hello World" function:

### Step 1: Navigate to Lambda
- Search for **"Lambda"** in the AWS Console and click it.

### Step 2: Create Function
- Click the orange **"Create function"** button.
- Select **"Author from scratch"**.
- **Function name**: `VikasHelloLambda`.
- **Runtime**: Select **"Java 21"** or **"Python 3.12"** (Python is easier for beginners).

### Step 3: Permissions
- Leave everything as default. AWS will create a basic "Role" so the Lambda can write logs.

### Step 4: Write Code
- After creation, scroll down to the **"Code"** tab.
- If using Python, you'll see a simple `return "Hello from Lambda!"`.
- Click **"Deploy"** to save your changes.

### Step 5: Test it!
- Click the **"Test"** button.
- Give the test a name like `MyFirstTest`.
- Click **"Save"** and then **"Test"** again.
- You will see the response in a green box!

---

## 🏗️ 3. The "Event" Logic
Lambda doesn't run by itself; it needs a **Trigger**.
- **Example**: "Every time someone uploads a file to S3, call my Lambda function to send an email."

## 💻 4. CLI Check
```bash
aws lambda list-functions # Shows Step 2
```

## ❄️ 5. Beginner Warning: The "Cold Start"
If you don't use your Lambda for 1 hour, AWS "turns off" the computer. The next person who calls it will wait 1-2 seconds for it to "Wake up." This is why for Java, we sometimes use "Provisioned Concurrency" to keep it warm.
