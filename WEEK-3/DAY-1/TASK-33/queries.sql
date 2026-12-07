-- 5.Library Management Database
CREATE DATABASE library_db;

USE library_db;

CREATE TABLE books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    book_name VARCHAR(150),
    author VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    available_copies INT
);
INSERT INTO books
(book_name, author, category, price, available_copies)
VALUES
('Java Programming', 'James Gosling', 'Programming', 650, 10),
('Python Basics', 'Guido van Rossum', 'Programming', 550, 15),
('Database Management', 'Raghu Ramakrishnan', 'Database', 750, 8),
('Clean Code', 'Robert Martin', 'Programming', 900, 12),
('Wings of Fire', 'APJ Abdul Kalam', 'Biography', 350, 20),
('The Alchemist', 'Paulo Coelho', 'Fiction', 400, 18),
('SQL Fundamentals', 'John Smith', 'Database', 600, 10),
('Rich Dad Poor Dad', 'Robert Kiyosaki', 'Finance', 450, 14),
('Artificial Intelligence', 'Stuart Russell', 'Technology', 1200, 5),
('Data Science Handbook', 'Jake VanderPlas', 'Technology', 850, 9);
SELECT * FROM books;
SELECT * FROM books
WHERE category = 'Programming';

-- 6.Student Marks Analysis
SELECT * FROM students
WHERE marks > 80;
SELECT * FROM students
WHERE age BETWEEN 18 AND 22;
SELECT * FROM students
WHERE department = 'CSE';
SELECT * FROM students
WHERE marks BETWEEN 60 AND 90;
SELECT * FROM students
WHERE student_name LIKE 'A%';


-- 7.Employee Salary Filtering
SELECT * FROM employees
WHERE salary > 40000;
SELECT * FROM employees
WHERE department = 'IT';
SELECT * FROM employees
WHERE salary BETWEEN 30000 AND 60000;
SELECT * FROM employees

WHERE department = 'HR'
OR department = 'Finance';
SELECT * FROM employees
WHERE department IN ('HR', 'Finance');
SELECT * FROM employees
WHERE joining_date > '2024-01-01';


-- 8.Product Search System
SELECT * FROM products
WHERE price > 1000;
SELECT * FROM products
WHERE quantity < 10;
SELECT * FROM products
WHERE category IN ('Electronics', 'Furniture');
SELECT * FROM products
WHERE product_name LIKE '%Phone%';
