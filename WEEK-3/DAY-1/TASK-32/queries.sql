-- 1.Student Management Database
CREATE DATABASE student_db;
USE student_db;
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    age INT,
    marks DECIMAL(5,2)
);
INSERT INTO students
(student_name, email, department, age, marks)
VALUES
('Siva', 'siva@gmail.com', 'AI&DS', 20, 92.50),
('Phani', 'phani@gmail.com', 'CSE', 21, 85.50),
('Anil', 'anil@gmail.com', 'ECE', 20, 78.00),
('Karthik', 'karthik@gmail.com', 'AI&DS', 21, 88.50),
('Rahul', 'rahul@gmail.com', 'IT', 22, 75.00),
('Sneha', 'sneha@gmail.com', 'CSE', 20, 95.00),
('Priya', 'priya@gmail.com', 'ECE', 21, 89.50),
('Meena', 'meena@gmail.com', 'AI&DS', 20, 91.00),
('Arjun', 'arjun@gmail.com', 'IT', 22, 82.50),
('Vijay', 'vijay@gmail.com', 'CSE', 21, 79.50);
SELECT * FROM students;

-- 2.Employee Management Database
CREATE DATABASE company_db;

USE company_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE
);
INSERT INTO employees
(employee_name, designation, department, salary, joining_date)
VALUES
('Ramesh', 'Manager', 'HR', 65000, '2022-01-15'),
('Suresh', 'Developer', 'IT', 45000, '2023-03-10'),
('Kiran', 'Tester', 'IT', 35000, '2023-05-20'),
('Priya', 'HR Executive', 'HR', 40000, '2022-07-12'),
('Arjun', 'Team Lead', 'Development', 75000, '2021-11-25'),
('Sneha', 'Data Analyst', 'Analytics', 55000, '2023-02-18'),
('Rahul', 'Designer', 'UI/UX', 38000, '2024-01-05'),
('Meena', 'Accountant', 'Finance', 42000, '2022-09-15'),
('Vijay', 'Software Engineer', 'IT', 50000, '2023-08-22'),
('Karthik', 'Project Manager', 'Management', 85000, '2020-06-30');
SELECT * FROM employees;

--3.Product Inventory Database
CREATE DATABASE inventory_db;

USE inventory_db;

CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    quantity INT,
    supplier VARCHAR(100)
);
INSERT INTO products
(product_name, category, price, quantity, supplier)
VALUES
('Laptop', 'Electronics', 55000, 10, 'Dell'),
('Mouse', 'Accessories', 500, 50, 'Logitech'),
('Keyboard', 'Accessories', 1200, 30, 'HP'),
('Monitor', 'Electronics', 12000, 15, 'Samsung'),
('Mobile', 'Electronics', 25000, 20, 'Samsung'),
('Headphones', 'Accessories', 2000, 40, 'Boat'),
('Printer', 'Electronics', 15000, 8, 'Canon'),
('Tablet', 'Electronics', 18000, 12, 'Lenovo'),
('Webcam', 'Accessories', 2500, 25, 'Logitech'),
('USB Drive', 'Storage', 800, 60, 'SanDisk');
SELECT * FROM products;
SELECT product_name, price FROM products;

-- 4.Hospital Management Database
CREATE DATABASE hospital_db;

USE hospital_db;

CREATE TABLE patients (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    disease VARCHAR(100),
    doctor_name VARCHAR(100),
    admission_date DATE
);
INSERT INTO patients
(patient_name, age, gender, disease, doctor_name, admission_date)
VALUES
('Ravi', 35, 'Male', 'Fever', 'Dr. Kumar', '2026-01-05'),
('Priya', 28, 'Female', 'Diabetes', 'Dr. Reddy', '2026-01-08'),
('Arjun', 45, 'Male', 'Blood Pressure', 'Dr. Sharma', '2026-01-10'),
('Sneha', 32, 'Female', 'Migraine', 'Dr. Kumar', '2026-01-12'),
('Kiran', 50, 'Male', 'Heart Disease', 'Dr. Rao', '2026-01-15'),
('Meena', 25, 'Female', 'Anemia', 'Dr. Reddy', '2026-01-18'),
('Rahul', 40, 'Male', 'Asthma', 'Dr. Sharma', '2026-01-20'),
('Divya', 30, 'Female', 'Thyroid', 'Dr. Kumar', '2026-01-22'),
('Vijay', 55, 'Male', 'Arthritis', 'Dr. Rao', '2026-01-25'),
('Anjali', 22, 'Female', 'Dengue', 'Dr. Reddy', '2026-01-28');
SELECT * FROM patients;
SELECT patient_name, disease FROM patients;