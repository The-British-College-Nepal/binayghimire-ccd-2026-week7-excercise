# Week 7 AWS Elastic Beanstalk Deployment Evidence

Fill out every field below after deploying `calculator-webservice` (`target/calculator-webservice-1.0.0.jar`) to **AWS Elastic Beanstalk (Corretto 21 on Amazon Linux 2023)** and terminating the environment.

- **Student Name:** TODO
- **Student ID:** TODO
- **AWS Region:** TODO (e.g., us-east-1)
- **Elastic Beanstalk URL:** TODO (e.g., http://java-calc-12345.us-east-1.elasticbeanstalk.com)
- **Info Endpoint Tested (`/api/info`):** TODO
- **Cleanup Confirmed (EB Environment Terminated):** TODO (Yes/No)

## Reflection & Observations
1. TODO: Why does `application.properties` set `server.port=${PORT:5000}` for AWS Elastic Beanstalk?
2. TODO: Summarize the output when running `CalculatorClient` against your live AWS URL.
3. TODO: Compare SOAP/WSDL (Week 4 & 6) vs. REST/JSON (Week 7) in terms of payload size and client tooling.
4. TODO: Note any issues during `mvn package` or Elastic Beanstalk deployment.
5. TODO: Confirm why terminating unused EB environments preserves Free Tier hours.
