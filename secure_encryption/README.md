# HybridImageEncryption

Spring Boot 2.7 (JDK 8) MVC + Spring Data JPA + JSP + MySQL 5.0 migration of the
Hybrid Fibonacci-Tribonacci-SVD Image Encryption project.

## Requirements
- JDK 8 (verified against `jdk1.8.0_121`)
- Apache Maven 3.6+
- MySQL Server 5.0.x on 127.0.0.1:3306
- Database name `secure_image_encryption_db`

## Database setup
1. Start MySQL 5.0 server.
2. Run `database/schema-mysql50.sql` to create the schema and tables.
3. (Audit logs table is included; it was missing in the original database.)

## Configuration
Edit `src/main/resources/application.properties` or override via environment variables:
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `APP_STORAGE_BASE` (optional)

Default credentials in the file are `root` / `root` for local development only.

## Build
```
mvn clean package
```
Produces `target/HybridImageEncryption.war`.

## Run (embedded Tomcat)
```
mvn spring-boot:run
```
Application listens on http://localhost:8083

## Default accounts
- Admin: `admin` / `admin123`
- Analyst: `analyst` / `analyst123`
- Owners/request users register via the UI and require ADMIN approval.

## Tests
```
mvn test
```

## Notes / limitations
- MySQL 5.0 connectivity could not be re-verified in this build environment
  (no MySQL 5.0 server installed locally); JPA dialect is MySQL5Dialect and the JDBC
  driver is mysql-connector-java 5.1.49.
- Uploaded files are stored under `${user.home}/Downloads/HybridImageEncryption`.
## Password storage requirement

This academic project stores registered OWNER and REQUEST_USER passwords as plain text in the existing `users.password` column. Login compares the submitted password directly with that stored value. Admin and analyst credentials are also compared directly with the plain-text values configured in `application.properties` (or their environment-variable overrides). No password hashing or automatic password conversion is performed.

**Security warning:** Plain-text password storage is unsafe and must not be used for a production or internet-facing system. Existing BCrypt hashes cannot be converted back to their original passwords; for accounts created by an earlier hashed-password build, set a new plain-text password manually in the database before logging in.
