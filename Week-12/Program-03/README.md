# Program 03 — JSP Employee Gross Salary

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write a JSP Program to find the salary of an employee using basic salary as input. DA-DMS allowances = 90% of basic; HRA = 10% of basic; Gross salary = basic + DA + HRA.

## Concept and approach
Use BigDecimal for monetary calculations. DA and HRA are rounded to two decimals before summing.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/webapp/index.jsp](src/main/webapp/index.jsp)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w12p03.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w12p03/index.jsp` (or the HTTPS URL when configured).

## Expected output / test cases
Basic 25000 → DA 22500.00, HRA 2500.00, Gross 50000.00.

## Result
The program demonstrates jsp employee gross salary when executed as described.
