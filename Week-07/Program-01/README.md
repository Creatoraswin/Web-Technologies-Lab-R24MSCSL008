# Program 01 — Book XML with Internal DTD

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write an XML file displaying title, author name, ISBN, publisher, edition and price, and an internal DTD to validate it.

## Concept and approach
An internal DTD is declared in the DOCTYPE; #PCDATA represents parsed text. DTD does not enforce numeric ranges.

## Algorithm / implementation procedure

1. Declare allowed elements in the XML internal DTD subset.
2. supply book records in the prescribed order.
3. validate against the DTD.

## Answer / source code
- [`books.xml`](books.xml)

## How to execute
Open the XML in a browser to view its tree. Validate from this folder with `xmllint --noout --valid books.xml` (install libxml2 tools if needed). A browser alone does not guarantee DTD validation.

## Expected output / test cases
Validation succeeds. Removing publisher or changing the declared element order fails.


## Output preview

Actual XML validation result, formatted as a readable table.

![Program 01 — Book XML with Internal DTD output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html) · [Raw output](output.txt)

## Viva voce

**Q:** What does book+ mean in DTD?

**A:** One or more book elements.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates book xml with internal dtd when executed as described.
