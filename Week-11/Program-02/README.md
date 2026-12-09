# Program 02 — HTTP Session Interface

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a Java Servlet program to implement sessions using HTTP Session Interface.

## Concept and approach
HttpSession holds data on the server across requests; the container normally identifies sessions using JSESSIONID.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/SessionServlet.java](src/main/java/lab/SessionServlet.java)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w11p02.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w11p02/session` (or the HTTPS URL when configured).

## Expected output / test cases
First visit: 1; refresh: 2; End session: resets to 1.

## Result
The program demonstrates http session interface when executed as described.
