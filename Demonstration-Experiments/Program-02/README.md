# Program 02 — MySQL Installation and Registration Table

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Install MySQL and create a table containing at least name, password, email-id and phone number to hold registration data.

## Concept and approach
Use a primary key, unique email and string phone number to preserve leading zeros. The password column is for a salted password hash, not plaintext; hashing and registration insert logic belong in the application. No live form-to-database integration is implied by this schema-only demonstration.

## Algorithm / implementation procedure

1. Install MySQL.
2. create the database and registration table.
3. enforce a unique email and ten-digit phone constraint.
4. inspect the schema with DESCRIBE.

## Answer / source code
- [`registration-form.html`](registration-form.html)
- [`registration.sql`](registration.sql)

## How to execute
1. Install MySQL Community Server 8.x and optionally MySQL Workbench. Configure a local server and administrator password.
2. Start MySQL, then connect with `mysql -u root -p` (or use Workbench).
3. Execute `registration.sql` using the Workbench SQL editor or `SOURCE registration.sql;` from the MySQL client in this folder.
4. Open the HTML file to view corresponding fields.

## Expected output / test cases
DESCRIBE shows id, name, password, email_id and phone_number. The empty SELECT result is expected until an application inserts users.


## Output preview

Illustrative expected output — Tomcat/MySQL execution is required to verify.

![Program 02 — MySQL Installation and Registration Table output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Why store a password hash rather than plaintext?

**A:** A suitable salted password hash makes stolen credential data harder to misuse.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates mysql installation and registration table when executed as described.
