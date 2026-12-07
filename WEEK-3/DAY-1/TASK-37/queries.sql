-- 21. College Department and Student Management

CREATE DATABASE college_db;
USE college_db;

-- Create departments table
CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100)
);

-- Create students table
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    department_id INT,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- Insert department records
INSERT INTO departments VALUES
(1, 'CSE'),
(2, 'AI&DS'),
(3, 'ECE'),
(4, 'IT');

-- Insert student records
INSERT INTO students VALUES
(101, 'Siva', 1),
(102, 'Phani', 2),
(103, 'Anil', 1),
(104, 'Karthik', 3),
(105, 'Rahul', 2),
(106, 'Sneha', NULL);

-- 1. Display students with their department names
SELECT students.student_name, departments.department_name
FROM students
INNER JOIN departments
ON students.department_id = departments.department_id;

-- 2. Display all departments, including those without students
SELECT departments.department_name, students.student_name
FROM departments
LEFT JOIN students
ON departments.department_id = students.department_id;

-- 3. Display students belonging to the CSE department
SELECT students.student_name, departments.department_name
FROM students
INNER JOIN departments
ON students.department_id = departments.department_id
WHERE departments.department_name = 'CSE';

-- 4. Display departments with their student counts
SELECT departments.department_name, COUNT(students.student_id) AS total_students
FROM departments
LEFT JOIN students
ON departments.department_id = students.department_id
GROUP BY departments.department_id, departments.department_name;

-- 5. Display students who are not assigned to any department
SELECT * FROM students
WHERE department_id IS NULL;

-- 22. Company Department and Employee Management

CREATE DATABASE company_join_db;
USE company_join_db;

-- Create departments table
CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100),
    location VARCHAR(100)
);

-- Create employees table
CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    salary DECIMAL(10,2),
    department_id INT,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- Insert department records
INSERT INTO departments VALUES
(1, 'HR', 'Bengaluru'),
(2, 'IT', 'Hyderabad'),
(3, 'Finance', 'Chennai'),
(4, 'Development', 'Bengaluru');

-- Insert employee records
INSERT INTO employees VALUES
(101, 'Arun', 45000, 1),
(102, 'Kiran', 60000, 2),
(103, 'Priya', 55000, 4),
(104, 'Meena', 40000, 3),
(105, 'Ravi', 70000, 2);

-- 1. Display employee names with department names
SELECT employees.employee_name, departments.department_name
FROM employees
INNER JOIN departments
ON employees.department_id = departments.department_id;

-- 2. Display employees working in Bengaluru
SELECT employees.employee_name, departments.location
FROM employees
INNER JOIN departments
ON employees.department_id = departments.department_id
WHERE departments.location = 'Bengaluru';

-- 3. Display all departments and their employees
SELECT departments.department_name, employees.employee_name
FROM departments
LEFT JOIN employees
ON departments.department_id = employees.department_id;

-- 4. Find the average salary of each department
SELECT departments.department_name, AVG(employees.salary) AS average_salary
FROM departments
INNER JOIN employees
ON departments.department_id = employees.department_id
GROUP BY departments.department_id, departments.department_name;

-- 5. Display departments without employees
SELECT departments.department_name
FROM departments
LEFT JOIN employees
ON departments.department_id = employees.department_id
WHERE employees.employee_id IS NULL;

-- 23. Customer and Order Management

CREATE DATABASE shopping_db;
USE shopping_db;

-- Create customers table
CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    city VARCHAR(50)
);

-- Create orders table
CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    total_amount DECIMAL(10,2),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- Insert customer records
INSERT INTO customers VALUES
(1, 'Siva', 'Chittoor'),
(2, 'Rahul', 'Bengaluru'),
(3, 'Priya', 'Hyderabad'),
(4, 'Anil', 'Chennai'),
(5, 'Sneha', 'Palamaner');

-- Insert order records
INSERT INTO orders VALUES
(101, 1, '2026-01-05', 6000),
(102, 2, '2026-01-10', 3500),
(103, 1, '2026-01-15', 2500),
(104, 3, '2026-01-20', 8000);

-- 1. Display customer names with their order details
SELECT customers.customer_name, orders.order_id, orders.order_date, orders.total_amount
FROM customers
INNER JOIN orders
ON customers.customer_id = orders.customer_id;

-- 2. Display customers who have placed orders
SELECT DISTINCT customers.customer_name
FROM customers
INNER JOIN orders
ON customers.customer_id = orders.customer_id;

-- 3. Display customers who have never placed orders
SELECT customers.customer_name
FROM customers
LEFT JOIN orders
ON customers.customer_id = orders.customer_id
WHERE orders.order_id IS NULL;

-- 4. Calculate the total order amount for each customer
SELECT customers.customer_name, SUM(orders.total_amount) AS total_amount
FROM customers
LEFT JOIN orders
ON customers.customer_id = orders.customer_id
GROUP BY customers.customer_id, customers.customer_name;

-- 5. Display customers who placed orders above 5000
SELECT DISTINCT customers.customer_name, orders.total_amount
FROM customers
INNER JOIN orders
ON customers.customer_id = orders.customer_id
WHERE orders.total_amount > 5000;

-- 24. Online Shopping Product and Category Management

CREATE DATABASE online_shopping_db;
USE online_shopping_db;

-- Create categories table
CREATE TABLE categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(100)
);

-- Create products table
CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    price DECIMAL(10,2),
    category_id INT,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

-- Insert category records
INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Furniture'),
(3, 'Clothing'),
(4, 'Books');

-- Insert product records
INSERT INTO products VALUES
(101, 'Laptop', 55000, 1),
(102, 'Mobile Phone', 25000, 1),
(103, 'Headphones', 2000, 1),
(104, 'Office Chair', 5000, 2),
(105, 'Dining Table', 15000, 2),
(106, 'T-Shirt', 800, 3),
(107, 'Java Book', 650, 4);

-- 1. Display product names with category names
SELECT products.product_name, categories.category_name
FROM products
INNER JOIN categories
ON products.category_id = categories.category_id;

-- 2. Display products belonging to Electronics
SELECT products.product_name, products.price
FROM products
INNER JOIN categories
ON products.category_id = categories.category_id
WHERE categories.category_name = 'Electronics';

-- 3. Display categories with their product counts
SELECT categories.category_name, COUNT(products.product_id) AS total_products
FROM categories
LEFT JOIN products
ON categories.category_id = products.category_id
GROUP BY categories.category_id, categories.category_name;

-- 4. Display categories without products
SELECT categories.category_name
FROM categories
LEFT JOIN products
ON categories.category_id = products.category_id
WHERE products.product_id IS NULL;

-- 5. Find the highest-priced product in each category
SELECT categories.category_name, products.product_name, products.price
FROM products
INNER JOIN categories
ON products.category_id = categories.category_id
WHERE products.price = (
    SELECT MAX(p.price)
    FROM products p
    WHERE p.category_id = products.category_id
);

