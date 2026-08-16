package services;
import dao.CustomerProductPriceDAO;
import dao.ProductPriceDAO;

import java.math.BigDecimal;


public class PricingService {
    private final CustomerProductPriceDAO customerProductPriceDao;
    private final ProductPriceDAO productPriceDao;

    public PricingService(CustomerProductPriceDAO customerProductPriceDao, ProductPriceDAO productPriceDao){
        this.customerProductPriceDao = customerProductPriceDao;
        this.productPriceDao = productPriceDao;
    }

    public BigDecimal ResolveProductPrice( String productId, String customerId, Integer storeId){
        BigDecimal individualPrice = customerProductPriceDao.getCustomerProductPriceById(productId, customerId, storeId)
                                                             .getCustomerUnitPrice();
        BigDecimal standardPrice = productPriceDao.getProductPriceById(productId, storeId)
                                                  .getUnitSellingPrice();

        if(individualPrice == null){
            System.out.println("No negoitated price found. Using standard price: $" + standardPrice);

            return standardPrice;
        }

        if(individualPrice.compareTo(standardPrice) < 0){
            System.out.println("Applying best price: Negotiated price is cheaper: $" + individualPrice);
            return individualPrice;
        } else {
            System.out.println("Applying best price: standard price is cheaper: $" + standardPrice);
            return standardPrice;
        }

    }

}
