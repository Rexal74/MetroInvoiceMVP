package interfaces;

import java.math.BigDecimal;

public interface TaxCalculator {

    BigDecimal calculateTax(BigDecimal baseAmount, Double taxRate);

    default BigDecimal calculateTotal(BigDecimal baseAmount, BigDecimal taxAmount){
        if(baseAmount == null || taxAmount == null){
            return BigDecimal.ZERO;
        }
        return baseAmount.add(taxAmount);
    }

    BigDecimal calculateLineTotal(BigDecimal baseAmount, Double taxRate, BigDecimal quantity);
}
