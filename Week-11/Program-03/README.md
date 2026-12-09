# Program 03 — Session Tracking Using Cookies

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Implement a Java Servlet program to implement sessions using Cookies.

## Concept and approach
Cookies are client-side values sent with later requests. Values can be modified by the client, so this is a visit counter, not secure authentication.

## Algorithm / implementation procedure

1. Read the labVisits cookie.
2. parse and bound its value.
3. increment it.
4. send a new cookie with path and expiry.
5. refresh to verify.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/CookieServlet.java`](src/main/java/lab/CookieServlet.java)
- [`src/main/java/lab/LabPage.java`](src/main/java/lab/LabPage.java)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute

1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/w11p03.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/w11p03/cookies` (or the HTTPS URL when configured).

## Expected output / test cases
With cookies enabled, refresh changes 1 to 2; clearing the cookie resets the count.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 03 — Session Tracking Using Cookies output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Does a visit-count cookie prove user identity?

**A:** No; the client can manipulate ordinary cookie values.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates session tracking using cookies when executed as described.
