# Wipro TalentNext — Full Stack Lab Practice
32 day-wise topic groups (13 backend, 9 React, 10 TypeScript/Angular), based on the supplied HANDS-ON LAB EXERCISES document. The numbering here is consecutive, not an assertion about the official day schedule. The capstone is delivered as a separate repository.
## Run guide
- Java 17+, Maven 3.9+, Node 20/22 LTS, npm; Docker Compose for MySQL/Kafka.
- Backend lab 01: [standalone Spring REST application](backend/01-Spring-REST/).
- Backend labs 02–07: [cumulative Student Management Maven project](backend/student-management/). Separate day folders contain each lab's focused instructions, using this common source rather than duplicating it.
- Backend labs 08–13: [microservices mini-project](backend/microservices/). Each service is an independent Maven project; individual lab folders point to the relevant source and demonstration.
- React labs 14–22: [React workspace](react-labs/), each lab in its own source directory and route.
- Angular labs 23–32: [Angular workspace](angular-labs/), each lab in its own source directory and route.
- For frontend CRUD exercises, start the cumulative monolith on port 8080 first. Both frontends use real REST APIs; they do not silently substitute mock data.
- See [coverage](COVERAGE.md), [validation](VALIDATION.md) and [screenshots](screenshots/README.md).
## GitHub
Extract the ZIP, create a repository and upload the contents of this folder, including hidden configuration files. Do not upload node_modules, target or secrets. GitHub Actions build the projects when pushed. GitHub upload is not part of this package.
