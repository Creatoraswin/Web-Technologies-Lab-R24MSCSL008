# Program 01 — Servlet Life Cycle

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create a servlet program (by implementing Servlet Interface) to demonstrate servlet life cycle methods.

## Concept and approach
Servlet interface declares init, service, destroy, getServletConfig and getServletInfo.

## Algorithm / implementation procedure

1. Implement Servlet.
2. retain ServletConfig in init.
3. log service requests and return HTML.
4. log destroy during undeployment.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/java/lab/LifeCycleServlet.java`](src/main/java/lab/LifeCycleServlet.java)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w10p01.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w10p01/life` (or the HTTPS URL when configured).

## Expected output / test cases
Browser: Servlet service() called. Logs show init at deployment, service on each request, and destroy on shutdown or undeployment.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 01 — Servlet Life Cycle output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Is init called for every request?

**A:** No; service handles requests after initialization.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates servlet life cycle when executed as described.
