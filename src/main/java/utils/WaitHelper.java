package utils;


import config.ConfigReader;
import driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Wait Helper Utility
 * Provides various explicit wait methods for better synchronization
 */
public final class WaitHelper {

    private static final Logger logger = LogManager.getLogger(WaitHelper.class);

    private WaitHelper() {
        throw new IllegalStateException("Wait Helper class cannot be instantiated");
    }

    /**
     * Get WebDriverWait instance with configured timeout
     */
    private static WebDriverWait getWait() {
        return new WebDriverWait(DriverManager.getDriver(),
                Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    /**
     * Get WebDriverWait instance with custom timeout
     */
    private static WebDriverWait getWait(int timeoutInSeconds) {
        return new WebDriverWait(DriverManager.getDriver(),
                Duration.ofSeconds(timeoutInSeconds));
    }

    /**
     * Wait for element to be visible
     */
    public static WebElement waitForElementToBeVisible(By locator) {
        try {
            logger.debug("Waiting for element to be visible: {}", locator);
            return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element not visible within timeout: {}", locator);
            throw e;
        }
    }

    /**
     * Wait for element to be visible with custom timeout
     */
    public static WebElement waitForElementToBeVisible(By locator, int timeoutInSeconds) {
        try {
            logger.debug("Waiting for element to be visible: {}", locator);
            return getWait(timeoutInSeconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element not visible within {} seconds: {}", timeoutInSeconds, locator);
            throw e;
        }
    }

    /**
     * Wait for element to be clickable
     */
    public static WebElement waitForElementToBeClickable(By locator) {
        try {
            logger.debug("Waiting for element to be clickable: {}", locator);
            return getWait().until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            logger.error("Element not clickable within timeout: {}", locator);
            throw e;
        }
    }

    /**
     * Wait for element to be clickable with custom timeout
     */
    public static WebElement waitForElementToBeClickable(By locator, int timeoutInSeconds) {
        try {
            logger.debug("Waiting for element to be clickable: {}", locator);
            return getWait(timeoutInSeconds).until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            logger.error("Element not clickable within {} seconds: {}", timeoutInSeconds, locator);
            throw e;
        }
    }

    /**
     * Wait for element to be present in DOM
     */
    public static WebElement waitForElementPresence(By locator) {
        try {
            logger.debug("Waiting for element presence: {}", locator);
            return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element not present within timeout: {}", locator);
            throw e;
        }
    }

    /**
     * Wait for all elements to be visible
     */
    public static List<WebElement> waitForAllElementsToBeVisible(By locator) {
        try {
            logger.debug("Waiting for all elements to be visible: {}", locator);
            return getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        } catch (TimeoutException e) {
            logger.error("Elements not visible within timeout: {}", locator);
            throw e;
        }
    }

    /**
     * Wait for element to be invisible
     */
    public static boolean waitForElementToBeInvisible(By locator) {
        try {
            logger.debug("Waiting for element to be invisible: {}", locator);
            return getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element still visible after timeout: {}", locator);
            return false;
        }
    }

    /**
     * Wait for text to be present in element
     */
    public static boolean waitForTextToBePresentInElement(By locator, String text) {
        try {
            logger.debug("Waiting for text '{}' in element: {}", text, locator);
            return getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        } catch (TimeoutException e) {
            logger.error("Text '{}' not present in element within timeout: {}", text, locator);
            throw e;
        }
    }

    /**
     * Wait for URL to contain specific text
     */
    public static boolean waitForUrlToContain(String urlFragment) {
        try {
            logger.debug("Waiting for URL to contain: {}", urlFragment);
            return getWait().until(ExpectedConditions.urlContains(urlFragment));
        } catch (TimeoutException e) {
            logger.error("URL doesn't contain '{}' within timeout", urlFragment);
            throw e;
        }
    }

    /**
     * Wait for alert to be present
     */
    public static Alert waitForAlertToBePresent() {
        try {
            logger.debug("Waiting for alert to be present");
            return getWait().until(ExpectedConditions.alertIsPresent());
        } catch (TimeoutException e) {
            logger.error("Alert not present within timeout");
            throw e;
        }
    }

    /**
     * Wait for frame to be available and switch to it
     */
    public static void waitForFrameAndSwitchToIt(By locator) {
        try {
            logger.debug("Waiting for frame and switching to it: {}", locator);
            getWait().until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
        } catch (TimeoutException e) {
            logger.error("Frame not available within timeout: {}", locator);
            throw e;
        }
    }

    /**
     * Wait for element attribute to contain specific value
     */
    public static boolean waitForAttributeToContain(By locator, String attribute, String value) {
        try {
            logger.debug("Waiting for attribute '{}' to contain '{}' in element: {}",
                    attribute, value, locator);
            return getWait().until(ExpectedConditions.attributeContains(locator, attribute, value));
        } catch (TimeoutException e) {
            logger.error("Attribute '{}' doesn't contain '{}' within timeout", attribute, value);
            throw e;
        }
    }

    /**
     * Wait for custom condition
     */
    public static <T> T waitForCondition(ExpectedCondition<T> condition) {
        try {
            logger.debug("Waiting for custom condition");
            return getWait().until(condition);
        } catch (TimeoutException e) {
            logger.error("Custom condition not met within timeout");
            throw e;
        }
    }

    /**
     * Hard wait (Thread.sleep) - Use sparingly
     */
    public static void hardWait(int milliseconds) {
        try {
            logger.warn("Using hard wait for {} milliseconds", milliseconds);
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            logger.error("Hard wait interrupted", e);
            Thread.currentThread().interrupt();
        }
    }
}