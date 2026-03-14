# Test 10: AWS CloudFormation (Infrastructure as Code)

## 📜 1. What is CloudFormation? (Simple Explanation)
Instead of clicking 100 buttons in the AWS Console to set up 10 servers, you write a **Recipe (YAML file)**. You give this recipe to AWS, and it builds everything for you automatically.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Deploying a pre-made stack:

### Step 1: Navigate
- Search for **"CloudFormation"** in the AWS Console.

### Step 2: Create Stack
- Click **"Create stack" -> "With new resources"**.

### Step 3: Template
- Select **"Template is ready"**.
- Upload your `recipe.yaml` file (or use a Sample template from AWS).

### Step 4: Stack Details
- **Stack name**: `Vikas-Production-Infra`.
- AWS will ask you questions defined in the file (like "How many servers do you want?").

### Step 5: Create
- Click **"Submit"**.
- You will see a list of "Events." You can watch AWS create the VPC, the EC2, and the DB for you while you drink coffee.

---

## 🛠️ 3. CLI Check
```bash
aws cloudformation create-stack --stack-name prod --template-body file://template.yaml
```
