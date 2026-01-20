package utils;


import config.ConfigReader;
import constants.FrameworkConstants;
import driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot Utility
 * Captures and manages screenshots for test reporting
 */
public final class ScreenshotUtil {

    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);

    private ScreenshotUtil() {
        throw new IllegalStateException("Screenshot Util class cannot be instantiated");
    }

    /**
     * Capture screenshot and return file path
     */
    public static String captureScreenshot(String testName) {
        String screenshotPath = null;

        try {
            WebDriver driver = DriverManager.getDriver();
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);

            String fileName = generateScreenshotFileName(testName);
            String destinationPath = ConfigReader.getScreenshotPath() + fileName;

            File destinationFile = new File(destinationPath);
            FileUtils.copyFile(sourceFile, destinationFile);

            screenshotPath = destinationFile.getAbsolutePath();
            logger.info("Screenshot captured successfully: {}", screenshotPath);

        } catch (IOException e) {
            logger.error("Failed to capture screenshot for test: {}", testName, e);
        } catch (Exception e) {
            logger.error("Unexpected error while capturing screenshot", e);
        }

        return screenshotPath;
    }

    /**
     * Capture screenshot with custom name
     */
    public static String captureScreenshot(String testName, String customName) {
        String screenshotPath = null;

        try {
            WebDriver driver = DriverManager.getDriver();
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);

            String fileName = FrameworkConstants.SCREENSHOT_PREFIX +
                    customName + "_" +
                    getTimestamp() +
                    FrameworkConstants.SCREENSHOT_EXTENSION;

            String destinationPath = ConfigReader.getScreenshotPath() + fileName;

            File destinationFile = new File(destinationPath);
            FileUtils.copyFile(sourceFile, destinationFile);

            screenshotPath = destinationFile.getAbsolutePath();
            logger.info("Screenshot captured successfully: {}", screenshotPath);

        } catch (IOException e) {
            logger.error("Failed to capture screenshot for test: {}", testName, e);
        } catch (Exception e) {
            logger.error("Unexpected error while capturing screenshot", e);
        }

        return screenshotPath;
    }

    /**
     * Capture screenshot as Base64 string for reporting
     */
    public static String captureScreenshotAsBase64() {
        try {
            WebDriver driver = DriverManager.getDriver();
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            String base64Screenshot = screenshot.getScreenshotAs(OutputType.BASE64);
            logger.debug("Screenshot captured as Base64");
            return base64Screenshot;
        } catch (Exception e) {
            logger.error("Failed to capture screenshot as Base64", e);
            return null;
        }
    }

    /**
     * Generate screenshot file name with timestamp
     */
    private static String generateScreenshotFileName(String testName) {
        String sanitizedTestName = testName.replaceAll("[^a-zA-Z0-9]", "_");
        return FrameworkConstants.SCREENSHOT_PREFIX +
                sanitizedTestName + "_" +
                getTimestamp() +
                FrameworkConstants.SCREENSHOT_EXTENSION;
    }

    /**
     * Get current timestamp for file naming
     */
    private static String getTimestamp() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
        return dateFormat.format(new Date());
    }

    /**
     * Create screenshot directory if it doesn't exist
     */
    public static void createScreenshotDirectory() {
        File screenshotDir = new File(ConfigReader.getScreenshotPath());
        if (!screenshotDir.exists()) {
            boolean created = screenshotDir.mkdirs();
            if (created) {
                logger.info("Screenshot directory created: {}", screenshotDir.getAbsolutePath());
            }
        }
    }
}