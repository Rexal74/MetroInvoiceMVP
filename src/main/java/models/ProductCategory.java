package models;

public class ProductCategory {
    private Integer categoryId;
    private String categoryName;
    private double taxRate;
    private boolean isActive;

    public ProductCategory(String categoryName, double taxRate, boolean isActive){
        this.categoryId = null;
        this.categoryName = categoryName;
        this.taxRate = taxRate;
        this.isActive = isActive;
    }

    public ProductCategory(Integer categoryId, String categoryName, double taxRate, boolean isActive){
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.taxRate = taxRate;
        this.isActive = isActive;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
