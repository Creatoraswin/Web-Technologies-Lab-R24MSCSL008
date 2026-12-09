# Program 01 — Dynamic Form and Dual Validation

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create a web form that dynamically updates based on user input using JavaScript, and validate the form using both client-side and server-side techniques.

## Concept and approach
JavaScript adjusts field visibility and constraints. Server validates the same conditions independently; no data is stored.

## Algorithm / implementation procedure

1. Display role-specific fields using JavaScript.
2. validate the selected role in the browser.
3. submit and independently validate it in the servlet.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/java/lab/RegistrationServlet.java`](src/main/java/lab/RegistrationServlet.java)
- [`src/main/webapp/index.html`](src/main/webapp/index.html)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)
- [`src/main/webapp/script.js`](src/main/webapp/script.js)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/additionalp01.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/additionalp01/index.html` (or the HTTPS URL when configured).

## Expected output / test cases
Selecting Student reveals required roll number; Faculty reveals required department. Valid input succeeds; invalid direct POST returns 400.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 01 — Dynamic Form and Dual Validation output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Why duplicate validation on the server?

**A:** Browser validation can be bypassed.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates dynamic form and dual validation when executed as described.
