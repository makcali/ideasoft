package utils;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

/**
 * Extent Report Manager
 * Manages ExtentReports for test execution reporting
 */
public final class ExtentReportManager {

    private static final Logger logger = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    private ExtentReportManager() {
        throw new IllegalStateException("Extent Report Manager class cannot be instantiated");
    }

    /**
     * Initialize Extent Reports
     */
    public static void initReports() {
        if (Objects.isNull(extentReports)) {
            extentReports = new ExtentReports();

            String reportPath = createReportPath();
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            configureSparkReporter(sparkReporter);
            extentReports.attachReporter(sparkReporter);
            setSystemInfo();

            logger.info("Extent Reports initialized: {}", reportPath);
        }
    }

    /**
     * Configure Spark Reporter settings
     */
    private static void configureSparkReporter(ExtentSparkReporter sparkReporter) {
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle(ConfigReader.getExtentReportName());
        sparkReporter.config().setReportName(ConfigReader.getExtentReportName());
        sparkReporter.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");
        sparkReporter.config().setEncoding("UTF-8");
    }

    /**
     * Set system information in report
     */
    private static void setSystemInfo() {
        extentReports.setSystemInfo("Application", ConfigReader.getApplicationName());
        extentReports.setSystemInfo("Application URL", ConfigReader.getApplicationUrl());
        extentReports.setSystemInfo("Environment", ConfigReader.getEnvironment());
        extentReports.setSystemInfo("Browser", ConfigReader.getBrowser());
        extentReports.setSystemInfo("Operating System", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("User", System.getProperty("user.name"));
    }

    /**
     * Create report file path with timestamp
     */
    private static String createReportPath() {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportFileName = "AutomationReport_" + timestamp + ".html";
        String reportPath = ConfigReader.getExtentReportPath() + reportFileName;

        // Create directory if it doesn't exist
        File reportDir = new File(ConfigReader.getExtentReportPath());
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }

        return reportPath;
    }

    /**
     * Create test entry in report
     */
    public static void createTest(String testName) {
        ExtentTest test = extentReports.createTest(testName);
        extentTest.set(test);
        logger.debug("Test created in report: {}", testName);
    }

    /**
     * Create test entry with description
     */
    public static void createTest(String testName, String description) {
        ExtentTest test = extentReports.createTest(testName, description);
        extentTest.set(test);
        logger.debug("Test created in report: {} - {}", testName, description);
    }

    /**
     * Get current test instance
     */
    public static ExtentTest getTest() {
        return extentTest.get();
    }

    /**
     * Remove test from ThreadLocal
     */
    public static void removeTest() {
        extentTest.remove();
    }

    /**
     * Flush reports
     */
    public static void flushReports() {
        if (Objects.nonNull(extentReports)) {
            extentReports.flush();
            logger.info("Extent Reports flushed successfully");
        }
    }

    /**
     * Log info message to report
     */
    public static void logInfo(String message) {
        if (Objects.nonNull(getTest())) {
            getTest().info(message);
        }
    }

    /**
     * Log pass message to report
     */
    public static void logPass(String message) {
        if (Objects.nonNull(getTest())) {
            getTest().pass(message);
        }
    }

    /**
     * Log fail message to report
     */
    public static void logFail(String message) {
        if (Objects.nonNull(getTest())) {
            getTest().fail(message);
        }
    }

    /**
     * Log skip message to report
     */
    public static void logSkip(String message) {
        if (Objects.nonNull(getTest())) {
            getTest().skip(message);
        }
    }

    /**
     * Log warning message to report
     */
    public static void logWarning(String message) {
        if (Objects.nonNull(getTest())) {
            getTest().warning(message);
        }
    }
}