-- 25. Hospital Doctor and Appointment Management

CREATE DATABASE hospital_appointment_db;
USE hospital_appointment_db;

-- Create doctors table
CREATE TABLE doctors (
    doctor_id INT PRIMARY KEY,
    doctor_name VARCHAR(100),
    specialization VARCHAR(100)
);

-- Create appointments table
CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY,
    doctor_id INT,
    patient_name VARCHAR(100),
    appointment_date DATE,
    consultation_fee DECIMAL(10,2),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
);

-- Insert doctor records
INSERT INTO doctors VALUES
(1, 'Dr. Sharma', 'Cardiology'),
(2, 'Dr. Kumar', 'Neurology'),
(3, 'Dr. Reddy', 'General Medicine'),
(4, 'Dr. Suresh', 'Orthopedics');

-- Insert appointment records
INSERT INTO appointments VALUES
(101, 1, 'Rahul', '2026-01-05', 800),
(102, 1, 'Siva', '2026-01-06', 800),
(103, 2, 'Priya', '2026-01-07', 1000),
(104, 3, 'Anil', '2026-01-08', 500),
(105, 2, 'Sneha', '2026-01-09', 1000);

-- 1. Display doctor names with appointment details
SELECT doctors.doctor_name, appointments.*
FROM doctors
INNER JOIN appointments
ON doctors.doctor_id = appointments.doctor_id;

-- 2. Display appointments for a particular doctor
SELECT * FROM appointments
WHERE doctor_id = 1;

-- 3. Count appointments for each doctor
SELECT doctors.doctor_name, COUNT(appointments.appointment_id) AS total_appointments
FROM doctors
LEFT JOIN appointments
ON doctors.doctor_id = appointments.doctor_id
GROUP BY doctors.doctor_id, doctors.doctor_name;

-- 4. Calculate total consultation fees collected by each doctor
SELECT doctors.doctor_name, SUM(appointments.consultation_fee) AS total_fees
FROM doctors
LEFT JOIN appointments
ON doctors.doctor_id = appointments.doctor_id
GROUP BY doctors.doctor_id, doctors.doctor_name;

-- 5. Display doctors who have no appointments
SELECT doctors.*
FROM doctors
LEFT JOIN appointments
ON doctors.doctor_id = appointments.doctor_id
WHERE appointments.appointment_id IS NULL;

-- 26. Employee Salary Comparison

USE company_db;

-- 1. Display employees earning more than the average salary
SELECT * FROM employees
WHERE salary > (
    SELECT AVG(salary)
    FROM employees
);

-- 2. Display the employee receiving the highest salary
SELECT * FROM employees
WHERE salary = (
    SELECT MAX(salary)
    FROM employees
);

-- 3. Display employees earning the second-highest distinct salary
SELECT * FROM employees
WHERE salary = (
    SELECT MAX(salary)
    FROM employees
    WHERE salary < (
        SELECT MAX(salary)
        FROM employees
    )
);

-- 4. Display employees earning the same salary as a particular employee
SELECT * FROM employees
WHERE salary = (
    SELECT salary
    FROM employees
    WHERE employee_name = 'Rahul'
)
AND employee_name <> 'Rahul';

-- 5. Display employees earning more than their department's average salary
SELECT * FROM employees e
WHERE salary > (
    SELECT AVG(e2.salary)
    FROM employees e2
    WHERE e2.department = e.department
);

-- 27. Student Ranking Analysis

USE student_db;

-- 1. Display the student with the highest marks
SELECT * FROM students
WHERE marks = (
    SELECT MAX(marks)
    FROM students
);

-- 2. Display students scoring above average marks
SELECT * FROM students
WHERE marks > (
    SELECT AVG(marks)
    FROM students
);

-- 3. Find the second-highest distinct marks
SELECT MAX(marks) AS second_highest_marks
FROM students
WHERE marks < (
    SELECT MAX(marks)
    FROM students
);

-- 4. Display students having marks equal to the highest marks in their department
SELECT * FROM students s
WHERE marks = (
    SELECT MAX(s2.marks)
    FROM students s2
    WHERE s2.department = s.department
);

-- 5. Display departments having an average score above the overall student average
SELECT department, AVG(marks) AS average_marks
FROM students
GROUP BY department
HAVING AVG(marks) > (
    SELECT AVG(marks)
    FROM students
);

-- 28. Customer Purchase Analysis

USE shopping_db;

-- 1. Display customers whose total purchases exceed 10000
SELECT customers.customer_id, customers.customer_name,
SUM(orders.total_amount) AS total_purchase
FROM customers
INNER JOIN orders
ON customers.customer_id = orders.customer_id
GROUP BY customers.customer_id, customers.customer_name
HAVING SUM(orders.total_amount) > 10000;

-- 2. Find the customer who placed the highest-value order
SELECT customers.customer_name, orders.total_amount
FROM customers
INNER JOIN orders
ON customers.customer_id = orders.customer_id
WHERE orders.total_amount = (
    SELECT MAX(total_amount)
    FROM orders
);

-- 3. Display customers who placed more than 3 orders
SELECT customers.customer_name, COUNT(orders.order_id) AS total_orders
FROM customers
INNER JOIN orders
ON customers.customer_id = orders.customer_id
GROUP BY customers.customer_id, customers.customer_name
HAVING COUNT(orders.order_id) > 3;

-- 4. Display customers whose total purchase amount is above the average customer purchase amount
SELECT customers.customer_id, customers.customer_name,
SUM(orders.total_amount) AS total_purchase
FROM customers
INNER JOIN orders
ON customers.customer_id = orders.customer_id
GROUP BY customers.customer_id, customers.customer_name
HAVING SUM(orders.total_amount) > (
    SELECT AVG(customer_total)
    FROM (
        SELECT SUM(total_amount) AS customer_total
        FROM orders
        GROUP BY customer_id
    ) AS customer_purchases
);

-- 5. Find customers who have not placed any orders
SELECT customers.*
FROM customers
LEFT JOIN orders
ON customers.customer_id = orders.customer_id
WHERE orders.order_id IS NULL;

