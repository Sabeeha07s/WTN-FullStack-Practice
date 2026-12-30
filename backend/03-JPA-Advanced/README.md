# 03-JPA-Advanced
Pagination, sorting, JPQL, one-to-one Address, one-to-many Department/Student, many-to-many Course.

Runnable cumulative source: [student-management](../student-management/). Follow its README and use its Postman collection.

## Demonstration
GET /students/page?page=0&size=2&sort=studentName; GET /students/page?sort=marks; GET /students/top?min=60. POST /departments with {"name":"CSE"}; POST /courses with {"title":"Java"}; POST /students with the usual fields and address: {"city":"Vijayawada","street":"Main Road"}, departmentEntity: {"id":1}, courses: [{"id":1}]. Use IDs returned by POST. Check entity annotations and JPQL in StudentRepository.
