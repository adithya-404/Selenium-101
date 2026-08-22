package utils;

import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class to read configuration properties from config.properties or environment variables.
 */
public class ConfigReader {

    private static Properties properties = new Properties();

    static {
        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (inputStream != null) {
                properties.load(inputStream);
            } else {
                System.err.println("Warning: config.properties file not found in classpath.");
            }
        } catch (Exception e) {
            System.err.println("Error loading config.properties: " + e.getMessage());
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getUsername() {
        String envUser = System.getenv("TESTMU_USERNAME");
        if (envUser != null && !envUser.trim().isEmpty()) {
            return envUser.trim();
        }
        return getProperty("username");
    }

    public static String getAccessKey() {
        String envKey = System.getenv("TESTMU_ACCESS_KEY");
        if (envKey != null && !envKey.trim().isEmpty()) {
            return envKey.trim();
        }
        return getProperty("accessKey");
    }

    public static String getHubUrl() {
        return getProperty("hubUrl");
    }

    public static String getBaseUrl() {
        return getProperty("baseUrl");
    }

    public static int getImplicitWait() {
        String val = getProperty("implicitWait");
        return val != null ? Integer.parseInt(val.trim()) : 10;
    }

    public static int getExplicitWait() {
        String val = getProperty("explicitWait");
        return val != null ? Integer.parseInt(val.trim()) : 15;
    }

    public static boolean getBooleanProperty(String key, boolean defaultValue) {
        String val = getProperty(key);
        return val != null ? Boolean.parseBoolean(val.trim()) : defaultValue;
    }

    public static String getBuildName() {
        String val = getProperty("buildName");
        return val != null ? val : "Selenium 101 Certification Suite";
    }
}
