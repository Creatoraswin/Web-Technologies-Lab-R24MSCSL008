# Setup and execution guide

[Main index](README.md)

## Required software

| Weeks | Software |
|---|---|
| 1–6 | Modern browser and text editor (e.g., VS Code) |
| 7–8 | XML viewer and validator, e.g., libxml2 `xmllint` or an IDE with XML validation |
| 9 | JDK 17 and desktop graphical environment |
| 10–12 / additional | JDK 17, Apache Maven 3.9.x, Apache Tomcat 10.1.x |
| Database experiments | MySQL Community Server 8.x, optional Workbench |

Official downloads: [JDK](https://adoptium.net/), [Maven](https://maven.apache.org/download.cgi), [Tomcat 10](https://tomcat.apache.org/download-10.cgi), [MySQL](https://dev.mysql.com/downloads/mysql/). Use maintained patch releases within the selected versions. Servlet examples are Jakarta-based; Tomcat 9 uses a different namespace and is not compatible without changes.

## HTML, CSS and JavaScript

Open each `index.html` in a browser. Keep linked JS, CSS and images in their original locations. Optionally use VS Code Live Server or run `python -m http.server 8000` from the repository root and open `http://localhost:8000/Week-01/Program-01/`. This static server does not run JSP or servlets.

## XML / DTD / XSD

Install a validator. The program READMEs show exact `xmllint` commands. On Windows use WSL, a compatible XML IDE or another libxml2 installation. Validate only trusted local documents; a browser displaying XML does not mean validation succeeded. Test an invalid copy by removing a required element or attribute.

## JavaBeans

Check `java -version` and `javac -version`. Navigate to the numbered program directory. Compile the two files listed in its README and run `java Main`. The visual beans require a desktop; the introspection example is console-based.

## Servlets and JSP (Windows and Linux)

1. Install JDK 17, set `JAVA_HOME` to the JDK directory, and add its `bin` to PATH.
2. Install Maven, add its `bin` to PATH, verify with `mvn -version`.
3. Extract Tomcat 10.1 to a local folder. Do not expose this lab server to the internet.
4. In each program directory containing `pom.xml`, run `mvn clean package`. Maven needs internet access the first time to fetch dependencies.
5. Copy the generated WAR in `target/` to Tomcat `webapps/`. Start Tomcat using `bin\catalina.bat run` on Windows or `bin/catalina.sh run` on Linux/macOS. Use the exact URL in the program README.
6. To redeploy, stop Tomcat, replace the WAR, remove the old expanded app if needed, then restart. Use the console/logs for build or runtime errors.

## MySQL JDBC

Install and start MySQL; execute the additional experiment's `database.sql`. Create a restricted local user, for example using a MySQL admin account with a unique password:

```sql
CREATE USER 'lab_reader'@'localhost' IDENTIFIED BY 'REPLACE_WITH_UNIQUE_LOCAL_PASSWORD';
GRANT SELECT ON webtech_lab.books TO 'lab_reader'@'localhost';
```

On Windows PowerShell, set variables in the same shell used to start Tomcat (replace the placeholder password):

```powershell
$env:LAB_DB_URL = 'jdbc:mysql://localhost:3306/webtech_lab'
$env:LAB_DB_USER = 'lab_reader'
$env:LAB_DB_PASSWORD = 'REPLACE_WITH_UNIQUE_LOCAL_PASSWORD'
```

On Linux/macOS use `export LAB_DB_URL='jdbc:mysql://localhost:3306/webtech_lab'` and similarly export the user/password. Do not commit secrets or logs. For remote databases configure verified TLS and an appropriately restricted account.

## HTTPS for the JSP authentication lab

The authentication exercise intentionally requires HTTPS. For a local teaching server, create a test certificate using JDK keytool. From the Tomcat installation folder run:

```text
keytool -genkeypair -alias lab -keyalg RSA -keysize 2048 -storetype PKCS12 -keystore conf/lab.p12 -validity 30 -ext SAN=dns:localhost,ip:127.0.0.1 -dname "CN=localhost"
```

Choose a unique local keystore password when prompted. Inside the `<Service name="Catalina">` element of Tomcat `conf/server.xml`, add an HTTPS connector (or edit an existing one; do not duplicate port 8443):

```xml
<Connector port="8443" protocol="org.apache.coyote.http11.Http11NioProtocol" SSLEnabled="true">
  <SSLHostConfig>
    <Certificate certificateKeystoreFile="conf/lab.p12"
                 certificateKeystorePassword="REPLACE_WITH_KEYSTORE_PASSWORD"
                 certificateKeystoreType="PKCS12" type="RSA" />
  </SSLHostConfig>
</Connector>
```

Trust the local certificate in your test environment using the operating system/browser certificate trust settings, or use a locally trusted development certificate. Never disable certificate verification globally. Set the following variables before starting Tomcat (example placeholders; choose your own values):

```powershell
$env:LAB_AUTH_USER = 'lab_student'
$env:LAB_AUTH_PASSWORD = 'REPLACE_WITH_UNIQUE_TEST_PASSWORD'
```

Deploy the WAR and visit `https://localhost:8443/additionalp03/auth`. Log in, refresh, log out and verify the secure cookie attributes in browser developer tools. Never publish this lab as a real authentication system. Production needs persistent account management, rate limiting across sessions, monitoring, recovery, and appropriate deployment security.

## GitHub upload

Create an empty repository on GitHub named `Web-Technologies-Lab` (do not initialize it with another README). In the extracted repository folder:

```bash
git init
git add .
git commit -m "Add complete Web Technologies lab programs"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/Web-Technologies-Lab.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub account. If Git requests identity, set `git config user.name` and `git config user.email` first. GitHub renders Markdown navigation and displays source code; GitHub Pages can host static HTML but cannot execute Java servlets, JSP or MySQL. Run these locally on Tomcat/MySQL.
