# Program 01 — Ship Order XML Schema

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create a schema for ship order with order person, ship to (colony, city, pin) and repeated item details (optional description, quantity, cost). OrderID must be a compulsory attribute.

## Concept and approach
XSD provides typed elements, required attributes and occurrence constraints. A six-digit Indian PIN and nonnegative cost are example restrictions.

## Answer / source code
- [shiporder.xml](shiporder.xml)
- [shiporder.xsd](shiporder.xsd)

## How to execute
From the program folder run `xmllint --noout --schema shiporder.xsd shiporder.xml`. The XML can also be viewed in a browser; schema validation requires a validator.

## Expected output / test cases
Validation succeeds with two items; missing OrderID or quantity 0 fails.

## Result
The program demonstrates ship order xml schema when executed as described.
