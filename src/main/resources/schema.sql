-- Drop in reverse order of dependency
DROP TABLE IF EXISTS employee;
DROP TABLE IF EXISTS dept;

-- Create Department table
CREATE TABLE dept (
                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                      dept_name VARCHAR(100) NOT NULL,
                      location VARCHAR(100)
);

-- Create Employee table with a Foreign Key to dept
CREATE TABLE employee (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          first_name VARCHAR(255) NOT NULL,
                          last_name VARCHAR(255) NOT NULL,
                          email VARCHAR(255) UNIQUE NOT NULL,
                          dept_id BIGINT,
                          CONSTRAINT fk_department FOREIGN KEY (dept_id) REFERENCES dept(id)
);
