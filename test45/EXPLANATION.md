# Test 45: AWS Service Catalog (Corporate Store)

## 🛒 1. What is Service Catalog? (Simple Explanation)
If you are a manager, you don't want your junior developers creating 100 expensive servers. You create a **"Menu"** of approved servers (e.g., "Standard Dev Server - t2.micro"). The dev goes to the menu, clicks "Order," and AWS builds exactly what you approved.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Creating a menu item:

### Step 1: Navigate
- Search for **"Service Catalog"** in the AWS Console.

### Step 2: Create Portfolio
- A Portfolio is a "Department." Name it `Developer-Tools`.

### Step 3: Add Product
- Add a product using a **CloudFormation Template** (from Test 10).

### Step 4: Constraints
- You can set a rule: "No one can use more than $10/month on this product."

### Step 5: User Launch
- Give your developers access to this portfolio. They can now launch complex infrastructure with **one click** without knowing anything about VPCs or Subnets!

---

## 🛠️ 3. CLI Check
```bash
aws servicecatalog list-portfolios
```
