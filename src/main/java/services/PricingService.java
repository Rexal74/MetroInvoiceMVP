package services;
import dao.CustomerProductPriceDAO;
import dao.ProductPriceDAO;
import models.CustomerProductPrice;
import models.ProductPrice;

import java.math.BigDecimal;


public class PricingService {
    private final CustomerProductPriceDAO customerProductPriceDao;
    private final ProductPriceDAO productPriceDao;

    public PricingService(CustomerProductPriceDAO customerProductPriceDao, ProductPriceDAO productPriceDao){
        this.customerProductPriceDao = customerProductPriceDao;
        this.productPriceDao = productPriceDao;
    }

    public BigDecimal ResolveProductPrice( String productId, String customerId, Integer storeId){
        CustomerProductPrice individualPrice = customerProductPriceDao.getCustomerProductPriceById(productId,
                                                                                                   customerId, storeId);
        ProductPrice standardPrice = productPriceDao.getProductPriceById(productId, storeId);

        if(individualPrice == null || individualPrice.getCustomerUnitPrice() == null){
            System.out.println("No negoitated price found. Using standard price: $" + standardPrice);

            return standardPrice.getUnitSellingPrice();
        }

        if(individualPrice.getCustomerUnitPrice().compareTo(standardPrice.getUnitSellingPrice()) < 0){
            System.out.println("Applying best price: Negotiated price is cheaper: $" + individualPrice);
            return individualPrice.getCustomerUnitPrice();
        } else {
            System.out.println("Applying best price: standard price is cheaper: $" + standardPrice);
            return standardPrice.getUnitSellingPrice();
        }

    }

}
