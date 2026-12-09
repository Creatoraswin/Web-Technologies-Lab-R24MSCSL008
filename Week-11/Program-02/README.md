# Program 02 — HTTP Session Interface

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a Java Servlet program to implement sessions using HTTP Session Interface.

## Concept and approach
HttpSession holds data on the server across requests; the container normally identifies sessions using JSESSIONID.

## Algorithm / implementation procedure

1. Retrieve or create an HttpSession.
2. increment a session attribute.
3. refresh to observe the count.
4. invalidate the session to reset.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/java/lab/SessionServlet.java`](src/main/java/lab/SessionServlet.java)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w11p02.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w11p02/session` (or the HTTPS URL when configured).

## Expected output / test cases
First visit: 1; refresh: 2; End session: resets to 1.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 02 — HTTP Session Interface output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Where are session attributes stored?

**A:** On the server, associated with a session identifier.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates http session interface when executed as described.
