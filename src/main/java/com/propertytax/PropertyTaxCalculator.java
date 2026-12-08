package com.propertytax;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PropertyTaxCalculator {
    private static final BigDecimal ASSESSMENT_RATE = new BigDecimal("0.60");
    private static final BigDecimal TAX_RATE_PER_100 = new BigDecimal("0.64");
    private static final BigDecimal HUNDRED = new BigDecimal("100");
    private static final int MONEY_SCALE = 2;
    private static final BigDecimal MAX_PROPERTY_VALUE =
            new BigDecimal("1000000000000000");

    public BigDecimal calculateAssessmentValue(BigDecimal actualPropertyValue) {
        validate(actualPropertyValue);
        BigDecimal result = actualPropertyValue.multiply(ASSESSMENT_RATE);
        return roundMoney(result);
    }

    public BigDecimal calculatePropertyTax(BigDecimal actualPropertyValue) {
        validate(actualPropertyValue);
        BigDecimal assessmentValue = calculateAssessmentValue(actualPropertyValue);
        BigDecimal result = assessmentValue
                .divide(HUNDRED, MONEY_SCALE, RoundingMode.HALF_UP)
                .multiply(TAX_RATE_PER_100);
        return roundMoney(result);
    }

    public void validate(BigDecimal actualPropertyValue) {
        if (actualPropertyValue == null) {
            throw new IllegalArgumentException("Enter a property value.");
        }
        if (actualPropertyValue.signum() < 0) {
            throw new IllegalArgumentException("Property value cannot be negative.");
        }
        if (actualPropertyValue.compareTo(MAX_PROPERTY_VALUE) > 0) {
            throw new IllegalArgumentException(
                    "Property value is too large. Enter a value below $1 quadrillion.");
        }
    }

    public BigDecimal roundMoney(BigDecimal amount) {
        return amount.setScale(MONEY_SCALE, RoundingMode.HALF_UP);
    }
}
