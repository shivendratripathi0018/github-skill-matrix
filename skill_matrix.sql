CREATE DATABASE IF NOT EXISTS skill_matrix CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE skill_matrix;

CREATE TABLE IF NOT EXISTS admins (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(60) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL
);
CREATE TABLE IF NOT EXISTS employees (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  email VARCHAR(160) NOT NULL UNIQUE,
  department VARCHAR(100) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS skills (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL UNIQUE,
  category VARCHAR(100) DEFAULT 'General',
  description VARCHAR(500)
);
CREATE TABLE IF NOT EXISTS assessments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  employee_id INT NOT NULL,
  skill_id INT NOT NULL,
  proficiency ENUM('Beginner','Intermediate','Advanced') NOT NULL,
  assessed_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uq_employee_skill (employee_id, skill_id),
  CONSTRAINT fk_assessment_employee FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE,
  CONSTRAINT fk_assessment_skill FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE
);

-- Demo-only credentials. Change immediately after first login.
INSERT IGNORE INTO admins(username,password) VALUES ('admin','admin123');
INSERT IGNORE INTO skills(name,category,description) VALUES
('Java','Programming','Core Java and object-oriented programming'),
('HTML','Frontend','Web page structure'),
('CSS','Frontend','Web page styling'),
('JavaScript','Frontend','Browser-side programming'),
('MySQL','Database','Relational database management');
