# Validation report

[Main index](README.md)

- All 38 program folders have a README and source files.
- JavaScript files were syntax-checked with Node.js; prime, Armstrong and linear-search algorithms were tested with example cases.
- Both DTD examples and both XSD examples were validated with lxml. All XML files were checked for well-formedness.
- All three JavaBean examples were compiled; the introspection console example was executed successfully. The graphical examples were not opened in a desktop window.
- Local Markdown and HTML asset/navigation links were checked for existence.
- Maven/Tomcat 10.1 and MySQL are not available in the validation environment. Servlet/JSP WAR builds, live HTTP interactions, HTTPS authentication and database execution remain unverified; follow SETUP.md and each program's expected output to test locally.
- Browser interactions, visual rendering and form behavior have not been manually tested. Expected outputs are teaching examples, not screenshots of actual runs.
