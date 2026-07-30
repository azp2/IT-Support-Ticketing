# IT Support Ticketing System - COOP Backend Final Project

## 1. Project Overview & Business Scenario
This project is a backend **IT Support Ticketing System** designed for an internal IT team. It allows employees to create and track support tickets while enabling IT support staff to manage ticket categories, assign tickets, and add comments to resolve issues. Implemented as an Individual Spring Boot Application for the COOP Backend Final Project.

## 2. Technology Stack
- **Java Version:** Java 17
- **Framework:** Spring Boot 3.x
- **Database:** MySQL
- **Security:** Spring Security (Basic Authentication, BCrypt, Database-backed roles)
- **Web/UI:** Spring MVC with Thymeleaf
- **Tools:** Maven, Git, Podman CLI, Postman, Swagger/OpenAPI

## 3. Architecture & Entities
The project follows a standard layered architecture (Controller, Service, Repository, Entity) using Constructor Injection for dependency management.

- **Entities:** `employees`, `ticket_categories`, `tickets`, `ticket_comments`, `users`, `authorities`.
- **Roles:** `EMPLOYEE`, `SUPPORT_AGENT`, `ADMIN`.

### Dependency Injection & Spring Core
The `NotificationService` utilizes an interface with two implementations to demonstrate `@Primary` and `@Qualifier`:
- `EmailNotificationService`: Annotated with `@Primary`, injected by default (used by `TicketServiceImpl` on ticket creation).
- `SmsNotificationService`: Bean named `smsNotification`, injected via `@Qualifier("smsNotification")` (used by `TicketCommentServiceImpl` on new comments).

## 4. Setup & Local Execution
1. Configure `application.properties` with database credentials and the custom `@Value` property.
2. **Build the project:**
   ```bash
   ./mvnw clean install
   ```
3. **Run locally:**
   ```bash
   ./mvnw spring-boot:run
   ```

## 5. Podman CLI Execution
To run the application and MySQL in Podman containers on the same network:

**1. Create network:**
```bash
podman network create ticket-net
```

**2. Run MySQL:**
```bash
podman run --name mysql-db --network ticket-net -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=ticketing_db -d mysql:8.0
```

**3. Build App Image:**
```bash
podman build -t ticketing-app .
```

**4. Run App:**
```bash
podman run --name ticketing-backend --network ticket-net -p 8081:8081 -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql-db:3306/ticketing_db -e SPRING_DATASOURCE_USERNAME=root -e SPRING_DATASOURCE_PASSWORD=root -d ticketing-app
```

## 6. API Documentation, UI & Testing URLs
- **Swagger UI:** http://localhost:8081/swagger-ui/index.html
- **Thymeleaf UI (List):** http://localhost:8081/ui/tickets
- **Thymeleaf UI (Add Form):** http://localhost:8081/ui/tickets/new
- **Actuator (Health/Info):** http://localhost:8081/actuator
- **Postman Collection:** Located in `docs/IT-Support-Ticketing.postman_collection.json` (Covers GET, POST, PUT, PATCH, DELETE, 404, and 403 responses).

## 7. Security & Demo Users
The application is secured using Spring Security with BCrypt password encoding. Sample data is seeded automatically on the first run via `DataInitializer`.

| Username | Password | Role | Notes |
|---|---|---|---|
| `admin_user` | `password` | ADMIN | Full access |
| `agent_ali` | `password` | SUPPORT_AGENT | Linked to employee EMP-1003 |
| `emp_khalid` | `password` | EMPLOYEE | Linked to employee EMP-1001 |
| `emp_sara` | `password` | EMPLOYEE | Linked to employee EMP-1002 |

## 8. Business Rules (Enforced in Service Layer)
- **Unique Constraints:** Employee number and email are unique (`EmployeeServiceImpl`). Ticket category names must also be unique (`TicketCategoryServiceImpl`).
- **Validation:** Employee number must follow the `EMP-XXX` pattern, enforced by a custom `Validator` (`EmployeeValidator`) registered via `@InitBinder`. Title and description are required on tickets (`@NotBlank`).
- **Data Integrity:** Priority and status only accept defined enum values (`TicketPriority`, `TicketStatus`). An inactive employee cannot open a new ticket.
- **Access Control:** An employee can only view their own tickets. `GET /api/tickets` and `GET /api/tickets/{id}` are filtered against the logged-in user for the `EMPLOYEE` role. A dedicated `GET /api/tickets/my` endpoint returns the current user's tickets directly. Ticket updates, status changes, deletions, and Employee management are restricted to `ADMIN` / `SUPPORT_AGENT` (`@PreAuthorize`).

## 9. Database Files
All required SQL files are located in the `docs/` folder:
- **ERD:** `docs/ERD.md` (or `.png`)
- **Schema:** `docs/schema.sql`
- **Queries:** `docs/queries.sql` (Contains sample data, CRUD examples, JOIN queries, an aggregate query, and one VIEW).

## 10. Conceptual Review & Applied Fixes
- **Git:** Developed using a feature branch, merged into main with meaningful commits and a proper `.gitignore`.
- **Security/MVC:** `/api/employees/**` is now explicitly role-protected. `@EnableMethodSecurity` was added to ensure `@PreAuthorize` functions correctly on controllers. The Thymeleaf "Add Ticket" form successfully submits to a `POST /ui/tickets/new` handler.
- **Validation/Errors:** Services throw a custom `ResourceNotFoundException` (mapped to HTTP 404 via `@ControllerAdvice`) instead of a generic `RuntimeException` when a record is missing.
- **Containers:** `Dockerfile` `EXPOSE` and `docker-compose.yml` default variable syntax were fixed to match `server.port=8081`. The Spring Boot application and MySQL successfully run in separate Podman containers on the same network.
