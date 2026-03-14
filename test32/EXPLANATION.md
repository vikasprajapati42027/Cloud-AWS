# Test 32: AWS EKS (Managed Kubernetes)

## ☸️ 1. What is EKS? (Simple Explanation)
Kubernetes is a very powerful (but complex) tool to manage thousands of containers. EKS is the **Managed version**. AWS handles the "Master Node" (the brain), so you only worry about the "Worker Nodes" (where the code runs).

---

## 🖱️ 2. Beginner's Step-by-Step Console Guide
Setting up a cluster:

### Step 1: Navigate
- Search for **"EKS"** in the AWS Console.

### Step 2: Create Cluster
- Click **"Add cluster" -> "Create"**.
- **Name**: `Vikas-K8s`.

### Step 3: Cluster Service Role
- EKS needs permission to talk to other AWS services. Select the **IAM Role** you created for it.

### Step 4: Connecting with `kubectl`
- Once created, you use a tool on your laptop called `kubectl` to talk to EKS.
- Run: `aws eks update-kubeconfig --name Vikas-K8s`.
- Now you can run `kubectl get nodes` to see your servers in the cloud!

---

## 🛠️ 3. CLI Check
```bash
aws eks list-clusters
```
