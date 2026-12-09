# Program 02 — Time Table

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write an HTML Program to display the Time Table using table tag.

## Concept and approach
table, tr, th and td represent tables, rows, headers and cells. rowspan and colspan merge cells. The schedule is example data, not the official timetable.

## Algorithm / implementation procedure

1. Create table headers, caption and body.
2. merge lunch cells using rowspan.
3. merge lab hours using colspan.

## Answer / source code
- [`index.html`](index.html)
- [`lab.css`](lab.css)

## How to execute
Open `index.html` in a web browser.

## Expected output / test cases
A five-day timetable with merged lunch and lab cells appears.


## Output preview

Browser-rendered example using the supplied source and sample input.

![Program 02 — Time Table output](output.png)

[Open full-size output](output.png)

## Viva voce

**Q:** What is the difference between rowspan and colspan?

**A:** They span rows and columns respectively.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates time table when executed as described.

> `lab.css` is an optional presentation layer. The experiment focuses on the specified HTML tags; remove the stylesheet link to inspect unstyled HTML.
