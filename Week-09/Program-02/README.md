# Program 02 — Mouse Press Color JavaBean

[Week / section index](../README.md) · [Main index](../../README.md)

## Question / Aim
Write a JavaBean program to change the color of bean based on the mouse press.

## Concept and approach
MouseListener handles events; getter and setter expose a bound bean property.

## Algorithm / implementation procedure

1. Store the bean color as a property.
2. register a mouse listener.
3. change color in the setter.
4. fire a property change and repaint.

## Answer / source code
- [`ColorBean.java`](ColorBean.java)
- [`Main.java`](Main.java)

## How to execute
Run `javac ColorBean.java Main.java` and `java Main`. Click inside the panel.

## Expected output / test cases
Red rectangle turns blue on first click and red on the next.


## Output preview

Actual Java execution/rendering, presented in a readable frame.

![Program 02 — Mouse Press Color JavaBean output](output.png)

[Open full-size output](output.png) · [Open formatted preview](output-preview.html)

## Viva voce

**Q:** Why call repaint after updating a property?

**A:** It schedules rendering with the updated property state.

## Practice task

Repeat the experiment with different sample values or content. Compare the result with the stated test cases and explain which part of the source produced the change.

## Result
The program demonstrates mouse press color javabean when executed as described.
