CREATE DATABASE company_db;
USE company_db;
CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DOUBLE
);
INSERT INTO employees
VALUES (101, 'Shiva', 'Developer', 'IT', 45000);
SELECT * FROM employees
WHERE salary > 30000;
DELETE FROM employees
WHERE employee_id = 105;