# 10-Cloud-Gateway
Gateway discovery routes; compare direct ports with 8080.

Executable source and run instructions: [microservices](../microservices/README.md).

## Demonstration
Use GET http://localhost:8080/api/students then GET http://localhost:8081/api/students; repeat for courses/marks. Gateway uses lb:// service names.
