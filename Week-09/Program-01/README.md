# Program 01 — Red Rectangle JavaBean

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Create a JavaBean to display a red color rectangle.

## Concept and approach
A reusable visual JavaBean has a public no-argument constructor. JPanel is serializable and paintComponent renders its graphics.

## Algorithm / implementation procedure

1. Extend JPanel.
2. override paintComponent.
3. call super, set red and fill a rectangle based on component size.
4. place the bean inside a frame.

## Answer / source code
- [`Main.java`](Main.java)
- [`RectangleBean.java`](RectangleBean.java)

## How to execute
In this folder run `javac RectangleBean.java Main.java`, then `java Main` on a desktop with a graphical environment.

## Expected output / test cases
A window contains a filled red rectangle.


## Output preview

Actual Java execution/rendering, presented in a readable frame.

![Program 01 — Red Rectangle JavaBean output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Why call super.paintComponent?

**A:** It lets Swing clear and paint the component background correctly.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates red rectangle javabean when executed as described.
