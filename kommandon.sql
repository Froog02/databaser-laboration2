CREATE USER 'noah'@'localhost' IDENTIFIED BY 'password12345';

CREATE DATABASE labb2;

GRANT ALL PRIVILEGES ON labb2.* TO 'noah'@'localhost';

FLUSH PRIVILEGES;

USE labb2;

CREATE TABLE Departments
(
    department_id       INT AUTO_INCREMENT PRIMARY KEY,
    department_name     VARCHAR(30) NOT NULL,
    department_location VARCHAR(30) NOT NULL
);

CREATE TABLE Employees
(
    employee_id   INT AUTO_INCREMENT PRIMARY KEY,
    first_name    VARCHAR(30) NOT NULL,
    last_name     VARCHAR(30) NOT NULL,
    email         VARCHAR(50) NOT NULL UNIQUE,
    doh           DATE        NOT NULL,
    department_id INT         NOT NULL,
    FOREIGN KEY (department_id) REFERENCES departments (department_id)
);

CREATE TABLE Access_card
(
    cardnumber  VARCHAR(20) PRIMARY KEY,
    issue_date  DATE       NOT NULL,
    expiry_date DATE       NOT NULL,
    employee_id INT UNIQUE NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES employees (employee_id)
);

INSERT INTO departments(department_name, department_location)
VALUES ('Sales', 'Stockholm'),
       ('IT', 'London'),
       ('Marketing', 'Paris'),
       ('Management', 'Berlin');

INSERT INTO employees(first_name, last_name, email, doh, department_id)
VALUES ('Noah', 'Kilian', 'noah.kilian@gmail.com', '2021-04-13', 1),
       ('Håkan', 'Gleissman', 'hakan.gleissman@gmail.com', '2010-08-25', 2),
       ('Vincent', 'Römer', 'vincent.romer@gmail.com', '2026-09-01', 1),
       ('Felix', 'Lamu', 'felix.lamu@gmail.com', '2021-11-29', 1),
       ('Martin', 'Primerano', 'martin.primerano@gmail.com', '2020-06-04', 3);

INSERT INTO access_card(cardnumber, issue_date, expiry_date, employee_id)
VALUES ('A001', '2021-04-13', '2023-04-13', 1),
       ('B003', '2010-08-25', '2012-08-25', 2),
       ('A002', '2021-11-29', '2023-11-29', 4);

SELECT employees.first_name, employees.last_name, departments.department_name
FROM employees
         INNER JOIN departments
                    ON employees.department_id = departments.department_id;

SELECT departments.department_name, employees.first_name, employees.last_name
FROM departments
         LEFT JOIN employees on departments.department_id = employees.department_id;