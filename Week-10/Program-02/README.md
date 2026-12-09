# Program 02 — GenericServlet Message

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write a servlet program that displays "MVGR AUTONOMOUS" on a web page using GenericServlet.

## Concept and approach
GenericServlet is a protocol-independent abstract implementation of Servlet.

## Algorithm / implementation procedure

1. Extend GenericServlet.
2. override service.
3. set HTML content type and use the response writer to render the college message.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/java/lab/MessageServlet.java`](src/main/java/lab/MessageServlet.java)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w10p02.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w10p02/message` (or the HTTPS URL when configured).

## Expected output / test cases
MVGR AUTONOMOUS appears as a heading.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 02 — GenericServlet Message output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** How does GenericServlet differ from HttpServlet?

**A:** GenericServlet is protocol-independent; HttpServlet specializes in HTTP.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates genericservlet message when executed as described.
