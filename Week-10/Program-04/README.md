# Program 04 — Addition of Two Numbers

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a servlet to add two numbers accepted from an HTML page and display the result.

## Concept and approach
Read form parameters, validate them, convert to BigDecimal and calculate the sum.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/AddServlet.java](src/main/java/lab/AddServlet.java)
- [src/main/webapp/index.html](src/main/webapp/index.html)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w10p04.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w10p04/index.html` (or the HTTPS URL when configured).

## Expected output / test cases
10 + 20 → Sum = 30; 2.5 + 1.25 → Sum = 3.75. Invalid inputs receive HTTP 400.

## Result
The program demonstrates addition of two numbers when executed as described.
