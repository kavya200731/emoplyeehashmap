CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE
);

INSERT INTO employees VALUES
(101, 'Kavya', 'IT', 35000),
(102, 'Hari', 'HR', 30000),
(103, 'Priya', 'Finance', 40000),
(104, 'Rahul', 'IT', 45000),
(105, 'Sneha', 'HR', 32000);

SELECT * FROM employees;