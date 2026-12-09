# Program 01 — Initialization and Context Parameters

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a servlet to demonstrate reading (a) initialization parameters and (b) context parameters.

## Concept and approach
ServletConfig stores servlet-level parameters; ServletContext stores application-level parameters.

## Algorithm / implementation procedure

1. Define context-param and init-param in web.xml.
2. read each using ServletContext and ServletConfig.
3. display scope and value.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/java/lab/ParameterServlet.java`](src/main/java/lab/ParameterServlet.java)
- [`src/main/webapp/WEB-INF/web.xml`](src/main/webapp/WEB-INF/web.xml)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w11p01.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w11p01/parameters` (or the HTTPS URL when configured).

## Expected output / test cases
Servlet init parameter: Web Technologies Lab; Context parameter: MVGR AUTONOMOUS.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 01 — Initialization and Context Parameters output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Which parameter is application-wide?

**A:** A context parameter is shared by the web application.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates initialization and context parameters when executed as described.
