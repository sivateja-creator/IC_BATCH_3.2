CREATE DATABASE college_db;
USE college_db;
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    age INT,
    department VARCHAR(50),
    marks DOUBLE
);
INSERT INTO students
VALUES (101, 'Shiva', 19, 'AI&DS', 85.5);
SELECT * FROM students
WHERE marks > 75;
UPDATE students
SET marks = 95
WHERE student_id = 101;