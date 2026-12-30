# 04-Exception-Handling
Custom exceptions, ControllerAdvice, bean validation.

Runnable cumulative source: [student-management](../student-management/). Follow its README and use its Postman collection.

## Demonstration
POST valid input, then repeat email for 409, GET missing ID for 404, submit marks 101 or invalid email for 400. StudentService throws InvalidMarksException on invalid service input; @Valid handles invalid HTTP payloads first.
