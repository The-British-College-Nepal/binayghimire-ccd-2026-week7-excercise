# ☕ CCD Week 7 Interactive Lab: Java Spring Boot REST Service on AWS Elastic Beanstalk
**Cloud Computing Development (CRN 17561) · Level 6**  
**The British College Nepal (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [████████████░░░░░░] Step 2 of 3 (In Progress)
```

---

## 🎉 Step 1 Complete! Now Fix `/api/divide` & Run the Java Client

---

## 📝 Step 2: Handle Divide-by-Zero Gracefully & Test `CalculatorClient`

1. Pull `main` and create your Step 2 branch:
   ```bash
   git pull origin main
   git checkout -b feature/step2-rest-client
   ```
2. Open [`CalculatorController.java`](calculator-webservice/src/main/java/com/ccd/calculator/CalculatorController.java) and update `divide(...)`:
   * If `b == 0`, return `ResponseEntity.badRequest().body(Map.of("error", "Cannot divide by zero"))` instead of letting an unhandled exception return HTTP 500.
3. Run all Spring Boot tests and compile the Java client:
   ```bash
   mvn -f calculator-webservice/pom.xml test
   javac calculator-client/src/CalculatorClient.java
   ```
4. **Live Smoke Test (two terminals):**
   * Terminal 1: `mvn -f calculator-webservice/pom.xml spring-boot:run`
   * Test Postman collection: import `postman/JavaCalculator.postman_collection.json` and run all 4 requests.
   * Terminal 2: `java -cp calculator-client/src CalculatorClient`
5. **Commit, Merge to `main` & Push:**
   ```bash
   git add calculator-webservice/src/main/java/com/ccd/calculator/CalculatorController.java
   git commit -m "fix(step2): return HTTP 400 JSON on divide by zero"
   git checkout main
   git merge feature/step2-rest-client
   git push origin main
   ```
6. Wait for Actions to pass, then run `git pull origin main` to unlock **Step 3 (AWS Elastic Beanstalk)**!
