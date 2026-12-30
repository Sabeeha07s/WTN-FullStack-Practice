# 11-Resilience4J
CourseLookup and fallback, circuit-breaker actuator demonstration.

Executable source and run instructions: [microservices](../microservices/README.md).

## Demonstration
Stop Course Service; call GET /api/students/courses several times; inspect /actuator/circuitbreakers. Wait 10s, restart Course Service, call again. Failure threshold 50%, minimum 2 calls, window 4; fallback returns available=false.
