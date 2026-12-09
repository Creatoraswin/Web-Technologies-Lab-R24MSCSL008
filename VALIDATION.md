# Enhanced edition validation

- 38 experiments and 38 primary output images present.
- 584 local Markdown links resolve.
- All JavaScript files passed `node --check`.
- 17 browser-based primary experiment pages rendered with Chromium; local assets were embedded in the capture session because direct local navigation was blocked. Interactive checks included form submission, all three dialogs, prime, Armstrong, linear search and registration validation.
- All 4 XML instances validated successfully against their DTD/XSD using lxml.
- All 3 JavaBean experiments compiled; two components were painted off-screen (including a simulated mouse press) and introspection was executed.
- 14 Servlet/JSP/MySQL output images are illustrative expected results, not captured server/database executions. Tomcat 10.1 and MySQL integration still require local execution.
- Mobile layouts use responsive CSS, but a comprehensive device-by-device test was not performed.
- The HTML-only bookstore is deliberately not CSS-styled. The first three weeks include a removable presentation stylesheet; the core HTML tags remain visible in source.
