# Program 02 — Servlet and MySQL JDBC

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a servlet that connects to a database, retrieves data and dynamically displays it on a web page.

## Concept and approach
JDBC uses a Connection, PreparedStatement and ResultSet. Try-with-resources closes database resources. Use a restricted database account and avoid hard-coded credentials.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/BooksServlet.java](src/main/java/lab/BooksServlet.java)
- [database.sql](database.sql)

## How to execute
First run `database.sql` in MySQL as a local database administrator. Create a restricted lab account with SELECT permission on `webtech_lab.books`. Set `LAB_DB_URL=jdbc:mysql://localhost:3306/webtech_lab`, `LAB_DB_USER` and `LAB_DB_PASSWORD` in the environment of the Tomcat process before startup. Do not commit credentials.
1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/additionalp02.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/additionalp02/books` (or the HTTPS URL when configured).

## Expected output / test cases
A table lists the two sample books from MySQL with ID, title and price.

## Result
The program demonstrates servlet and mysql jdbc when executed as described.
