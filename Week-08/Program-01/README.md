# Program 01 — Ship Order XML Schema

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create a schema for ship order with order person, ship to (colony, city, pin) and repeated item details (optional description, quantity, cost). OrderID must be a compulsory attribute.

## Concept and approach
XSD provides typed elements, required attributes and occurrence constraints. A six-digit Indian PIN and nonnegative cost are example restrictions.

## Algorithm / implementation procedure

1. Declare required OrderID and ship-to fields.
2. define item cardinality and optional description.
3. validate a multi-item order.

## Answer / source code
- [`shiporder.xml`](shiporder.xml)
- [`shiporder.xsd`](shiporder.xsd)

## How to execute
From the program folder run `xmllint --noout --schema shiporder.xsd shiporder.xml`. The XML can also be viewed in a browser; schema validation requires a validator.

## Expected output / test cases
Validation succeeds with two items; missing OrderID or quantity 0 fails.


## Output preview

Actual XML validation result, formatted as a readable table.

![Program 01 — Ship Order XML Schema output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html) · [Raw output](output.txt)

## Viva voce

**Q:** How does XSD represent an optional element?

**A:** Set minOccurs to 0.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates ship order xml schema when executed as described.
