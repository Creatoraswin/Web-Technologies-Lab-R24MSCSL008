# Program 02 — Servlet and MySQL JDBC

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a servlet that connects to a database, retrieves data and dynamically displays it on a web page.

## Concept and approach
JDBC uses a Connection, PreparedStatement and ResultSet. Try-with-resources closes database resources. Use a restricted database account and avoid hard-coded credentials.

## Algorithm / implementation procedure

1. Create the books table and seed sample rows.
2. configure database environment variables.
3. open a JDBC connection.
4. query and render the rows with resource cleanup.

## Answer / source code
- [`database.sql`](database.sql)
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/BooksServlet.java`](src/main/java/lab/BooksServlet.java)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute
First run `database.sql` in MySQL as a local database administrator. Create a restricted lab account with SELECT permission on `webtech_lab.books`. Set `LAB_DB_URL=jdbc:mysql://localhost:3306/webtech_lab`, `LAB_DB_USER` and `LAB_DB_PASSWORD` in the environment of the Tomcat process before startup. Do not commit credentials.
1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/additionalp02.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/additionalp02/books` (or the HTTPS URL when configured).

## Expected output / test cases
A table lists the two sample books from MySQL with ID, title and price.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 02 — Servlet and MySQL JDBC output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Why use try-with-resources?

**A:** It closes JDBC resources automatically.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates servlet and mysql jdbc when executed as described.
