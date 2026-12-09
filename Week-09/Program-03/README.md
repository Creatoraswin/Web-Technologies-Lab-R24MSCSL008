# Program 03 — JavaBean Introspection

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write a JavaBean program to introspect a Bean.

## Concept and approach
Introspector analyzes standard JavaBean naming conventions to discover properties and methods.

## Algorithm / implementation procedure

1. Create a bean with public getters and setters.
2. call Introspector.getBeanInfo.
3. iterate property and method descriptors.

## Answer / source code
- [`Main.java`](Main.java)
- [`StudentBean.java`](StudentBean.java)

## How to execute
Run `javac StudentBean.java Main.java` then `java Main`.

## Expected output / test cases
Properties age (int) and name (String), getter/setter names and method names appear.


## Output preview

Actual Java execution/rendering, presented in a readable frame.

![Program 03 — JavaBean Introspection output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html) · [Raw output](output.txt)

## Viva voce

**Q:** How does introspection discover a property?

**A:** It recognizes standard JavaBean accessor naming conventions.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates javabean introspection when executed as described.
