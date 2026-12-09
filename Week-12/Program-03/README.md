# Program 03 — JSP Employee Gross Salary

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write a JSP Program to find the salary of an employee using basic salary as input. DA-DMS allowances = 90% of basic; HRA = 10% of basic; Gross salary = basic + DA + HRA.

## Concept and approach
Use BigDecimal for monetary calculations. DA and HRA are rounded to two decimals before summing.

## Algorithm / implementation procedure

1. Read basic salary as a decimal.
2. calculate DA at 90% and HRA at 10%.
3. round allowances.
4. add the three amounts and display a salary table.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/webapp/index.jsp`](src/main/webapp/index.jsp)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w12p03.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w12p03/index.jsp` (or the HTTPS URL when configured).

## Expected output / test cases
Basic 25000 → DA 22500.00, HRA 2500.00, Gross 50000.00.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 03 — JSP Employee Gross Salary output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** What is gross salary for a basic salary of 25000?

**A:** 50000, before any deductions.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates jsp employee gross salary when executed as described.
