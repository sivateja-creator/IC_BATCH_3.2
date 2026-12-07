-- 29. Database Constraints and Integrity

CREATE DATABASE employee_constraints_db;
USE employee_constraints_db;

-- Create departments table
CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100)
);

-- Insert department records
INSERT INTO departments VALUES
(1, 'IT'),
(2, 'HR'),
(3, 'Finance');

-- Create employee_details table with constraints
CREATE TABLE employee_details (
    employee_id INT PRIMARY KEY,
    email VARCHAR(100) UNIQUE,
    employee_name VARCHAR(100) NOT NULL,
    age INT CHECK (age >= 18),
    salary DECIMAL(10,2) DEFAULT 15000,
    department_id INT,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- 1. Insert valid employee records
INSERT INTO employee_details
(employee_id, email, employee_name, age, salary, department_id)
VALUES
(101, 'siva@gmail.com', 'Siva', 21, 30000, 1),
(102, 'rahul@gmail.com', 'Rahul', 23, 35000, 2),
(103, 'priya@gmail.com', 'Priya', 22, 40000, 3);

SELECT * FROM employee_details;

-- 2. Try inserting duplicate email addresses
-- This query will generate a UNIQUE constraint error
INSERT INTO employee_details
VALUES (104, 'siva@gmail.com', 'Anil', 24, 25000, 1);

-- 3. Try inserting NULL employee names
-- This query will generate a NOT NULL constraint error
INSERT INTO employee_details
VALUES (105, 'anil@gmail.com', NULL, 25, 30000, 2);

-- 4. Try inserting employees below 18 years
-- This query will generate a CHECK constraint error
INSERT INTO employee_details
VALUES (106, 'kiran@gmail.com', 'Kiran', 16, 20000, 1);

-- 5. Insert employee without specifying salary
INSERT INTO employee_details
(employee_id, email, employee_name, age, department_id)
VALUES
(107, 'meena@gmail.com', 'Meena', 22, 2);

-- Verify default salary
SELECT * FROM employee_details
WHERE employee_id = 107;

-- 6. Try deleting a department that has employees assigned to it
-- This query will generate a FOREIGN KEY constraint error
DELETE FROM departments
WHERE department_id = 1;


-- 30. Mini Project: Training Institute Database

CREATE DATABASE training_institute_db;
USE training_institute_db;

-- TABLE 1: STUDENTS
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    department_id INT,
    admission_date DATE
);

-- TABLE 2: COURSES
CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    course_fee DECIMAL(10,2),
    duration_months INT
);

-- TABLE 3: TRAINERS
CREATE TABLE trainers (
    trainer_id INT PRIMARY KEY,
    trainer_name VARCHAR(100),
    specialization VARCHAR(100),
    salary DECIMAL(10,2)
);

-- TABLE 4: ENROLLMENTS
CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    trainer_id INT,
    enrollment_date DATE,
    amount_paid DECIMAL(10,2),
    status VARCHAR(30),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id),
    FOREIGN KEY (trainer_id) REFERENCES trainers(trainer_id)
);

-- INSERT 10 STUDENTS
INSERT INTO students VALUES
(1, 'Siva', 'siva@gmail.com', '9876543210', 1, '2026-01-05'),
(2, 'Rahul', 'rahul@gmail.com', '9876543211', 2, '2026-01-06'),
(3, 'Priya', 'priya@gmail.com', '9876543212', 1, '2026-01-07'),
(4, 'Anil', 'anil@gmail.com', '9876543213', 3, '2026-01-08'),
(5, 'Sneha', 'sneha@gmail.com', '9876543214', 2, '2026-01-09'),
(6, 'Karthik', 'karthik@gmail.com', '9876543215', 1, '2026-01-10'),
(7, 'Meena', 'meena@gmail.com', '9876543216', 3, '2026-01-11'),
(8, 'Arjun', 'arjun@gmail.com', '9876543217', 2, '2026-01-12'),
(9, 'Vijay', 'vijay@gmail.com', '9876543218', 1, '2026-01-13'),
(10, 'Phani', 'phani@gmail.com', '9876543219', 3, '2026-01-14');

-- INSERT 5 COURSES
INSERT INTO courses VALUES
(101, 'Java Full Stack', 25000, 6),
(102, 'Python Programming', 18000, 4),
(103, 'Data Science', 30000, 8),
(104, 'Web Development', 20000, 5),
(105, 'Machine Learning', 35000, 8);

