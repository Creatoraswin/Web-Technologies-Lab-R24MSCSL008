# Program 01 — Registration Form Validation

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write JavaScript to validate the Registration page: first name must contain only alphabets and at least 6 characters; password at least 6 characters; email must follow name@domain.com; mobile number exactly 10 digits; last name and address must not be empty.

## Concept and approach
Use regular expressions and length checks; show all errors with DOM textContent. Client validation is not a substitute for server validation.

## Answer / source code
- [index.html](index.html)
- [script.js](script.js)

## How to execute
Open `index.html` in a web browser.

## Expected output / test cases
Aswini, Kumar, sample123, student@example.com, 9876543210 and a nonempty address → Registration validated. A 5-character first name, malformed email or short mobile number → corresponding error.

## Result
The program demonstrates registration form validation when executed as described.
