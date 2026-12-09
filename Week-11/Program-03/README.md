# Program 03 — Session Tracking Using Cookies

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a Java Servlet program to implement sessions using Cookies.

## Concept and approach
Cookies are client-side values sent with later requests. Values can be modified by the client, so this is a visit counter, not secure authentication.

## Answer / source code
- [pom.xml](pom.xml)
- [src/main/java/lab/CookieServlet.java](src/main/java/lab/CookieServlet.java)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w11p03.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w11p03/cookies` (or the HTTPS URL when configured).

## Expected output / test cases
With cookies enabled, refresh changes 1 to 2; clearing the cookie resets the count.

## Result
The program demonstrates session tracking using cookies when executed as described.
