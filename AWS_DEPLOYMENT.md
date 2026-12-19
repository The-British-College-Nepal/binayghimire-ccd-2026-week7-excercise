# Week 7 AWS Elastic Beanstalk Deployment Evidence

Fill out every field below after deploying `calculator-webservice` (`target/calculator-webservice-1.0.0.jar`) to **AWS Elastic Beanstalk (Corretto 21 on Amazon Linux 2023)** and terminating the environment.

- **Student Name:** Binay Ghimire
- **Student ID:** c7576087
- **AWS Region:** ap-southeast-2
- **Elastic Beanstalk URL:** http://binay-java-week7.eba-uphzbr5g.ap-southeast-2.elasticbeanstalk.com
- **Info Endpoint Tested (`/api/info`):** http://binay-java-week7.eba-uphzbr5g.ap-southeast-2.elasticbeanstalk.com/api/info
- **Cleanup Confirmed (EB Environment Terminated):** Yes

## Deployment summary

- Application: `java-calc-week7`, environment: `binay-java-week7` (SingleInstance, `t3.micro`)
- Platform: `64bit Amazon Linux 2023 v4.14.8 running Corretto 21` (Java SE platform, so the executable Spring Boot JAR runs directly)
- Package: `calculator-webservice/target/calculator-webservice-1.0.0.jar` built with `mvn clean package`
- Health reached **Ready / Green**, `/` and `/api/info` returned HTTP 200, then the environment was terminated, the application deleted, and the S3 bundle removed

## Reflection & Observations

1. **Why `server.port=${PORT:5000}`:** AWS Elastic Beanstalk (Java SE / Corretto 21) runs the JAR and tells the application which port to listen on through the `PORT` environment variable (5000 by default for this platform). Writing `server.port=${PORT:5000}` means Spring Boot binds to whatever port Elastic Beanstalk expects, so the platform proxy can forward HTTP requests and health checks to the app; if the app listened on a different port, the environment would never become healthy. The `:5000` fallback keeps the same behaviour when running locally with no `PORT` variable set.
2. **Live `CalculatorClient` output against the AWS URL:** Calling `http://binay-java-week7.eba-uphzbr5g.ap-southeast-2.elasticbeanstalk.com` with a=20, b=4 returned HTTP 200 for all four operations: `ADD -> {"operation":"add","result":24.0,...}`, `SUBTRACT -> 16.0`, `MULTIPLY -> 80.0`, `DIVIDE -> 5.0`. Separately, `GET /api/divide?a=20&b=0` on the live deployment returned HTTP 400 with `{"error":"Cannot divide by zero"}`, and `GET /api/info` returned `{"student":"Binay Ghimire","service":"calculator-webservice"}`.
3. **SOAP/WSDL (Weeks 4 & 6) vs REST/JSON (Week 7):** SOAP exchanges verbose XML envelopes governed by a formal WSDL contract, which usually means generated client stubs, a fixed endpoint such as `/Service1.svc`, and larger payloads for the same four arithmetic results. REST/JSON here exchanges short, readable JSON bodies over plain HTTP with resource URLs (`/api/add?a=20&b=4`), uses HTTP status codes semantically (200 for success, 400 with a JSON error for divide-by-zero), and can be tested with any HTTP client, browser, curl, Postman, or a small hand-written `HttpClient` program as in `CalculatorClient` — no stub generation needed. The trade-off is that REST/JSON has no built-in formal contract like WSDL, so API documentation and versioning discipline matter more.
4. **Issues during `mvn package` / deployment and resolutions:** (a) Maven was not installed on this Mac — installed it with Homebrew (`brew install maven`). (b) The default `java` was version 27 while the project targets Java 21, so I set `JAVA_HOME` to the Homebrew `openjdk@21` installation before building and running anything. (c) Locally, macOS AirPlay Receiver already occupies port 5000, so the first local run failed with "Port 5000 was already in use"; I verified the local smoke test on port 5001 instead — on Elastic Beanstalk (Linux) port 5000 is free and the app's server.port default worked unchanged. (d) The executable Spring Boot JAR must go on the Java SE Corretto 21 platform (not a Tomcat platform, which expects a WAR), and the JAR was dry-run locally before upload; it then deployed cleanly to Ready/Green.
5. **Why terminating preserves Free Tier hours:** Although Elastic Beanstalk itself has no charge, it provisions a real EC2 instance (`t3.micro` here) that is billed per hour while running, even when nobody is using it. Terminating the environment stops that instance (and any load balancer), so test deployments do not quietly consume Free Tier allowance or incur cost, and no unused public endpoint is left exposed. I terminated the environment and deleted the application as soon as the live tests passed.
