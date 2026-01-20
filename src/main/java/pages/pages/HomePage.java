package pages.pages;

import org.openqa.selenium.By;
import pages.base.BasePage;

/**
 * Home Page Object
 * Contains locators and methods for home page interactions
 */
public class HomePage extends BasePage {

    // Locators
    private final By searchBox = By.xpath("//form[@data-selector='search-form']//input");
    private final By searchButton = By.xpath("//form[@data-selector='search-form']//button");
    private final By logo = By.xpath("//img[contains(@src, '/uploads/logo.png')]");
    private final By cartAmount = By.xpath("//div[@class='cart-amount']");

    /**
     * Navigate to home page
     */
    public HomePage navigateToHomePage(String url) {
        navigateToUrl(url);
        logger.info("Navigated to home page: {}", url);
        return this;
    }

    /**
     * Enter search keyword
     */
    public HomePage enterSearchKeyword(String keyword) {
        sendKeys(searchBox, keyword);
        logger.info("Entered search keyword: {}", keyword);
        return this;
    }

    /**
     * Click search button
     */
    public SearchResultsPage clickSearchButton() {
        click(searchButton);
        logger.info("Clicked search button");
        return new SearchResultsPage();
    }

    /**
     * Perform search - combined method
     */
    public SearchResultsPage performSearch(String keyword) {
        enterSearchKeyword(keyword);
        return clickSearchButton();
    }

    /**
     * Check if logo is displayed
     */
    public boolean isLogoDisplayed() {
        return isElementDisplayed(logo);
    }


    /**
     * Verify home page is loaded
     */
    public boolean isHomePageLoaded() {
        return isLogoDisplayed();
    }

    public Integer getCartAmount() {
        return Integer.parseInt(getText(cartAmount));
    }
}