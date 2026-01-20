package pages.pages;

import models.ProductInfo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.base.BasePage;

import java.util.List;

/**
 * Search Results Page Object
 * Contains locators and methods for search results page interactions
 */
public class SearchResultsPage extends BasePage {

    // Locators
    private final By productList = By.xpath("//div[@class='showcase']");
    private final By allProductsName = By.xpath("//div[@class='showcase-content']//a");
    private final By allProductsPrices = By.xpath("//div[@class='showcase-content']//div[@class='showcase-price-new']");

    // Method ile index'e göre al
    public WebElement getProductNameByIndex(int index) {
        List<WebElement> products = driver.findElements(allProductsName);
        if (index >= 0 && index < products.size()) {
            return products.get(index);  // 0'dan başlar!
        } else {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
    }

    public WebElement getProductPriceByIndex(int index) {
        List<WebElement> products = driver.findElements(allProductsPrices);
        if (index >= 0 && index < products.size()) {
            return products.get(index);  // 0'dan başlar!
        } else {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
    }

    /**
     * Get all products from search results
     */
    public List<WebElement> getAllProducts() {
        List<WebElement> products = getElements(productList);
        logger.info("Found {} products in search results", products.size());
        return products;
    }

    /**
     * Get product count
     */
    public int getProductCount() {
        return getAllProducts().size();
    }

    /**
     * Click on product by index
     */
    public ProductDetailPage clickProductByIndex(int index) {
        List<WebElement> products = getAllProducts();
        if (index >= 0 && index < products.size()) {
            products.get(index).click();
            logger.info("Clicked on product at index: {}", index);
        } else {
            logger.error("Invalid product index: {}", index);
            throw new IndexOutOfBoundsException("Product index out of bounds: " + index);
        }
        return new ProductDetailPage();
    }

    /**
     * Verify search results are displayed
     */
    public boolean areSearchResultsDisplayed() {
        return getProductCount() > 0;
    }

    public ProductInfo getProductInfoByIndex(int index) {
        String name = getProductNameByIndex(index).getText();
        String price = getProductPriceByIndex(index).getText();
        ProductInfo productInfo = ProductInfo.builder()
                .name(name)
                .price(price)
                .build();
        logger.info("Retrieved product info: {}", productInfo);
        return productInfo;
    }
}