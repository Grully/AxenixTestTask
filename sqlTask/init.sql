CREATE TABLE departments
(
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE employees
(
    id         SERIAL PRIMARY KEY,
    full_name  VARCHAR(200)        NOT NULL,
    position   VARCHAR(100)        NOT NULL,
    birth_date DATE                NOT NULL,
    email      VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE employee_documents
(
    id              SERIAL PRIMARY KEY,
    employee_id     INT          NOT NULL REFERENCES employees (id) ON DELETE CASCADE,
    document_type   VARCHAR(50)  NOT NULL CHECK (document_type IN ('Паспорт', 'ИНН', 'СНИЛС')),
    document_number VARCHAR(100) NOT NULL,
    issue_date      DATE         NOT NULL,
    UNIQUE (employee_id, document_type)
);

CREATE TABLE employee_departments
(
    employee_id   INT NOT NULL REFERENCES employees (id) ON DELETE CASCADE,
    department_id INT NOT NULL REFERENCES departments (id) ON DELETE CASCADE,
    PRIMARY KEY (employee_id, department_id)
);

INSERT INTO departments (name)
VALUES ('Отдел разработки'),
       ('Отдел тестирования'),
       ('Отдел аналитики'),
       ('HR отдел');

INSERT INTO employees (full_name, position, birth_date, email)
VALUES ('Иванов Иван Иванович', 'Senior Developer', '1990-05-15', 'ivanov@company.com'),
       ('Петрова Мария Сергеевна', 'QA Engineer', '1992-08-22', 'petrova@company.com'),
       ('Сидоров Алексей Петрович', 'Data Analyst', '1988-12-10', 'sidorov@company.com'),
       ('Кузнецова Елена Владимировна', 'HR Manager', '1991-03-30', 'kuznetsova@company.com'),
       ('Васильев Дмитрий Андреевич', 'Junior Developer', '1995-07-18', 'vasiliev@company.com');

INSERT INTO employee_documents (employee_id, document_type, document_number, issue_date)
VALUES (1, 'Паспорт', '4501 123456', '2015-04-10'),
       (1, 'ИНН', '771234567890', '2010-06-15'),
       (2, 'Паспорт', '4602 654321', '2016-08-20'),
       (3, 'СНИЛС', '123-456-789 01', '2009-11-05');

INSERT INTO employee_departments (employee_id, department_id)
VALUES (1, 1),
       (2, 2),
       (3, 3),
       (4, 4),
       (5, 1);