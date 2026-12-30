# 12-Kafka
student-events topic producer and consumer in Marks Service.

Executable source and run instructions: [microservices](../microservices/README.md).

## Demonstration
Start Kafka via compose.yaml, create a student using POST /api/students; student-service publishes student-events and marks-service logs receipt. Inspect broker using docker compose logs kafka and marks-service terminal logs.
