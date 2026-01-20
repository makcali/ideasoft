package models;

import lombok.Builder;
import lombok.Data;

/**
 * Product Information Model
 * Uses Lombok @Builder for fluent object creation
 */
@Data
@Builder
public class ProductInfo {

    private String name;
    private String price;

    /**
     * Get price without currency
     */
    public String getPriceValue() {
        return price.replace("TL", "").replace("₺", "").trim();
    }

    /**
     * Get price as double
     */
    public double getPriceAsDouble() {
        String priceValue = getPriceValue();
        String normalized = priceValue.replace(",", ".");
        return Double.parseDouble(normalized);
    }

    /**
     * Calculate total price for quantity
     */
    public String calculateTotalPrice(int quantity) {
        double unitPrice = getPriceAsDouble();
        double total = quantity * unitPrice;
        return String.format("%.2f TL", total).replace(".", ",");
    }

}