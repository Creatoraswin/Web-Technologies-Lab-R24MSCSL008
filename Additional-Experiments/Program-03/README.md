# Program 03 — JSP Authentication with Sessions and Cookies

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Design a secure user authentication system using JSP, incorporating sessions and cookies for user management.

## Concept and approach
A servlet controller and JSP views demonstrate salted PBKDF2 password verification, session ID rotation, CSRF protection, HTTPS-only HttpOnly SameSite cookies and logout. This is a single-account local lab, not production authentication; it lacks persistent accounts, distributed throttling, recovery and MFA.

## Algorithm / implementation procedure

1. Configure a demo account and HTTPS.
2. hash passwords using PBKDF2.
3. verify CSRF and credentials.
4. rotate the session ID.
5. invalidate on logout.

## Answer / source code
- [`pom.xml`](pom.xml)
- [`src/main/java/lab/AuthServlet.java`](src/main/java/lab/AuthServlet.java)
- [`src/main/webapp/META-INF/context.xml`](src/main/webapp/META-INF/context.xml)
- [`src/main/webapp/WEB-INF/home.jsp`](src/main/webapp/WEB-INF/home.jsp)
- [`src/main/webapp/WEB-INF/login.jsp`](src/main/webapp/WEB-INF/login.jsp)
- [`src/main/webapp/WEB-INF/web.xml`](src/main/webapp/WEB-INF/web.xml)
- [`src/main/webapp/lab.css`](src/main/webapp/lab.css)

## How to execute
Set `LAB_AUTH_USER` (3–40 letters/digits/underscore) and `LAB_AUTH_PASSWORD` (12–128 characters) before starting Tomcat. Configure local HTTPS as described in SETUP.md; use `https://localhost:8443/additionalp03/auth` instead of the HTTP example. Use only test credentials.
1. Install JDK 17, Maven and Apache Tomcat 10.1 (see [SETUP.md](../../SETUP.md)).
2. Run `mvn clean package` in this program folder.
3. Copy `target/additionalp03.war` to Tomcat's `webapps` folder and start Tomcat.
4. Open `http://localhost:8080/additionalp03/auth` (or the HTTPS URL when configured).

## Expected output / test cases
Valid configured credentials → protected home; wrong credentials → error; logout → login screen; missing CSRF token → 403; HTTP → 403.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 03 — JSP Authentication with Sessions and Cookies output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Why rotate the session ID after login?

**A:** To reduce session fixation risk.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates jsp authentication with sessions and cookies when executed as described.
