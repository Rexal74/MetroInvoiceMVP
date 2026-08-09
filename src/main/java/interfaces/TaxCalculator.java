package interfaces;

import java.math.BigDecimal;

public interface TaxCalculator {

    BigDecimal calculateTax(BigDecimal baseAmount, BigDecimal taxRate);

    default BigDecimal calculateTotal(BigDecimal baseAmount, BigDecimal taxAmount){
        return baseAmount.add(taxAmount);
    }
}
