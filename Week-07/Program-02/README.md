# Program 02 — Student XML with External DTD

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write an XML file displaying student information with element types, attributes (specifiers and data types), and interrelationships. Write an external DTD to validate it.

## Concept and approach
Demonstrates text, element-only, empty, mixed and ANY content; sequence, choice, repetition and optionality; ID, IDREF, CDATA, NMTOKEN(S), enumeration, required, implied, fixed and default attributes.

## Answer / source code
- [students.xml](students.xml)
- [students.dtd](students.dtd)

## How to execute
Open the XML in a browser to view its tree. Validate from this folder with `xmllint --noout --valid students.xml` (install libxml2 tools if needed). A browser alone does not guarantee DTD validation.

## Expected output / test cases
Valid XML; duplicate IDs, unknown mentor ID or missing required code fail validation.

## Result
The program demonstrates student xml with external dtd when executed as described.
