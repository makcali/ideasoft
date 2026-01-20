package base;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import config.ConfigReader;
import driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ExtentReportManager;
import utils.ScreenshotUtil;

import java.lang.reflect.Method;

/**
 * Base Test Class
 * All test classes should extend this base class
 * Handles setup, teardown, and test lifecycle management
 */
public class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    /**
     * Suite level setup - runs once before all tests
     */
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        logger.info("=== Test Suite Started ===");
        ExtentReportManager.initReports();
        ScreenshotUtil.createScreenshotDirectory();
        logger.info("Environment: {}", ConfigReader.getEnvironment());
        logger.info("Browser: {}", ConfigReader.getBrowser());
        logger.info("Application URL: {}", ConfigReader.getApplicationUrl());
    }

    /**
     * Test level setup - runs before each test
     */
    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        logger.info("=== Starting Test: {} ===", method.getName());

        // Initialize WebDriver
        DriverManager.initializeDriver();

        // Create test in Extent Report
        Test testAnnotation = method.getAnnotation(Test.class);
        String testDescription = testAnnotation != null ? testAnnotation.description() : "";
        ExtentReportManager.createTest(method.getName(), testDescription);

        // Log test start
        ExtentReportManager.logInfo("Test execution started: " + method.getName());
        ExtentReportManager.logInfo("Browser: " + ConfigReader.getBrowser());

        logger.info("WebDriver initialized successfully for test: {}", method.getName());
    }

    /**
     * Test level teardown - runs after each test
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        String testName = result.getName();

        try {
            // Handle test result
            if (result.getStatus() == ITestResult.FAILURE) {
                logger.error("Test FAILED: {}", testName);
                handleTestFailure(result);
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                logger.info("Test PASSED: {}", testName);
                handleTestSuccess(result);
            } else if (result.getStatus() == ITestResult.SKIP) {
                logger.warn("Test SKIPPED: {}", testName);
                handleTestSkip(result);
            }
        } catch (Exception e) {
            logger.error("Error during test teardown", e);
        } finally {
            // Quit WebDriver
            DriverManager.quitDriver();

            // Remove test from ThreadLocal
            ExtentReportManager.removeTest();

            logger.info("=== Test Completed: {} ===", testName);
        }
    }

    /**
     * Suite level teardown - runs once after all tests
     */
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        logger.info("=== Test Suite Completed ===");
        ExtentReportManager.flushReports();
        logger.info("Extent Reports generated successfully");
    }

    /**
     * Handle test failure
     */
    private void handleTestFailure(ITestResult result) {
        String testName = result.getName();
        Throwable throwable = result.getThrowable();

        // Log failure
        ExtentReportManager.logFail("Test Failed: " + testName);

        if (throwable != null) {
            ExtentReportManager.logFail("Error: " + throwable.getMessage());
            logger.error("Test failure reason: {}", throwable.getMessage());
        }

        // Take screenshot if configured
        if (ConfigReader.takeScreenshotOnFailure()) {
            captureAndAttachScreenshot(testName, "FAILURE");
        }
    }

    /**
     * Handle test success
     */
    private void handleTestSuccess(ITestResult result) {
        String testName = result.getName();

        ExtentReportManager.logPass("Test Passed: " + testName);

        // Take screenshot if configured
        if (ConfigReader.takeScreenshotOnPass()) {
            captureAndAttachScreenshot(testName, "SUCCESS");
        }
    }

    /**
     * Handle test skip
     */
    private void handleTestSkip(ITestResult result) {
        String testName = result.getName();
        Throwable throwable = result.getThrowable();

        ExtentReportManager.logSkip("Test Skipped: " + testName);

        if (throwable != null) {
            ExtentReportManager.logSkip("Skip reason: " + throwable.getMessage());
        }
    }

    /**
     * Capture and attach screenshot to report
     */
    protected void captureAndAttachScreenshot(String testName, String status) {
        try {
            String base64Screenshot = ScreenshotUtil.captureScreenshotAsBase64();

            if (base64Screenshot != null) {
                ExtentReportManager.getTest().log(
                        Status.INFO,
                        "Screenshot - " + status,
                        MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build()
                );
                logger.info("Screenshot attached to report for test: {}", testName);
            }
        } catch (Exception e) {
            logger.error("Failed to capture/attach screenshot for test: {}", testName, e);
        }
    }

    /**
     * Log info message to both logger and report
     */
    protected void logInfo(String message) {
        logger.info(message);
        ExtentReportManager.logInfo(message);
    }

    /**
     * Log pass message to both logger and report
     */
    protected void logPass(String message) {
        logger.info(message);
        ExtentReportManager.logPass(message);
    }

    /**
     * Log fail message to both logger and report
     */
    protected void logFail(String message) {
        logger.error(message);
        ExtentReportManager.logFail(message);
    }
}