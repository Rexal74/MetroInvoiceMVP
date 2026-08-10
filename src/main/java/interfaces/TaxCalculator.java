package interfaces;

import java.math.BigDecimal;

public interface TaxCalculator {

    BigDecimal calculateTax(BigDecimal baseAmount, Double taxRate);

    default BigDecimal calculateTotal(BigDecimal baseAmount, BigDecimal taxAmount){
        return baseAmount.add(taxAmount);
    }
}
