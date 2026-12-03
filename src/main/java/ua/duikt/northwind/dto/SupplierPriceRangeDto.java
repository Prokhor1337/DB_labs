package ua.duikt.northwind.dto;

import java.math.BigDecimal;

public class SupplierPriceRangeDto {
    private final Integer supplierId;
    private final String companyName;
    private final BigDecimal minPrice;
    private final BigDecimal maxPrice;

    public SupplierPriceRangeDto(Integer supplierId, String companyName, BigDecimal minPrice, BigDecimal maxPrice) {
        this.supplierId = supplierId;
        this.companyName = companyName;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    public Integer getSupplierId() { return supplierId; }
    public String getCompanyName() { return companyName; }
    public BigDecimal getMinPrice() { return minPrice; }
    public BigDecimal getMaxPrice() { return maxPrice; }
}
