# ☕ CCD Week 7 Interactive Lab: Java Spring Boot REST Service on AWS Elastic Beanstalk
**Cloud Computing Development (CRN 17561) · Level 6**  
**The British College Nepal (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [██████████████████] Step 3 of 3 (Final Step)
```

---

## 🚀 Step 3: Deploy Spring Boot JAR to AWS Elastic Beanstalk (Corretto 21)

### 1. Package the Executable JAR
```bash
mvn -f calculator-webservice/pom.xml clean package
```
Verify the JAR exists at `calculator-webservice/target/calculator-webservice-1.0.0.jar`.

### 2. Deploy in AWS Console
1. Open **AWS Console → Elastic Beanstalk → Create application / environment**.
2. **Environment tier:** `Web server environment` · **Presets:** `Single instance (free tier eligible)`.
3. **Platform:** `Java` → **Platform branch:** `Corretto 21 running on 64bit Amazon Linux 2023`.
4. **Application code:** Select **Upload your code** and upload `calculator-webservice/target/calculator-webservice-1.0.0.jar`.
5. Wait for **Health: Ok**, then open:
   * `http://<your-eb-domain>/`
   * `http://<your-eb-domain>/api/info`
6. Run `java -cp calculator-client/src CalculatorClient` and enter `http://<your-eb-domain>` to test all 4 REST endpoints live on AWS!
7. **Clean up:** In Elastic Beanstalk Console, **Actions → Terminate environment** and delete the application.

### 3. Record Evidence & Push
1. Fill out every `TODO` in [`AWS_DEPLOYMENT.md`](AWS_DEPLOYMENT.md).
2. Commit and push to `main`:
   ```bash
   git add AWS_DEPLOYMENT.md
   git commit -m "docs(step3): add Week 7 AWS Elastic Beanstalk deployment evidence"
   git push origin main
   ```
3. Pull `main` after Actions finishes to unlock your completion badge!
