# Program 03 — Dynamic HTML Using Servlet

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement dynamic HTML using Servlet. Accept username and password using HTML and display using a Servlet.

## Concept and approach
POST sends form parameters to HttpServlet. Password echoing is intentionally included only to satisfy the syllabus; it is unsafe for a real application.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/DisplayServlet.java](src/main/java/lab/DisplayServlet.java)
- [src/main/webapp/index.html](src/main/webapp/index.html)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w10p03.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w10p03/index.html` (or the HTTPS URL when configured).

## Expected output / test cases
student and demo123 are displayed as demo values. HTML special characters in either value are escaped.

## Result
The program demonstrates dynamic html using servlet when executed as described.
