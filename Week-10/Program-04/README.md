# Program 04 — Addition of Two Numbers

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a servlet to add two numbers accepted from an HTML page and display the result.

## Concept and approach
Read form parameters, validate them, convert to BigDecimal and calculate the sum.

## Algorithm / implementation procedure

1. Collect two decimal values.
2. validate their format in the servlet.
3. parse using BigDecimal.
4. add and display operands and sum.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/AddServlet.java`](src/main/java/lab/AddServlet.java)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/webapp/index.html`](src/main/webapp/index.html)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w10p04.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w10p04/index.html` (or the HTTPS URL when configured).

## Expected output / test cases
10 + 20 → Sum = 30; 2.5 + 1.25 → Sum = 3.75. Invalid inputs receive HTTP 400.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 04 — Addition of Two Numbers output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Why use BigDecimal here?

**A:** It avoids binary floating-point rounding for decimal input.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates addition of two numbers when executed as described.
