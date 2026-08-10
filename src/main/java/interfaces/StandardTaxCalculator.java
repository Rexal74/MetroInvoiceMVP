package interfaces;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardTaxCalculator  implements TaxCalculator {

    @Override
    public BigDecimal calculateTax(BigDecimal baseAmount, Double taxRate){

        BigDecimal rateBigDecimal = BigDecimal.valueOf(taxRate);
        return baseAmount.multiply(rateBigDecimal).setScale(2, RoundingMode.HALF_UP);
    }
}
