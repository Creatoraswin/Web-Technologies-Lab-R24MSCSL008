# Program 02 — GenericServlet Message

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write a servlet program that displays "MVGR AUTONOMOUS" on a web page using GenericServlet.

## Concept and approach
GenericServlet is a protocol-independent abstract implementation of Servlet.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/MessageServlet.java](src/main/java/lab/MessageServlet.java)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w10p02.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w10p02/message` (or the HTTPS URL when configured).

## Expected output / test cases
MVGR AUTONOMOUS appears as a heading.

## Result
The program demonstrates genericservlet message when executed as described.
