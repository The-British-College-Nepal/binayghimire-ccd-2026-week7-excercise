# ☕ CCD Week 7 Interactive Lab: Java Spring Boot REST Service on AWS Elastic Beanstalk
**Cloud Computing Development (CRN 17561) · Level 6**  
**The British College Nepal (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [██████░░░░░░░░░░░░] Step 1 of 3 (In Progress)
```

---

> [!IMPORTANT]
> ### 🏷️ Repository Creation & Naming Convention
> 1. Click **"Use this template"** ➡️ **"Create a new repository"** at the top right.
> 2. **Owner:** **`The-British-College-Nepal`** (or your own GitHub account).
> 3. **Repository Name:**
>    ```text
>    <your-name>-ccd-2026-week7-exercise
>    ```
> 4. **Visibility:** **Public** → click **"Create repository"**, then clone:
>    ```bash
>    git clone https://github.com/The-British-College-Nepal/<your-name>-ccd-2026-week7-exercise.git
>    cd <your-name>-ccd-2026-week7-exercise
>    ```

---

## 🎯 Lab Overview
In this cross-platform Java PaaS lab (**works in VS Code, IntelliJ, or Terminal on Mac/Windows/Linux**), you will explore a Spring Boot RESTful web service, fix its error handling, run a Java 21 `HttpClient`, and deploy the JAR to **AWS Elastic Beanstalk (Corretto 21)**.

---

## 📝 Step 1: Explore Spring Boot & Add Health / Info Endpoints

Open [`CalculatorApplication.java`](calculator-webservice/src/main/java/com/ccd/calculator/CalculatorApplication.java), [`CalculatorService.java`](calculator-webservice/src/main/java/com/ccd/calculator/CalculatorService.java), and [`CalculatorController.java`](calculator-webservice/src/main/java/com/ccd/calculator/CalculatorController.java).

### Your Step 1 Tasks:
1. Run `./start_exercise.sh` (or create branch `feature/step1-explore-spring`).
2. In [`CalculatorController.java`](calculator-webservice/src/main/java/com/ccd/calculator/CalculatorController.java), implement the two `// TODO (Step 1)` endpoints:
   * `@GetMapping("/")` returning HTTP 200 JSON:
     ```java
     @GetMapping("/")
     public Map<String, String> health() {
         return Map.of("status", "ok", "service", "ccd-week7-calculator");
     }
     ```
   * `@GetMapping("/api/info")` returning HTTP 200 JSON:
     ```java
     @GetMapping("/api/info")
     public Map<String, String> info() {
         return Map.of("service", "calculator-webservice", "student", "Your Real Name");
     }
     ```
3. **Run Step 1 tests locally:**
   ```bash
   mvn -f calculator-webservice/pom.xml test -Dtest=Step1ExploreServiceTest
   ```
4. **Commit, Merge to `main` & Push:**
   ```bash
   git add calculator-webservice/src/main/java/com/ccd/calculator/CalculatorController.java
   git commit -m "feat(step1): add AWS EB health check and /api/info endpoints"
   git checkout main
   git merge feature/step1-explore-spring
   git push origin main
   ```
5. Check GitHub **Actions**. When green, run `git pull origin main` to unlock **Step 2**!
