# ERD - IT Support Ticketing System

```
users (username PK, password, enabled)
   |
   | 1---1 (username matched logically, not a DB FK)
   v
employees (id PK, name, employee_number UNIQUE, email UNIQUE, department, active, username)
   |
   | 1---N
   v
tickets (id PK, title, description, status, priority, created_at,
         employee_id FK -> employees.id,
         category_id FK -> ticket_categories.id)
   |
   | 1---N
   v
ticket_comments (id PK, text, created_at, author_name, ticket_id FK -> tickets.id)

ticket_categories (id PK, name UNIQUE, description)
   ^
   | 1---N
   (tickets.category_id)

authorities (id PK, username, authority)   -- role table used by Spring Security JdbcUserDetailsManager
```

## Relationships
- **employees (1) -> tickets (N)**: an employee can open many tickets.
- **ticket_categories (1) -> tickets (N)**: a category groups many tickets.
- **tickets (1) -> ticket_comments (N)**: a ticket can have many comments.
- **users (1) -> authorities (N)**: a security user can have one or more roles (ADMIN, SUPPORT_AGENT, EMPLOYEE).
- **employees.username** logically links a business employee record to its login account in `users`,
  which is how the "employee can view only personal tickets" rule is enforced.

## Notes
- `employees.employee_number` and `employees.email` are UNIQUE (business rule).
- `ticket_categories.name` is UNIQUE (business rule enforced additionally in the service layer).
- `tickets.status` and `tickets.priority` are stored as native enums (`TicketStatus`, `TicketPriority`),
  which guarantees only accepted values can be persisted.
