package interfaces;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardTaxCalculator  implements TaxCalculator {

    @Override
    public BigDecimal calculateTax(BigDecimal baseAmount, BigDecimal taxRate){

        return baseAmount.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
    }
}
