-- 9. Hospital Patient Search
USE hospital_db;
SELECT * FROM patients
WHERE age > 50;

SELECT * FROM patients
WHERE gender = 'Female';

SELECT * FROM patients
WHERE disease = 'Diabetes';

SELECT * FROM patients
WHERE admission_date BETWEEN '2026-01-05' AND '2026-01-20';

SELECT * FROM patients
WHERE doctor_name LIKE 'Dr. S%';

-- 10. Library Book Search

USE library_db;

-- 1. Display books whose price is less than 500
SELECT * FROM books
WHERE price < 500;

-- 2. Display books with more than 5 available copies
SELECT * FROM books
WHERE available_copies > 5;

-- 3. Display books belonging to Science or Programming categories
SELECT * FROM books
WHERE category IN ('Science', 'Programming');

-- 4. Display books written by a particular author
SELECT * FROM books
WHERE author = 'James Gosling';

-- 5. Display books whose name contains 'Java'
SELECT * FROM books
WHERE book_name LIKE '%Java%';

-- 11. Employee Salary Sorting

USE company_db;

-- 1. Display employees in ascending order of salary
SELECT * FROM employees
ORDER BY salary ASC;

-- 2. Display employees in descending order of salary
SELECT * FROM employees
ORDER BY salary DESC;

-- 3. Display the top 5 highest-paid employees
SELECT * FROM employees
ORDER BY salary DESC
LIMIT 5;

-- 4. Display employees in alphabetical order
SELECT * FROM employees
ORDER BY employee_name ASC;

-- 5. Display employees according to newest joining date
SELECT * FROM employees
ORDER BY joining_date DESC;

-- 12. Product Price Management

USE inventory_db;

-- 1. Increase all product prices by 10%
UPDATE products
SET price = price * 1.10;

-- 2. Update the quantity of a particular product
UPDATE products
SET quantity = 25
WHERE product_name = 'Laptop';

-- 3. Change the category of a particular product
UPDATE products
SET category = 'Computers'
WHERE product_name = 'Laptop';

-- 4. Delete products whose quantity is zero
DELETE FROM products
WHERE quantity = 0;

-- 5. Display all products sorted by price in ascending order
SELECT * FROM products
ORDER BY price ASC;