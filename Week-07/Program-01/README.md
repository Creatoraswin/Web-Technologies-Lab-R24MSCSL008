# Program 01 — Book XML with Internal DTD

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write an XML file displaying title, author name, ISBN, publisher, edition and price, and an internal DTD to validate it.

## Concept and approach
An internal DTD is declared in the DOCTYPE; #PCDATA represents parsed text. DTD does not enforce numeric ranges.

## Answer / source code
- [books.xml](books.xml)

## How to execute
Open the XML in a browser to view its tree. Validate from this folder with `xmllint --noout --valid books.xml` (install libxml2 tools if needed). A browser alone does not guarantee DTD validation.

## Expected output / test cases
Validation succeeds. Removing publisher or changing the declared element order fails.

## Result
The program demonstrates book xml with internal dtd when executed as described.
