package config;


import constants.FrameworkConstants;
import exceptions.FrameworkException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

/**
 * Configuration Reader
 * Reads and provides configuration properties from config.properties file
 */
public final class ConfigReader {

    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;

    static {
        loadProperties();
    }

    private ConfigReader() {
        throw new IllegalStateException("Config Reader class cannot be instantiated");
    }

    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(FrameworkConstants.CONFIG_FILE_PATH)) {
            properties.load(fis);
            logger.info("Configuration properties loaded successfully");
        } catch (IOException e) {
            logger.error("Failed to load configuration properties", e);
            throw new FrameworkException("Failed to load configuration properties", e);
        }
    }

    /**
     * Get property value by key
     */
    private static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (Objects.isNull(value) || value.trim().isEmpty()) {
            logger.warn("Property '{}' not found or empty in config file", key);
            throw new FrameworkException("Property '" + key + "' not found in config file");
        }
        return value.trim();
    }

    // Application Configuration
    public static String getApplicationUrl() {
        return getProperty("app.url");
    }

    public static String getApplicationName() {
        return getProperty("app.name");
    }

    // Browser Configuration
    public static String getBrowser() {
        return getProperty("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless"));
    }

    // Wait Configuration
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }

    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }

    // Test Data Configuration
    public static String getSearchKeyword() {
        return getProperty("search.keyword");
    }

    public static int getProductQuantity() {
        return Integer.parseInt(getProperty("product.quantity"));
    }

    // Reporting Configuration
    public static String getExtentReportName() {
        return getProperty("extent.report.name");
    }

    public static String getExtentReportPath() {
        return getProperty("extent.report.path");
    }

    public static String getScreenshotPath() {
        return getProperty("screenshot.path");
    }

    public static boolean takeScreenshotOnFailure() {
        return Boolean.parseBoolean(getProperty("take.screenshot.on.failure"));
    }

    public static boolean takeScreenshotOnPass() {
        return Boolean.parseBoolean(getProperty("take.screenshot.on.pass"));
    }

    // Environment Configuration
    public static String getEnvironment() {
        return getProperty("environment");
    }
}