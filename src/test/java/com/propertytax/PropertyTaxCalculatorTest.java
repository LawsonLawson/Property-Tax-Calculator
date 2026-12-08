package com.propertytax;

import java.math.BigDecimal;

public final class PropertyTaxCalculatorTest {
    private static final PropertyTaxCalculator CALCULATOR =
            new PropertyTaxCalculator();

    private PropertyTaxCalculatorTest() {
    }

    public static void main(String[] args) {
        checksRequiredExamples();
        checksZeroAndDecimalValues();
        checksInvalidValues();

        System.out.println("All property tax calculation checks passed.");
    }

    private static void checksRequiredExamples() {
        assertCalculation("10000.00", "6000.00", "38.40");
        assertCalculation("20000.00", "12000.00", "76.80");
        assertCalculation("50000.00", "30000.00", "192.00");
        assertCalculation("100000.00", "60000.00", "384.00");
    }

    private static void checksZeroAndDecimalValues() {
        assertCalculation("0", "0.00", "0.00");
        assertCalculation("12500.50", "7500.30", "48.00");
        assertCalculation("123.45", "74.07", "0.47");
    }

    private static void checksInvalidValues() {
        expectInvalidValue(new BigDecimal("-1.00"));
        expectInvalidValue(null);
        expectInvalidValue(new BigDecimal("1000000000000001"));
    }

    private static void assertCalculation(
            String actual, String assessment, String tax) {
        BigDecimal actualValue = new BigDecimal(actual);
        assertEquals(new BigDecimal(assessment),
                CALCULATOR.calculateAssessmentValue(actualValue));
        assertEquals(new BigDecimal(tax),
                CALCULATOR.calculatePropertyTax(actualValue));
    }

    private static void assertEquals(BigDecimal expected, BigDecimal actual) {
        if (expected.compareTo(actual) != 0) {
            throw new AssertionError(
                    "Expected " + expected + " but got " + actual);
        }
    }

    private static void expectInvalidValue(BigDecimal value) {
        try {
            CALCULATOR.calculateAssessmentValue(value);
        } catch (IllegalArgumentException exception) {
            return;
        }

        throw new AssertionError("Expected the value to be rejected: " + value);
    }
}
