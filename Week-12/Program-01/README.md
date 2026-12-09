# Program 01 — JSP Multiplication Table

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write a JSP Program to generate multiplication table of a given number.

## Concept and approach
JSP scriptlets perform a loop and JSP expressions insert calculated values into HTML. Scriptlets are used for syllabus practice; modern applications normally separate logic from views.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/webapp/index.jsp](src/main/webapp/index.jsp)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w12p01.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w12p01/index.jsp` (or the HTTPS URL when configured).

## Expected output / test cases
Input 5 → table from 5 × 1 = 5 through 5 × 10 = 50.

## Result
The program demonstrates jsp multiplication table when executed as described.
