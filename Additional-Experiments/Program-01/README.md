# Program 01 — Dynamic Form and Dual Validation

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create a web form that dynamically updates based on user input using JavaScript, and validate the form using both client-side and server-side techniques.

## Concept and approach
JavaScript adjusts field visibility and constraints. Server validates the same conditions independently; no data is stored.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/RegistrationServlet.java](src/main/java/lab/RegistrationServlet.java)
- [src/main/webapp/index.html](src/main/webapp/index.html)
- [src/main/webapp/script.js](src/main/webapp/script.js)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/additionalp01.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/additionalp01/index.html` (or the HTTPS URL when configured).

## Expected output / test cases
Selecting Student reveals required roll number; Faculty reveals required department. Valid input succeeds; invalid direct POST returns 400.

## Result
The program demonstrates dynamic form and dual validation when executed as described.
