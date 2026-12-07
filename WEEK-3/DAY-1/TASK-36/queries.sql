-- 17. Employee Salary Analysis

USE company_db;

-- 1. Find the total salary paid to employees
SELECT SUM(salary) AS total_salary
FROM employees;

-- 2. Calculate the average salary
SELECT AVG(salary) AS average_salary
FROM employees;

-- 3. Find the highest salary
SELECT MAX(salary) AS highest_salary
FROM employees;

-- 4. Find the lowest salary
SELECT MIN(salary) AS lowest_salary
FROM employees;

-- 5. Count employees in each department
SELECT department, COUNT(*) AS total_employees
FROM employees
GROUP BY department;

-- 6. Calculate department-wise average salary
SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department;

-- 7. Display departments where average salary is greater than 40000
SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 40000;

-- 18. Product Stock Analysis

USE inventory_db;

-- 1. Count the total products
SELECT COUNT(*) AS total_products
FROM products;

-- 2. Calculate the total stock quantity
SELECT SUM(quantity) AS total_stock
FROM products;

-- 3. Find the highest-priced product
SELECT * FROM products
ORDER BY price DESC
LIMIT 1;

-- 4. Find the lowest-priced product
SELECT * FROM products
ORDER BY price ASC
LIMIT 1;

-- 5. Calculate average product price
SELECT AVG(price) AS average_price
FROM products;

-- 6. Find total stock quantity category-wise
SELECT category, SUM(quantity) AS total_stock
FROM products
GROUP BY category;

-- 7. Display categories containing more than 3 products
SELECT category, COUNT(*) AS total_products
FROM products
GROUP BY category
HAVING COUNT(*) > 3;

-- 19. Hospital Statistics

USE hospital_db;

-- 1. Count total patients
SELECT COUNT(*) AS total_patients
FROM patients;

-- 2. Find the average patient age
SELECT AVG(age) AS average_age
FROM patients;

-- 3. Find the oldest patient
SELECT * FROM patients
ORDER BY age DESC
LIMIT 1;

-- 4. Find the youngest patient
SELECT * FROM patients
ORDER BY age ASC
LIMIT 1;

-- 5. Count patients disease-wise
SELECT disease, COUNT(*) AS total_patients
FROM patients
GROUP BY disease;

-- 6. Count patients doctor-wise
SELECT doctor_name, COUNT(*) AS total_patients
FROM patients
GROUP BY doctor_name;

-- 7. Display doctors treating more than 2 patients
SELECT doctor_name, COUNT(*) AS total_patients
FROM patients
GROUP BY doctor_name
HAVING COUNT(*) > 2;


-- 20. Library Statistics

USE library_db;

-- 1. Count the total number of books
SELECT COUNT(*) AS total_books
FROM books;

-- 2. Calculate the average book price
SELECT AVG(price) AS average_price
FROM books;

-- 3. Find the most expensive book
SELECT * FROM books
ORDER BY price DESC
LIMIT 1;

-- 4. Find the cheapest book
SELECT * FROM books
ORDER BY price ASC
LIMIT 1;

-- 5. Calculate total available copies
SELECT SUM(available_copies) AS total_copies
FROM books;

-- 6. Count books category-wise
SELECT category, COUNT(*) AS total_books
FROM books
GROUP BY category;

-- 7. Display categories having more than 2 books
SELECT category, COUNT(*) AS total_books
FROM books
GROUP BY category
HAVING COUNT(*) > 2;
