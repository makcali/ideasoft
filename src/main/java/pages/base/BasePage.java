package pages.base;

import driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import utils.WaitHelper;

import java.util.List;

/**
 * Base Page
 * Contains common methods used across all page objects
 * All page classes should extend this base class
 */
public abstract class BasePage {

    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected WebDriver driver;
    protected Actions actions;
    protected JavascriptExecutor jsExecutor;

    /**
     * Constructor to initialize driver and page elements
     */
    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.actions = new Actions(driver);
        this.jsExecutor = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    /**
     * Click on element
     */
    protected void click(By locator) {
        try {
            WebElement element = WaitHelper.waitForElementToBeClickable(locator);
            element.click();
            logger.info("Clicked on element: {}", locator);
        } catch (Exception e) {
            logger.error("Failed to click on element: {}", locator, e);
            throw e;
        }
    }


    /**
     * Send keys to element
     */
    protected void sendKeys(By locator, String text) {
        try {
            WebElement element = WaitHelper.waitForElementToBeVisible(locator);
            element.clear();
            element.sendKeys(text);
            logger.info("Sent keys '{}' to element: {}", text, locator);
        } catch (Exception e) {
            logger.error("Failed to send keys to element: {}", locator, e);
            throw e;
        }
    }

    /**
     * Get text from element
     */
    protected String getText(By locator) {
        try {
            WebElement element = WaitHelper.waitForElementToBeVisible(locator);
            String text = element.getText();
            logger.info("Got text '{}' from element: {}", text, locator);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from element: {}", locator, e);
            throw e;
        }
    }

    /**
     * Get attribute value from element
     */
    protected String getAttribute(By locator, String attribute) {
        try {
            WebElement element = WaitHelper.waitForElementToBeVisible(locator);
            String value = element.getAttribute(attribute);
            logger.info("Got attribute '{}' value '{}' from element: {}", attribute, value, locator);
            return value;
        } catch (Exception e) {
            logger.error("Failed to get attribute from element: {}", locator, e);
            throw e;
        }
    }

    /**
     * Check if element is displayed
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            WebElement element = WaitHelper.waitForElementToBeVisible(locator);
            boolean displayed = element.isDisplayed();
            logger.info("Element displayed status: {} for locator: {}", displayed, locator);
            return displayed;
        } catch (Exception e) {
            logger.warn("Element not displayed: {}", locator);
            return false;
        }
    }

    /**
     * Wait for element to be visible
     */
    protected WebElement waitForElement(By locator) {
        return WaitHelper.waitForElementToBeVisible(locator);
    }

    /**
     * Get all elements
     */
    protected List<WebElement> getElements(By locator) {
        try {
            List<WebElement> elements = WaitHelper.waitForAllElementsToBeVisible(locator);
            logger.info("Found {} elements for locator: {}", elements.size(), locator);
            return elements;
        } catch (Exception e) {
            logger.error("Failed to get elements: {}", locator, e);
            throw e;
        }
    }

    /**
     * Scroll to element
     */
    protected void scrollToElement(By locator) {
        try {
            WebElement element = WaitHelper.waitForElementPresence(locator);
            jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
            logger.info("Scrolled to element: {}", locator);
        } catch (Exception e) {
            logger.error("Failed to scroll to element: {}", locator, e);
            throw e;
        }
    }


    /**
     * Get current URL
     */
    protected String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        logger.info("Current URL: {}", url);
        return url;
    }


    /**
     * Navigate to URL
     */
    protected void navigateToUrl(String url) {
        driver.get(url);
        logger.info("Navigated to URL: {}", url);
    }
}
