-- Insert Departments
INSERT INTO dept (dept_name, location) VALUES ('Engineering', 'New York');
INSERT INTO dept (dept_name, location) VALUES ('Human Resources', 'London');
INSERT INTO dept (dept_name, location) VALUES ('Marketing', 'San Francisco');

-- Insert Employees (linked to Dept IDs 1, 2, or 3)
INSERT INTO employee (first_name, last_name, email, dept_id)
VALUES ('John', 'Doe', 'john.doe@example.com', 1);

INSERT INTO employee (first_name, last_name, email, dept_id)
VALUES ('Jane', 'Smith', 'jane.smith@example.com', 1);

INSERT INTO employee (first_name, last_name, email, dept_id)
VALUES ('Alice', 'Johnson', 'alice.j@example.com', 2);

INSERT INTO employee (first_name, last_name, email, dept_id)
VALUES ('Bob', 'Brown', 'bob.brown@example.com', 3);
