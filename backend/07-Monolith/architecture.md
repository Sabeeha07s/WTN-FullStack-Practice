# Architecture
```mermaid
flowchart TD
  Client --> Boot[Single Spring Boot application]
  Boot --> Student
  Boot --> Course
  Boot --> Marks
  Boot --> Department
  Marks --> Student
  Marks --> Course
  Student --> Department
  Student --> DB[(Shared database)]
  Course --> DB
  Marks --> DB
  Department --> DB
```
A monolith deploys and scales as one application. Microservices are independently deployable and own data; remote calls introduce network failures and consistency challenges.
