# Program 02 — Bookstore XML Schema

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create an XML document for a bookstore with book name, genre, author name, date of publishing and price. Write an XSD to validate it.

## Concept and approach
Use XML Schema built-in data types and restrictions to enforce structure and data values.

## Answer / source code
- [bookstore.xml](bookstore.xml)
- [bookstore.xsd](bookstore.xsd)

## How to execute
From the program folder run `xmllint --noout --schema bookstore.xsd bookstore.xml`. The XML can also be viewed in a browser; schema validation requires a validator.

## Expected output / test cases
Validation succeeds; invalid dates, negative prices or missing author fail.

## Result
The program demonstrates bookstore xml schema when executed as described.
