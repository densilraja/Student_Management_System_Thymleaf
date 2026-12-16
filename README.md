# Student Management System (Spring Boot + Thymeleaf)

A small server-rendered web app to register students and list them, built with Spring Boot,
Spring Data JPA, Thymeleaf and MySQL. It shows the basic MVC flow: a form bound to a JPA
entity, a service layer, and a table rendered from the database.

<!-- TODO(Densil): add a screenshot of the registration form and the student list. -->

## Tech stack

| Layer | Technology |
| --- | --- |
| Language | Java 21 |
| Framework | Spring Boot 4.1 (Web MVC, Data JPA, DevTools) |
| Views | Thymeleaf |
| Database | MySQL |
| Build | Maven (wrapper included) |
| Other | Lombok |

## Features

- Registration form for a student: name, college, age and CGPA
- Saves the student to MySQL through Spring Data JPA
- Page that lists every saved student in a table
- Table created automatically by Hibernate (`ddl-auto=update`)

## Routes

| Method and path | What it does |
| --- | --- |
| `GET /` | Registration form |
| `POST /save` | Save the student and show a confirmation page |
| `GET /fetch` | Table of all students |

## Project structure

```
src/main/java/com/jsp/Thymleaf_Demo
├── ThymleafDemoApplication.java     # entry point
├── cotroller/StudentController.java # routes above
├── entity/Student.java              # JPA entity: id, name, clg, age, cgpa
├── repository/StudentRepo.java      # Spring Data JPA repository
└── service/StudentService.java      # insert and fetch
src/main/resources
├── application.properties
└── templates
    ├── register.html
    ├── success.html
    └── fetch.html
```

## Run locally

Requirements: JDK 21 and a MySQL server with a database named `students`.

```bash
git clone https://github.com/densilraja/Student_Management_System_Thymleaf.git
cd Student_Management_System_Thymleaf

mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS students;"

export DB_URL="jdbc:mysql://localhost:3306/students"   # optional, this is the default
export DB_USERNAME="root"                              # optional, this is the default
export DB_PASSWORD="<your-password>"

./mvnw spring-boot:run
```

Open http://localhost:8080 to register a student and http://localhost:8080/fetch to see the list.

## Ideas for next steps

- Validate the form (for example CGPA between 0 and 10) with Bean Validation
- Add edit and delete
- Add tests for the controller and service
