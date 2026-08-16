package services;

import interfaces.TaxCalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardTaxCalculator implements TaxCalculator {

    @Override
    public BigDecimal calculateTax(BigDecimal baseAmount, Double taxRate) {
        if (baseAmount == null || taxRate == null) {
            return BigDecimal.ZERO;
        }

        if (baseAmount.compareTo(BigDecimal.ZERO) < 0 || taxRate < 0.0) {
            throw new IllegalArgumentException("FATAL: Base amount and tax rate cannot be negative!");
        }

        BigDecimal safeTaxRate = BigDecimal.valueOf(taxRate);
        return baseAmount.multiply(safeTaxRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateLineTotal(BigDecimal unitPrice, Double taxRate, BigDecimal quantity) {
        if (unitPrice == null || taxRate == null || quantity == null) {
            return BigDecimal.ZERO;
        }

        if (unitPrice.compareTo(BigDecimal.ZERO) < 0 || taxRate < 0.0 || quantity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("FATAL: Inputs cannot be negative, and quantity must be greater than 0!");
        }

        BigDecimal baseTotal = unitPrice.multiply(quantity).setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalTax = this.calculateTax(baseTotal, taxRate);

        return this.calculateTotal(baseTotal, totalTax);
    }
}