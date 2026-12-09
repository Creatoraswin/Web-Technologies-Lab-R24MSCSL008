# Program 01 — Registration Form Validation

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write JavaScript to validate the Registration page: first name must contain only alphabets and at least 6 characters; password at least 6 characters; email must follow name@domain.com; mobile number exactly 10 digits; last name and address must not be empty.

## Concept and approach
Use regular expressions and length checks; show all errors with DOM textContent. Client validation is not a substitute for server validation.

## Algorithm / implementation procedure

1. Read six form fields.
2. validate first name, password, email, mobile, last name and address.
3. display all failed rules and the pass count.

## Answer / source code
- [`index.html`](index.html)
- [`lab.css`](lab.css)
- [`script.js`](script.js)

## How to execute
Open `index.html` in a web browser.

## Expected output / test cases
Aswini, Kumar, sample123, student@example.com, 9876543210 and a nonempty address → Registration validated. A 5-character first name, malformed email or short mobile number → corresponding error.


## Output preview

Browser-rendered example using the supplied source and sample input.

![Program 01 — Registration Form Validation output](output.png)

[Open full-size output](output.png)

## Viva voce

**Q:** Is client-side validation sufficient for a real registration system?

**A:** No. A server must independently validate all submitted data.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates registration form validation when executed as described.
