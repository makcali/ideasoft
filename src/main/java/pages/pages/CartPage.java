package pages.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.base.BasePage;

import java.util.List;

/**
 * Cart Page Object
 * Contains locators and methods for shopping cart page interactions
 */
public class CartPage extends BasePage {

    // Locators
    private final By cartItemQuantity = By.xpath("//input[@data-selector='qty']");
    private final By productName = By.xpath("//div[@class='cart-item-name']//a");
    private final By totalPrice = By.xpath("//span[@data-selector='total-amount']");

    /**
     * Get product name
     */
    public String getProductName() {
        String name = getText(productName);
        logger.info("Product name: {}", name);
        return name;
    }


    /**
     * Get all cart items
     */
    public String getCartItems() {
        String itemSize = getAttribute(cartItemQuantity, "value");
        System.out.println("item size: " + itemSize);
        logger.info("Found {} items in cart", itemSize);
        return itemSize;
    }

    /**
     * Get cart item count
     */
    public int getCartItemCount() {
        return Integer.parseInt(getCartItems());
    }

    /**
     * Get quantity of first cart item
     */
    public int getFirstItemQuantity() {
        try {
            WebElement quantityElement = waitForElement(cartItemQuantity);
            String quantityValue = quantityElement.getAttribute("value");
            int quantity = Integer.parseInt(quantityValue);
            logger.info("First item quantity: {}", quantity);
            return quantity;
        } catch (Exception e) {
            logger.error("Failed to get first item quantity", e);
            return 0;
        }
    }

    /**
     * Get total price
     */
    public String getTotalPrice() {
        String price = getText(totalPrice);
        logger.info("Cart total price: {}", price);
        return price;
    }

    /**
     * Verify cart page is loaded
     */
    public boolean isCartPageLoaded() {
        return getCurrentUrl().contains("/sepet");
    }

    /**
     * Verify cart contains items
     */
    public boolean cartContainsItems(int itemCount) {
        return getCartItemCount() == itemCount;
    }
}