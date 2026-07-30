INSERT INTO ticket_categories (id, name, description) VALUES (1, 'Network', 'Issues with internet and local network');
SELECT * FROM tickets WHERE status = 'OPEN';
UPDATE tickets SET priority = 'HIGH' WHERE id = 1;
DELETE FROM ticket_comments WHERE id = 5;

SELECT status, COUNT(*) AS total_tickets
FROM tickets
GROUP BY status;

SELECT t.title, t.priority, t.status, e.name AS employee_name, c.name AS category_name
FROM tickets t
JOIN employees e ON t.employee_id = e.id
JOIN ticket_categories c ON t.category_id = c.id;

SELECT status, COUNT(*) AS total_tickets
FROM tickets
GROUP BY status;

CREATE VIEW active_tickets_view AS
SELECT t.id, t.title, t.priority, e.name AS requested_by
FROM tickets t
JOIN employees e ON t.employee_id = e.id
WHERE t.status IN ('OPEN', 'IN_PROGRESS');

SELECT * FROM active_tickets_view;