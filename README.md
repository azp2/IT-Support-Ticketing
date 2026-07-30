# IT Support Ticketing System

## 1. Project Overview
A backend system for an internal IT team to manage support tickets, categories, and employees. 
Implemented as an Individual Spring Boot Application for the COOP Backend Final Project.

## 2. Technology Stack
* **Java Version:** 17
* **Framework:** Spring Boot 3
* **Database:** MySQL
* **Security:** Spring Security (BCrypt, Database-backed roles)
* **Frontend:** Spring MVC with Thymeleaf
* **Tools:** Maven, Git, Podman CLI, Postman, Swagger/OpenAPI

## 3. Architecture & Entities
The project follows a layered architecture (Controller, Service, Repository, Entity) using Constructor Injection.
* **Entities:** employees, ticket_categories, tickets, ticket_comments, users, authorities.
* **Roles:** EMPLOYEE, SUPPORT_AGENT, ADMIN.

## 4. Setup & Local Run
1. Configure `application.properties` with database credentials.
2. Build the project: `./mvnw clean install`
3. Run locally: `./mvnw spring-boot:run`

## 5. Podman Execution
To run the application and MySQL in Podman containers on the same network:
1. Create network: `podman network create ticket-net`
2. Run MySQL: `podman run --name mysql-db --network ticket-net -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=ticketing_db -d mysql:8`
3. Build App Image: `podman build -t ticketing-app .`
4. Run App: `podman run --name ticketing-backend --network ticket-net -p 8081:8081 -e DB_URL=jdbc:mysql://mysql-db:3306/ticketing_db ticketing-app`

## 6. API Documentation & Testing
* **Swagger UI:** `http://localhost:8081/swagger-ui.html`
* **Actuator (Health/Info):** `http://localhost:8081/actuator`
* **Postman Collection:** `docs/IT-Support-Ticketing.postman_collection.json`
* **Demo Users:** 
  * Username: `admin_user` | Password: `password` | Role: ADMIN
  * Username: `agent_ali` | Password: `password` | Role: SUPPORT_AGENT (linked to employee EMP-1003)
  * Username: `emp_khalid` | Password: `password` | Role: EMPLOYEE (linked to employee EMP-1001)
  * Username: `emp_sara` | Password: `password` | Role: EMPLOYEE (linked to employee EMP-1002)

Sample business data (3 employees, 3 categories, 3 tickets, 1 comment) is seeded automatically on first run
via `DataInitializer` so the main flow can be demonstrated immediately.

## 7. Business Rules (enforced in the service layer)
* Employee number and email are unique (`EmployeeServiceImpl`), and employee number must follow the
  `EMP-XXX` pattern, enforced by a custom `Validator` (`EmployeeValidator`) registered via `@InitBinder`.
* Title and description are required on tickets (Bean Validation `@NotBlank`).
* Priority and status only accept defined enum values (`TicketPriority`, `TicketStatus`).
* **An employee can only view their own tickets.** `GET /api/tickets` and `GET /api/tickets/{id}` are
  filtered/verified against the logged-in user for the `EMPLOYEE` role (`ADMIN`/`SUPPORT_AGENT` see everything).
  A dedicated `GET /api/tickets/my` endpoint returns the current user's tickets directly.
* Ticket category names must be unique (checked in `TicketCategoryServiceImpl`, not only via the DB constraint).
* An inactive employee cannot open a new ticket.
* Ticket update/status-change/delete are restricted to `ADMIN`/`SUPPORT_AGENT` (`@PreAuthorize`).
* Employee management (`/api/employees/**`) is restricted to `ADMIN`/`SUPPORT_AGENT`.

## 8. Notification Service (Spring Core: interface + 2 implementations)
`NotificationService` has two implementations demonstrating `@Primary` and `@Qualifier`:
* `EmailNotificationService` — `@Primary`, injected by default (used by `TicketServiceImpl` on ticket creation).
* `SmsNotificationService` — bean name `smsNotification`, injected via `@Qualifier("smsNotification")`
  (used by `TicketCommentServiceImpl` on new comments).

## 9. Database Files
* ERD: `docs/ERD.md`
* Schema: `docs/schema.sql`
* Sample data / CRUD / JOIN / aggregate / VIEW queries: `docs/queries.sql`

## 10. Notes on fixes applied during review
* `/api/employees/**` is now explicitly role-protected (previously fell through to any authenticated user).
* `@EnableMethodSecurity` added so the existing `@PreAuthorize` on `SummaryController` actually takes effect.
* Services now throw `ResourceNotFoundException` (→ HTTP 404) instead of a generic `RuntimeException` (→ 400)
  when a record is missing.
* The Thymeleaf "Add Ticket" form now submits to a real `POST /ui/tickets/new` handler and creates the ticket.
* `Dockerfile` EXPOSE and `docker-compose.yml` default variable syntax fixed to match `server.port=8081`.
