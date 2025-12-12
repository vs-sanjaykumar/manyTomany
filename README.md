# Student-Course JPA Many-to-Many Example

This is a minimal Spring Boot project demonstrating a Many-to-Many relationship between `Student` and `Course`.

## Run
- Java 17 and Maven required.
- From project root:
  ```
  mvn spring-boot:run
  ```
- H2 Console: http://localhost:8080/h2-console  (JDBC URL: jdbc:h2:mem:studentcoursedb)

## Endpoints
- POST /students  (create student; include `courses` array to create new courses together)
- GET  /students
- GET  /students/{id}
- POST /students/{studentId}/assign/{courseId}
- PUT  /students/{id}
- DELETE /students/{id}

- POST /courses
- GET  /courses
- GET  /courses/{id}
- DELETE /courses/{id}

## Example JSON
Create student with new courses:
```json
{
  "name": "Sanjay",
  "courses": [
    { "title": "Java" },
    { "title": "Spring Boot" }
  ]
}
```
