# Property Tax Calculator

A JavaFX desktop application that calculates a property's assessed value and
property tax. The county assesses property at 60% of its actual value and
charges $0.64 for every $100 of assessed value.

## Technologies

- Java 21
- JavaFX 21 (Controls and FXML)
- FXML for the interface and CSS for its appearance
- `BigDecimal` for monetary calculations

## Project structure

```text
src/
  main/
    java/com/propertytax/
      Main.java
      PropertyTaxController.java
      PropertyTaxCalculator.java
    resources/com/propertytax/
      property-tax-view.fxml
      styles.css


  test/java/com/propertytax/
    PropertyTaxCalculatorTest.java


out/                 Compiled .class files and copied resources
run.sh               Compile and run the application
```

`Main` starts JavaFX and loads the FXML and CSS. The FXML connects the controls
to `PropertyTaxController`, which validates input and displays the result.
`PropertyTaxCalculator` contains the separate calculation logic.

## Prerequisites

- JDK 21, including `javac` and `java`
- A locally installed JavaFX 21 SDK
- Bash on Linux

This is a non-modular application: application classes run from the classpath,
while JavaFX modules are loaded from the SDK module path. There is no
`module-info.java`.

Set `PATH_TO_FX` to the JavaFX SDK's `lib` directory (the directory containing
`javafx.controls.jar` and `javafx.fxml.jar`). For example:

```bash
export PATH_TO_FX="$HOME/javafx-sdk-21.0.6/lib"
```

Use the actual path where you installed the SDK.

## Run

From the project directory:

```bash
./run.sh
```

To compile and copy resources without opening the window:

```bash
./run.sh --compile-only
```

The script clears previous `.class` files from `out/`, compiles the Java
sources, copies FXML and CSS resources there, and launches the application.

## Manual compilation and execution

From the project directory, with `PATH_TO_FX` configured:

```bash
mkdir -p out
javac --release 21 \
  --module-path "$PATH_TO_FX" \
  --add-modules javafx.controls,javafx.fxml \
  -d out src/main/java/com/propertytax/*.java
cp -R src/main/resources/. out/
```

Run the compiled application with:

```bash
java --module-path "$PATH_TO_FX" \
  --add-modules javafx.controls,javafx.fxml \
  -cp out com.propertytax.Main
```

The compiler writes `.class` bytecode into `out/`, following the Java package
structure. The FXML and CSS files are copied into the same output directory.

## Calculation example

For an actual property value of `$10,000.00`:

- Assessment value: `$10,000.00 × 0.60 = $6,000.00`
- Property tax: `($6,000.00 ÷ 100) × $0.64 = $38.40`

Calculation checks can be run without JavaFX:

```bash
javac --release 21 -d out \
  src/main/java/com/propertytax/PropertyTaxCalculator.java \
  src/test/java/com/propertytax/PropertyTaxCalculatorTest.java
java -cp out com.propertytax.PropertyTaxCalculatorTest
```
