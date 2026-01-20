package constants;

/**
 * Framework Constants
 * Contains all static constants used throughout the framework
 */
public final class FrameworkConstants {

    private FrameworkConstants() {
        throw new IllegalStateException("Constants class cannot be instantiated");
    }

    // File Paths
    public static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";


    // Screenshot Configuration
    public static final String SCREENSHOT_PREFIX = "Screenshot_";
    public static final String SCREENSHOT_EXTENSION = ".png";

    // Test Data
    public static final String SUCCESS_MESSAGE = "SEPETİNİZE EKLENMİŞTİR";

    // Browser Types
    public static final String CHROME = "chrome";
    public static final String FIREFOX = "firefox";
    public static final String EDGE = "edge";
    public static final String SAFARI = "safari";

}