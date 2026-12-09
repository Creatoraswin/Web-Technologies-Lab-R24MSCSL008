# Program 02 — JSP Armstrong Number

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write a JSP Program to check if a number is Armstrong or not.

## Concept and approach
Compute the power of each digit using integer arithmetic and compare the sum with the original number.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/webapp/index.jsp](src/main/webapp/index.jsp)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w12p02.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w12p02/index.jsp` (or the HTTPS URL when configured).

## Expected output / test cases
153 and 9474 → Armstrong; 123 → not Armstrong; 0 → Armstrong.

## Result
The program demonstrates jsp armstrong number when executed as described.
