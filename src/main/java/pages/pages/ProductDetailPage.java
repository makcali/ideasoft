package pages.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.base.BasePage;
import utils.WaitHelper;

/**
 * Product Detail Page Object
 * Contains locators and methods for product detail page interactions
 */
public class ProductDetailPage extends BasePage {

    // Locators
    private final By productName = By.xpath("//div[@class='product-title']/h1");
    private final By productPrice = By.xpath("//div[@class='product-price-old']");
    private final By quantityInput = By.id("qty-input");
    private final By increaseQuantityButton = By.xpath("//a[@data-selector='increase-qty']");
    private final By decreaseQuantityButton = By.xpath("//a[@data-selector='decrease-qty']");
    private final By addToCartButton = By.xpath("//div[@class='product-buttons-row']//a");
    private final By successMessage = By.xpath("//*[contains(text(), 'SEPETİNİZE EKLENMİŞTİR') or contains(text(), 'sepetinize eklenmiştir')]");
    private final By cartIcon = By.xpath("//a[@href='/sepet']");

    /**
     * Get product name
     */
    public String getProductName() {
        String name = getText(productName);
        logger.info("Product name: {}", name);
        return name;
    }

    /**
     * Get product price
     */
    public String getProductPrice() {
        String price = getText(productPrice);
        logger.info("Product price: {}", price);
        return price;
    }

    /**
     * Set product quantity using input field
     */
    public ProductDetailPage setQuantity(int quantity) {
        try {
            WebElement quantityField = waitForElement(quantityInput);
            quantityField.clear();
            quantityField.sendKeys(String.valueOf(quantity));
            logger.info("Set product quantity to: {}", quantity);
        } catch (Exception e) {
            logger.error("Failed to set quantity using input field, trying alternative method", e);
            setQuantityByClicking(quantity);
        }
        return this;
    }

    /**
     * Set quantity by clicking increase button
     */
    public ProductDetailPage setQuantityByClicking(int quantity) {
        try {
            // First clear existing quantity
            int currentQuantity = getCurrentQuantity();

            // Decrease to 1 first
            while (currentQuantity > 1) {
                click(decreaseQuantityButton);
                currentQuantity--;
                WaitHelper.hardWait(300);
            }

            // Then increase to desired quantity
            for (int i = 1; i < quantity; i++) {
                click(increaseQuantityButton);
                logger.debug("Clicked increase button, current quantity: {}", i + 1);
                WaitHelper.hardWait(300);
            }

            logger.info("Set product quantity to {} by clicking", quantity);
        } catch (Exception e) {
            logger.error("Failed to set quantity by clicking", e);
            throw e;
        }
        return this;
    }

    /**
     * Get current quantity value
     */
    public int getCurrentQuantity() {
        try {
            String quantityValue = getAttribute(quantityInput, "value");
            return Integer.parseInt(quantityValue);
        } catch (Exception e) {
            logger.warn("Could not get current quantity, returning 1");
            return 1;
        }
    }

    /**
     * Click add to cart button
     */
    public ProductDetailPage clickAddToCart() {
        scrollToElement(addToCartButton);
        WaitHelper.hardWait(500);
        click(addToCartButton);
        logger.info("Clicked add to cart button");
        return this;
    }

    /**
     * Add product to cart with quantity
     */
    public ProductDetailPage addToCartWithQuantity(int quantity) {
        setQuantity(quantity);
        clickAddToCart();
        logger.info("Added product to cart with quantity: {}", quantity);
        return this;
    }

    /**
     * Verify success message is displayed
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            WaitHelper.waitForElementToBeVisible(successMessage, 10);
            boolean displayed = isElementDisplayed(successMessage);
            logger.info("Success message displayed: {}", displayed);
            return displayed;
        } catch (Exception e) {
            logger.error("Success message not displayed", e);
            return false;
        }
    }

    /**
     * Get success message text
     */
    public String getSuccessMessageText() {
        String message = getText(successMessage);
        logger.info("Success message: {}", message);
        return message;
    }

    /**
     * Navigate to cart page
     */
    public CartPage navigateToCart(String baseUrl) {
        click(cartIcon);
        return new CartPage();
    }

    /**
     * Verify product detail page is loaded
     */
    public boolean isProductDetailPageLoaded() {
        return isElementDisplayed(productName) && isElementDisplayed(addToCartButton);
    }
}