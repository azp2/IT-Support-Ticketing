-- ============================================================
-- IT Support Ticketing System - schema.sql
-- ملاحظة: التطبيق يستخدم spring.jpa.hibernate.ddl-auto=update
-- وهذا الملف يوثّق نفس البنية الناتجة عن الـ Entities لأغراض
-- التسليم والمراجعة (ERD / schema deliverable).
-- ============================================================

CREATE DATABASE IF NOT EXISTS ticketing_db;
USE ticketing_db;

CREATE TABLE IF NOT EXISTS employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    employee_number VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    department VARCHAR(100),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    username VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS ticket_categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    status VARCHAR(20) NOT NULL,
    priority VARCHAR(20) NOT NULL,
    created_at DATETIME,
    employee_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    CONSTRAINT fk_ticket_employee FOREIGN KEY (employee_id) REFERENCES employees(id),
    CONSTRAINT fk_ticket_category FOREIGN KEY (category_id) REFERENCES ticket_categories(id)
);

CREATE TABLE IF NOT EXISTS ticket_comments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    text TEXT NOT NULL,
    created_at DATETIME,
    author_name VARCHAR(100),
    ticket_id BIGINT NOT NULL,
    CONSTRAINT fk_comment_ticket FOREIGN KEY (ticket_id) REFERENCES tickets(id)
);

-- جداول Spring Security (JdbcUserDetailsManager schema الافتراضي)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS authorities (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    authority VARCHAR(50) NOT NULL
);
