# Test 33: AWS Fargate (Serverless Containers)

## ☁️ 1. What is Fargate? (Simple Explanation)
Fargate is the **"I don't care about servers"** version of ECS. 
- **ECS on EC2**: You manage the servers and the containers.
- **ECS on Fargate**: You only give AWS the container. You don't see any servers. You just pay for the RAM/CPU usage of your container.

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Using Fargate:

### Step 1: Navigate to ECS Console.
### Step 2: Create Task Definition.
- Under **Launch Type**, select **"FARGATE"**.

### Step 3: CPU and Memory
- Select exactly what you need (e.g., 0.5 CPU and 1GB RAM). 
- *Why?* Because Fargate charges you per second! Don't select 4 CPUs if you don't need them.

### Step 4: Service Deployment
- When creating the service, ensure **"Fargate"** is the launch type.
- AWS will find a computer for you automatically.

---

## 🛠️ 3. CLI Check
```bash
aws ecs describe-tasks --cluster default ...
```
