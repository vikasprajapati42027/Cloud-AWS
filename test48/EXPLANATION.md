# Test 48: AWS Tag Editor (Bulk Tagging)

## 🏷️ 1. What is Tag Editor? (Simple Explanation)
A **Tag** is like a sticky note you put on a server (e.g., `CostCenter: Marketing`). If you forgot to put tags on 500 servers, it would take days to do it manually. Tag Editor lets you search for everything and add a tag to all of them in **one second**.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Bulk tagging:

### Step 1: Navigate
- Search for **"Tag Editor"** in the AWS Console.

### Step 2: Search Resources
- Find all **"EC2 Instances"** in **"All regions"**.

### Step 3: Select All
- Check the box at the top to select all your servers.

### Step 4: Manage Tags
- Click **"Manage tags of selected resources"**.
- Add Tag: `Owner` = `Vikas`.
- Click **"Apply changes"**. Done!

---

## 🛠️ 3. CLI Check
```bash
aws resourcegroupstaggingapi get-resources
```
