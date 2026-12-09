# Program 01 — Servlet Life Cycle

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create a servlet program (by implementing Servlet Interface) to demonstrate servlet life cycle methods.

## Concept and approach
Servlet interface declares init, service, destroy, getServletConfig and getServletInfo.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/LifeCycleServlet.java](src/main/java/lab/LifeCycleServlet.java)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w10p01.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w10p01/life` (or the HTTPS URL when configured).

## Expected output / test cases
Browser: Servlet service() called. Logs show init at deployment, service on each request, and destroy on shutdown or undeployment.

## Result
The program demonstrates servlet life cycle when executed as described.
