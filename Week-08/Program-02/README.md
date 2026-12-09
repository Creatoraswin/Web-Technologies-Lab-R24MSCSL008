# Program 02 — Bookstore XML Schema

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create an XML document for a bookstore with book name, genre, author name, date of publishing and price. Write an XSD to validate it.

## Concept and approach
Use XML Schema built-in data types and restrictions to enforce structure and data values.

## Algorithm / implementation procedure

1. Define book elements and typed date/price values in an XSD.
2. construct bookstore XML.
3. validate both structure and datatypes.

## Answer / source code
- [`bookstore.xml`](bookstore.xml)
- [`bookstore.xsd`](bookstore.xsd)

## How to execute
From the program folder run `xmllint --noout --schema bookstore.xsd bookstore.xml`. The XML can also be viewed in a browser; schema validation requires a validator.

## Expected output / test cases
Validation succeeds; invalid dates, negative prices or missing author fail.


## Output preview

Actual XML validation result, formatted as a readable table.

![Program 02 — Bookstore XML Schema output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html) · [Raw output](output.txt)

## Viva voce

**Q:** How is XSD different from DTD?

**A:** XSD supports richer datatypes and constraints using XML syntax.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates bookstore xml schema when executed as described.
