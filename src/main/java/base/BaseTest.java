package base;

import utils.ConfigReader;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.lang.reflect.Method;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

/**
 * BaseTest handles WebDriver lifecycle,
 * TestMu AI Grid connection,
 * browser capabilities,
 * navigation and cleanup.
 */
public class BaseTest {

    private static final ThreadLocal<WebDriver> driverThreadLocal =
            new ThreadLocal<>();

    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    @BeforeMethod
    @Parameters({"browser", "platform"})
    public void setUp(
            @Optional("chrome") String browser,
            @Optional("Windows 11") String platform,
            Method method) throws Exception {

        String testName =
                method.getName() + " [" + browser + " - " + platform + "]";

        String username = ConfigReader.getUsername();
        String accessKey = ConfigReader.getAccessKey();
        String hubUrlStr = ConfigReader.getHubUrl();

        WebDriver driver;

        /*
         * Check whether TestMu AI credentials are configured.
         */
        boolean hasGridCredentials =
                username != null
                && !username.trim().isEmpty()
                && !username.contains("YOUR_TESTMU_USERNAME")
                && accessKey != null
                && !accessKey.trim().isEmpty()
                && !accessKey.contains("YOUR_TESTMU_ACCESS_KEY");

        if (hasGridCredentials) {

            System.out.println(
                    "Connecting to TestMu AI Grid for test: "
                    + testName
            );

            /*
             * TestMu AI / LambdaTest options
             */
            HashMap<String, Object> ltOptions =
                    new HashMap<>();

            ltOptions.put("user", username);
            ltOptions.put("accessKey", accessKey);
            ltOptions.put(
                    "build",
                    ConfigReader.getBuildName()
            );
            ltOptions.put("name", testName);
            ltOptions.put("platformName", platform);
            ltOptions.put("selenium_version", "4.28.1");

            ltOptions.put(
                    "video",
                    ConfigReader.getBooleanProperty(
                            "video",
                            true
                    )
            );

            ltOptions.put(
                    "visual",
                    ConfigReader.getBooleanProperty(
                            "visual",
                            true
                    )
            );

            ltOptions.put(
                    "network",
                    ConfigReader.getBooleanProperty(
                            "network",
                            true
                    )
            );

            ltOptions.put(
                    "console",
                    ConfigReader.getBooleanProperty(
                            "console",
                            true
                    )
            );

            MutableCapabilities capabilities;

            /*
             * Browser capabilities
             */
            if (browser.equalsIgnoreCase("safari")) {

                SafariOptions options =
                        new SafariOptions();

                options.setCapability(
                        "platformName",
                        platform
                );

                options.setCapability(
                        "lt:options",
                        ltOptions
                );

                capabilities = options;

            } else if (browser.equalsIgnoreCase("firefox")) {

                FirefoxOptions options =
                        new FirefoxOptions();

                options.setCapability(
                        "platformName",
                        platform
                );

                options.setCapability(
                        "lt:options",
                        ltOptions
                );

                capabilities = options;

            } else {

                ChromeOptions options =
                        new ChromeOptions();

                options.setCapability(
                        "platformName",
                        platform
                );

                options.setCapability(
                        "lt:options",
                        ltOptions
                );

                capabilities = options;
            }

            /*
             * IMPORTANT:
             *
             * config.properties already contains:
             *
             * https://hub.lambdatest.com/wd/hub
             *
             * Therefore we must NOT do:
             *
             * "https://" + hubUrlStr
             *
             * because that creates:
             *
             * https://username:key@https://hub...
             */

            String gridUrl;

            if (hubUrlStr.startsWith("https://")) {

                gridUrl =
                        "https://"
                        + username
                        + ":"
                        + accessKey
                        + "@"
                        + hubUrlStr.substring(8);

            } else if (hubUrlStr.startsWith("http://")) {

                gridUrl =
                        "http://"
                        + username
                        + ":"
                        + accessKey
                        + "@"
                        + hubUrlStr.substring(7);

            } else {

                gridUrl =
                        "https://"
                        + username
                        + ":"
                        + accessKey
                        + "@"
                        + hubUrlStr;
            }

            System.out.println(
                    "Connecting to Grid URL: "
                    + hubUrlStr
            );

            driver =
                    new RemoteWebDriver(
                            new URL(gridUrl),
                            capabilities
                    );

        } else {

            /*
             * Local execution
             */
            System.out.println(
                    "[NOTICE] TestMu AI Grid credentials not configured."
                    + " Running locally for "
                    + browser
                    + "..."
            );

            if (browser.equalsIgnoreCase("safari")) {

                try {

                    driver =
                            new SafariDriver();

                } catch (Exception e) {

                    System.out.println(
                            "SafariDriver unavailable."
                            + " Falling back to Chrome."
                    );

                    ChromeOptions options =
                            new ChromeOptions();

                    options.addArguments(
                            "--headless=new"
                    );

                    options.addArguments(
                            "--remote-allow-origins=*"
                    );

                    driver =
                            new ChromeDriver(options);
                }

            } else if (browser.equalsIgnoreCase("firefox")) {

                try {

                    driver =
                            new FirefoxDriver();

                } catch (Exception e) {

                    System.out.println(
                            "FirefoxDriver unavailable."
                            + " Falling back to Chrome."
                    );

                    ChromeOptions options =
                            new ChromeOptions();

                    options.addArguments(
                            "--headless=new"
                    );

                    options.addArguments(
                            "--remote-allow-origins=*"
                    );

                    driver =
                            new ChromeDriver(options);
                }

            } else {

                ChromeOptions options =
                        new ChromeOptions();

                options.addArguments(
                        "--headless=new"
                );

                options.addArguments(
                        "--remote-allow-origins=*"
                );

                driver =
                        new ChromeDriver(options);
            }
        }

        /*
         * Store driver
         */
        driverThreadLocal.set(driver);

        /*
         * Configure waits
         */
        driver.manage()
                .timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(
                                ConfigReader.getImplicitWait()
                        )
                );

        driver.manage()
                .timeouts()
                .pageLoadTimeout(
                        Duration.ofSeconds(30)
                );

        /*
         * Maximize browser
         */
        try {

            driver.manage()
                    .window()
                    .maximize();

        } catch (Exception e) {

            System.out.println(
                    "Could not maximize window: "
                    + e.getMessage()
            );
        }

        /*
         * Open application
         */
        String baseUrl =
                ConfigReader.getBaseUrl();

        System.out.println(
                "Navigating to: "
                + baseUrl
        );

        driver.get(baseUrl);
    }

    /**
     * Close browser after every test.
     */
    @AfterMethod
    public void tearDown() {

        WebDriver driver =
                driverThreadLocal.get();

        if (driver != null) {

            try {

                driver.quit();

                System.out.println(
                        "WebDriver session closed successfully."
                );

            } catch (Exception e) {

                System.err.println(
                        "Error closing WebDriver session: "
                        + e.getMessage()
                );

            } finally {

                driverThreadLocal.remove();
            }
        }
    }
}