# Program 03 — Dynamic HTML Using Servlet

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement dynamic HTML using Servlet. Accept username and password using HTML and display using a Servlet.

## Concept and approach
POST sends form parameters to HttpServlet. Password echoing is intentionally included only to satisfy the syllabus; it is unsafe for a real application.

## Algorithm / implementation procedure

1. Create a dummy username/password HTML form.
2. submit via POST.
3. read parameters.
4. escape user input and display only fictional values.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/DisplayServlet.java`](src/main/java/lab/DisplayServlet.java)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/webapp/index.html`](src/main/webapp/index.html)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w10p03.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w10p03/index.html` (or the HTTPS URL when configured).

## Expected output / test cases
student and demo123 are displayed as demo values. HTML special characters in either value are escaped.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 03 — Dynamic HTML Using Servlet output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Why escape submitted values?

**A:** To prevent user input from being interpreted as HTML or script.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates dynamic html using servlet when executed as described.
