# Skill Matrix

A Java Servlet/JSP + JDBC + MySQL starter web application.

## Modules
- Administrator login
- Dashboard
- Employee/student records
- Skill catalogue
- Skill proficiency assessments (Beginner, Intermediate, Advanced)
- Skill-gap summary

## Requirements
- Java 21
- Maven 3.9+
- MySQL 8+
- Apache Tomcat 10.1 (for local deployment)

## Database setup
1. Create/import the database using `database/skill_matrix.sql`.
2. Set environment variables `DB_URL`, `DB_USER`, and `DB_PASSWORD`.
3. Default local URL: `jdbc:mysql://localhost:3306/skill_matrix?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
4. Demo login: `admin` / `admin123` (change this before real use).

## Run locally
```bash
mvn clean package
```
Deploy `target/ROOT.war` to Tomcat 10.1 `webapps/`, start Tomcat, then open `http://localhost:8080/`.

## Deploy on Render
Create a **Web Service** from this GitHub repository, choose **Docker** as the runtime, and add:
- `DB_URL` = your MySQL provider JDBC URL (must include database name and JDBC parameters)
- `DB_USER` = database username
- `DB_PASSWORD` = database password

The Dockerfile builds the WAR and runs it on Tomcat. Render does not provide a built-in persistent MySQL database; use a separate MySQL-compatible hosted database. Never commit database credentials.

This is a starter academic project. Review security, password handling, validation, and hosting configuration before production use.
