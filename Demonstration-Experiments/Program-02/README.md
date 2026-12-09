# Program 02 — MySQL Installation and Registration Table

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Install MySQL and create a table containing at least name, password, email-id and phone number to hold registration data.

## Concept and approach
Use a primary key, unique email and string phone number to preserve leading zeros. The password column is for a salted password hash, not plaintext; hashing and registration insert logic belong in the application. No live form-to-database integration is implied by this schema-only demonstration.

## Answer / source code
- [registration.sql](registration.sql)
- [registration-form.html](registration-form.html)

## How to execute
1. Install MySQL Community Server 8.x and optionally MySQL Workbench. Configure a local server and administrator password.
2. Start MySQL, then connect with `mysql -u root -p` (or use Workbench).
3. Execute `registration.sql` using the Workbench SQL editor or `SOURCE registration.sql;` from the MySQL client in this folder.
4. Open the HTML file to view corresponding fields.

## Expected output / test cases
DESCRIBE shows id, name, password, email_id and phone_number. The empty SELECT result is expected until an application inserts users.

## Result
The program demonstrates mysql installation and registration table when executed as described.
