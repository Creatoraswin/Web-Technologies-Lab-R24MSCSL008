# Program 01 — Initialization and Context Parameters

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a servlet to demonstrate reading (a) initialization parameters and (b) context parameters.

## Concept and approach
ServletConfig stores servlet-level parameters; ServletContext stores application-level parameters.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/ParameterServlet.java](src/main/java/lab/ParameterServlet.java)
- [src/main/webapp/WEB-INF/web.xml](src/main/webapp/WEB-INF/web.xml)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w11p01.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w11p01/parameters` (or the HTTPS URL when configured).

## Expected output / test cases
Servlet init parameter: Web Technologies Lab; Context parameter: MVGR AUTONOMOUS.

## Result
The program demonstrates initialization and context parameters when executed as described.
