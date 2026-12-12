
# TeamConnect – Student Project Collaboration Platform

## About the Project
TeamConnect is a web-based platform that helps students discover projects, create projects, and join teams for collaborative learning and development.

## Features
- Student Registration
- Secure Login with Password Encryption
- View Available Projects
- Create New Projects
- Join Project Teams
- Prevent Duplicate Team Joining
- Team Member Capacity Validation
- View My Projects
- View Project Details
- Student Profile
- Logout and Session Management

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- Thymeleaf
- HTML
- CSS
- MySQL
- Maven
- BCrypt Password Encryption

## Database
Database Name: `student_collaboration`

Main Tables:
- students
- projects
- team_members

## Application Setup

1. Install Java 21.
2. Install MySQL Server.
3. Create a database named `student_collaboration`.
4. Configure database username and password in `application.properties`.
5. Open the project folder in VS Code.
6. Run the application using:

```bash
.\mvnw.cmd spring-boot:run
```

7. Open the browser:

```text
http://localhost:8081
```

## Project Modules
1. Student Management
2. Project Management
3. Team Formation
4. Student Profile
5. Session Management

## Project Objective
To provide a common platform where students can create projects, find team members, and collaborate on academic and technical projects.

## Developed By
Student Project – TeamConnect
