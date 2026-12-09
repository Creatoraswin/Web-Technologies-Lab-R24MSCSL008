# Program 02 — Student XML with External DTD

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write an XML file displaying student information with element types, attributes (specifiers and data types), and interrelationships. Write an external DTD to validate it.

## Concept and approach
Demonstrates text, element-only, empty, mixed and ANY content; sequence, choice, repetition and optionality; ID, IDREF, CDATA, NMTOKEN(S), enumeration, required, implied, fixed and default attributes.

## Algorithm / implementation procedure

1. Declare element types and attributes in students.dtd.
2. reference it from students.xml.
3. validate IDs, references and structure.

## Answer / source code
- [`students.dtd`](students.dtd)
- [`students.xml`](students.xml)

## How to execute
Open the XML in a browser to view its tree. Validate from this folder with `xmllint --noout --valid students.xml` (install libxml2 tools if needed). A browser alone does not guarantee DTD validation.

## Expected output / test cases
Valid XML; duplicate IDs, unknown mentor ID or missing required code fail validation.


## Output preview

Actual XML validation result, formatted as a readable table.

![Program 02 — Student XML with External DTD output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html) · [Raw output](output.txt)

## Viva voce

**Q:** What is IDREF?

**A:** An attribute referencing an existing ID in the document.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates student xml with external dtd when executed as described.
