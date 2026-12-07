-- 13. Student Record Modification

USE student_db;

-- 1. Update marks of a student using student ID
UPDATE students
SET marks = 95
WHERE student_id = 1;

-- 2. Change a student's department
UPDATE students
SET department = 'AI&DS'
WHERE student_id = 2;

-- 3. Delete a student record using student ID
DELETE FROM students
WHERE student_id = 10;

-- 4. Update all students' marks by adding 5 bonus marks
UPDATE students
SET marks = marks + 5;

-- 5. Display students sorted by marks in descending order
SELECT * FROM students
ORDER BY marks DESC;


-- 14. Patient Record Management

USE hospital_db;

-- 1. Update a patient's doctor name
UPDATE patients
SET doctor_name = 'Dr. Sharma'
WHERE patient_id = 1;

-- 2. Change the disease information of a patient
UPDATE patients
SET disease = 'Fever'
WHERE patient_id = 2;

-- 3. Delete a discharged patient's record
DELETE FROM patients
WHERE patient_id = 3;

-- 4. Update the admission date of a patient
UPDATE patients
SET admission_date = '2026-02-01'
WHERE patient_id = 4;

-- 5. Display patients sorted by admission date
SELECT * FROM patients
ORDER BY admission_date ASC;


-- 15. Library Book Maintenance

USE library_db;

-- 1. Increase the price of books by 5%
UPDATE books
SET price = price * 1.05;

-- 2. Update available copies after receiving new stock
UPDATE books
SET available_copies = available_copies + 10
WHERE book_id = 1;

-- 3. Change the category of a book
UPDATE books
SET category = 'Technology'
WHERE book_id = 2;

-- 4. Delete a book using its ID
DELETE FROM books
WHERE book_id = 10;

-- 5. Display the 3 most expensive books
SELECT * FROM books
ORDER BY price DESC
LIMIT 3;

-- 16. Student Performance Analysis

USE student_db;

-- 1. Find the total number of students
SELECT COUNT(*) AS total_students
FROM students;

-- 2. Calculate the average marks
SELECT AVG(marks) AS average_marks
FROM students;

-- 3. Find the highest marks
SELECT MAX(marks) AS highest_marks
FROM students;

-- 4. Find the lowest marks
SELECT MIN(marks) AS lowest_marks
FROM students;

-- 5. Calculate the total marks of all students
SELECT SUM(marks) AS total_marks
FROM students;

-- 6. Count students department-wise
SELECT department, COUNT(*) AS total_students
FROM students
GROUP BY department;

-- 7. Find the average marks department-wise
SELECT department, AVG(marks) AS average_marks
FROM students
GROUP BY department;

