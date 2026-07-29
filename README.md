\# IT Support Ticketing System



\## 1. Project Overview

A backend system for an internal IT team to manage support tickets, categories, and employees. 

Implemented as an Individual Spring Boot Application for the COOP Backend Final Project.



\## 2. Technology Stack

\* \*\*Java Version:\*\* 17

\* \*\*Framework:\*\* Spring Boot 3

\* \*\*Database:\*\* MySQL

\* \*\*Security:\*\* Spring Security (BCrypt, Database-backed roles)

\* \*\*Frontend:\*\* Spring MVC with Thymeleaf

\* \*\*Tools:\*\* Maven, Git, Podman CLI, Postman, Swagger/OpenAPI



\## 3. Architecture \& Entities

The project follows a layered architecture (Controller, Service, Repository, Entity) using Constructor Injection.

\* \*\*Entities:\*\* employees, ticket\_categories, tickets, ticket\_comments, users, authorities.

\* \*\*Roles:\*\* EMPLOYEE, SUPPORT\_AGENT, ADMIN.



\## 4. Setup \& Local Run

1\. Configure `application.properties` with database credentials.

2\. Build the project: `./mvnw clean install`

3\. Run locally: `./mvnw spring-boot:run`



\## 5. Podman Execution

To run the application and MySQL in Podman containers on the same network:

1\. Create network: `podman network create ticket-net`

2\. Run MySQL: `podman run --name mysql-db --network ticket-net -e MYSQL\_ROOT\_PASSWORD=root -e MYSQL\_DATABASE=ticketing\_db -d mysql:8`

3\. Build App Image: `podman build -t ticketing-app .`

4\. Run App: `podman run --name ticketing-backend --network ticket-net -p 8081:8081 -e DB\_URL=jdbc:mysql://mysql-db:3306/ticketing\_db ticketing-app`



\## 6. API Documentation \& Testing

\* \*\*Swagger UI:\*\* `http://localhost:8081/swagger-ui.html`

\* \*\*Actuator (Health/Info):\*\* `http://localhost:8081/actuator`

\* \*\*Demo Users:\*\* 

&#x20; \* Username: `admin\_user` | Password: `password` | Role: ADMIN

&#x20; \* Username: `agent\_ali` | Password: `password` | Role: SUPPORT\_AGENT

&#x20; \* Username: `emp\_khalid` | Password: `password` | Role: EMPLOYEE

