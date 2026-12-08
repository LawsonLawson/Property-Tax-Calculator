# Property Tax Calculator Presentation Guide

## Group members

- Israel Pascal Lawson - 2425404880
- Nii Dromor Abbeyquaye - 2425400485
- Michael Terrence Dawson-Otoo - 4221231016
- Lisette Elorm Dika - 2425400922

## 1. Introduction

This application calculates property tax from a property value entered by the
user. It demonstrates Java, JavaFX, FXML, CSS, and `BigDecimal`.

## 2. Problem statement

The actual property value is assessed at 60%. The tax is $0.64 for every $100
of that assessed value.

## 3. Why JavaFX

JavaFX is a desktop GUI framework for Java. It supports windows, controls,
layouts, styling, and event handling while keeping the UI separate from
calculation logic.

## 4. JavaFX concepts

`Application` represents the program lifecycle. `Stage` is the main window and
`Scene` contains the visible interface. Controls include `TextField`, `Label`,
and `Button`.

## 5. FXML

FXML is an XML description of the interface. It defines layouts and controls,
and `fx:id` connects controls to fields in the controller.

## 6. CSS

CSS in `styles.css` controls colors, fonts, borders, spacing, and button states.
This keeps visual design separate from Java behavior.

## 7. Java classes

- `Main.java` loads FXML and CSS, creates the window, and launches JavaFX.
- `PropertyTaxCalculator.java` contains the financial formulas and validation.
- `PropertyTaxController.java` handles button actions and displays results.

## 8. Formulas

The assessment formula is `actualValue x 0.60`. The property tax formula is
`(assessmentValue / 100) x 0.64`.

## 9. Event handling

The Calculate button has `onAction="#calculateTax"` in FXML. JavaFX invokes
the matching controller method when the button is pressed.

## 10. BigDecimal

`BigDecimal` avoids binary floating-point errors in monetary calculations.
Results use two decimal places and `HALF_UP` rounding.

## 11. Input validation

The application rejects empty input, text, negative values, and unreasonably
large values. Invalid entries clear stale results and display a message.

## 12. Compiling and running

The project has no build tool. Set `PATH_TO_FX` to the JavaFX SDK's `lib`
directory, then run `./run.sh`. The script uses `javac` to compile the source
and `java` to launch it. `./run.sh --compile-only` compiles without opening
the application.

## 13. Demonstration

Enter `10000.00`, then select Calculate Tax. The expected assessment and tax
are $6,000.00 and $38.40. Select Clear to reset the interface.

## 14. Possible lecturer questions