-- INSERT 3 TRAINERS
INSERT INTO trainers VALUES
(201, 'Raj Kumar', 'Java Full Stack', 45000),
(202, 'Veenika Reddy', 'Python Programming', 40000),
(203, 'Suresh', 'Data Science', 50000);

-- INSERT 15 ENROLLMENTS
INSERT INTO enrollments VALUES
(1, 1, 101, 201, '2026-01-15', 15000, 'Pending'),
(2, 2, 101, 201, '2026-01-16', 25000, 'Completed'),
(3, 3, 101, 201, '2026-01-17', 10000, 'Pending'),
(4, 4, 102, 202, '2026-01-18', 18000, 'Completed'),
(5, 5, 102, 202, '2026-01-19', 10000, 'Pending'),
(6, 6, 101, 201, '2026-01-20', 25000, 'Completed'),
(7, 7, 103, 203, '2026-01-21', 20000, 'Pending'),
(8, 8, 103, 203, '2026-01-22', 30000, 'Completed'),
(9, 9, 104, 201, '2026-01-23', 12000, 'Pending'),
(10, 10, 104, 202, '2026-01-24', 20000, 'Completed'),
(11, 1, 102, 202, '2026-01-25', 18000, 'Completed'),
(12, 2, 103, 203, '2026-01-26', 15000, 'Pending'),
(13, 3, 104, 201, '2026-01-27', 20000, 'Completed'),
(14, 4, 101, 201, '2026-01-28', 25000, 'Completed'),
(15, 5, 103, 203, '2026-01-29', 30000, 'Completed');


-- 1. Display all students enrolled in Java Full Stack
SELECT students.student_name, courses.course_name
FROM students
INNER JOIN enrollments
ON students.student_id = enrollments.student_id
INNER JOIN courses
ON enrollments.course_id = courses.course_id
WHERE courses.course_name = 'Java Full Stack';


-- 2. Display student names with their course and trainer names
SELECT students.student_name, courses.course_name, trainers.trainer_name
FROM enrollments
INNER JOIN students
ON enrollments.student_id = students.student_id
INNER JOIN courses
ON enrollments.course_id = courses.course_id
INNER JOIN trainers
ON enrollments.trainer_id = trainers.trainer_id;


-- 3. Calculate the total fees collected
SELECT SUM(amount_paid) AS total_fees_collected
FROM enrollments;


-- 4. Display students with pending fees
SELECT DISTINCT students.student_name
FROM students
INNER JOIN enrollments
ON students.student_id = enrollments.student_id
WHERE enrollments.status = 'Pending';


-- 5. Find the number of students enrolled in each course
SELECT courses.course_name, COUNT(DISTINCT enrollments.student_id) AS total_students
FROM courses
LEFT JOIN enrollments
ON courses.course_id = enrollments.course_id
GROUP BY courses.course_id, courses.course_name;


-- 6. Find the trainer handling the maximum number of students
SELECT trainers.trainer_name, COUNT(DISTINCT enrollments.student_id) AS total_students
FROM trainers
INNER JOIN enrollments
ON trainers.trainer_id = enrollments.trainer_id
GROUP BY trainers.trainer_id, trainers.trainer_name
ORDER BY total_students DESC
LIMIT 1;


-- 7. Display courses having more than 3 students
SELECT courses.course_name, COUNT(DISTINCT enrollments.student_id) AS total_students
FROM courses
INNER JOIN enrollments
ON courses.course_id = enrollments.course_id
GROUP BY courses.course_id, courses.course_name
HAVING COUNT(DISTINCT enrollments.student_id) > 3;


-- 8. Display students who have not enrolled in any course
SELECT students.*
FROM students
LEFT JOIN enrollments
ON students.student_id = enrollments.student_id
WHERE enrollments.enrollment_id IS NULL;


-- 9. Calculate the total pending fee for each student
SELECT students.student_name,
SUM(courses.course_fee - enrollments.amount_paid) AS pending_fee
FROM students
INNER JOIN enrollments
ON students.student_id = enrollments.student_id
INNER JOIN courses
ON enrollments.course_id = courses.course_id
WHERE enrollments.status = 'Pending'
GROUP BY students.student_id, students.student_name;


-- 10. Display the course generating the highest revenue
SELECT courses.course_name, SUM(enrollments.amount_paid) AS total_revenue
FROM courses
INNER JOIN enrollments
ON courses.course_id = enrollments.course_id
GROUP BY courses.course_id, courses.course_name
ORDER BY total_revenue DESC
LIMIT 1;


-- Display all records for verification
SELECT * FROM students;
SELECT * FROM courses;
SELECT * FROM trainers;
SELECT * FROM enrollments;