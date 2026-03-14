# Test 29: AWS Step Functions (Orchestration)

## 🪜 1. What is Step Functions? (Simple Explanation)
It is the **"Master Script"** for your Lambdas. 
- **Example**: 
  - Step 1: Run Lambda A (Check credit card).
  - IF card is valid -> Step 2: Run Lambda B (Ship product).
  - IF card is denied -> Step 3: Run Lambda C (Send email).
Step Functions manages the "Wait" and the "If/Else" logic between these steps.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Designing a workflow:

### Step 1: Navigate
- Search for **"Step Functions"** in the AWS Console.

### Step 2: Create State Machine
- Click **"Create state machine"**.
- Choose **"Design your workflow visually"**.

### Step 3: Drag and Drop
- Drag a **"Lambda Invoke"** brick onto the screen.
- Drag a **"Choice"** brick (for If/Else logic).
- Connect the arrows.

### Step 4: Run it
- Click **"Start execution"**.
- You will watch a "Live Map" turn green as each step finishes. If a step turns red, it will show you the exact error from the Lambda!

---

## 🛠️ 3. CLI Check
```bash
aws stepfunctions list-state-machines
```
