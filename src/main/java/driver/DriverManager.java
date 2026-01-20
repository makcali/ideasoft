package driver;


import config.ConfigReader;
import constants.FrameworkConstants;
import exceptions.FrameworkException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;

/**
 * Driver Manager
 * Manages WebDriver instances using ThreadLocal for thread safety
 * Supports parallel test execution
 */
public final class DriverManager {

    private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
        throw new IllegalStateException("Driver Manager class cannot be instantiated");
    }

    /**
     * Get WebDriver instance for current thread
     */
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new FrameworkException("WebDriver is not initialized. Call initializeDriver() first.");
        }
        return driver.get();
    }

    /**
     * Initialize WebDriver based on browser type from configuration
     */
    public static void initializeDriver() {
        String browser = ConfigReader.getBrowser().toLowerCase();
        logger.info("Initializing {} browser", browser);

        WebDriver webDriver = createDriver(browser);
        driver.set(webDriver);

        configureDriver();
        logger.info("WebDriver initialized successfully");
    }

    /**
     * Create WebDriver instance based on browser type
     */
    private static WebDriver createDriver(String browser) {
        return switch (browser) {
            case FrameworkConstants.CHROME -> createChromeDriver();
            case FrameworkConstants.FIREFOX -> createFirefoxDriver();
            case FrameworkConstants.EDGE -> createEdgeDriver();
            case FrameworkConstants.SAFARI -> createSafariDriver();
            default -> {
                logger.warn("Invalid browser '{}'. Defaulting to Chrome", browser);
                yield createChromeDriver();
            }
        };
    }

    /**
     * Create Chrome WebDriver with options
     */
    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        if (ConfigReader.isHeadless()) {
            options.addArguments("--headless=new");
            logger.info("Running Chrome in headless mode");
        }

        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        options.addArguments("--remote-allow-origins=*");

        // Accept insecure certificates
        options.setAcceptInsecureCerts(true);

        return new ChromeDriver(options);
    }

    /**
     * Create Firefox WebDriver with options
     */
    private static WebDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();

        if (ConfigReader.isHeadless()) {
            options.addArguments("--headless");
            logger.info("Running Firefox in headless mode");
        }

        options.setAcceptInsecureCerts(true);

        return new FirefoxDriver(options);
    }

    /**
     * Create Edge WebDriver with options
     */
    private static WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();

        if (ConfigReader.isHeadless()) {
            options.addArguments("--headless");
            logger.info("Running Edge in headless mode");
        }

        options.addArguments("--start-maximized");
        options.setAcceptInsecureCerts(true);

        return new EdgeDriver(options);
    }

    /**
     * Create Safari WebDriver
     */
    private static WebDriver createSafariDriver() {
        logger.info("Safari does not support headless mode");
        return new SafariDriver();
    }

    /**
     * Configure WebDriver with timeouts and window management
     */
    private static void configureDriver() {
        WebDriver webDriver = driver.get();

        webDriver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));

        webDriver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(ConfigReader.getPageLoadTimeout()));

        if (!ConfigReader.isHeadless()) {
            webDriver.manage().window().maximize();
        }

        logger.info("WebDriver configured with timeouts and window settings");
    }

    /**
     * Quit WebDriver and remove from ThreadLocal
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            try {
                driver.get().quit();
                logger.info("WebDriver quit successfully");
            } catch (Exception e) {
                logger.error("Error while quitting WebDriver", e);
            } finally {
                driver.remove();
            }
        }
    }
}