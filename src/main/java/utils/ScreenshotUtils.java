package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class for capturing screenshots during test execution.
 */
public class ScreenshotUtils {

    /**
     * Captures a screenshot and saves it to test-output/screenshots/ with a timestamp.
     *
     * @param driver   The active WebDriver instance
     * @param testName The name of the test or descriptive title
     * @return Absolute file path of the saved screenshot
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            System.err.println("Cannot capture screenshot: WebDriver instance is null.");
            return null;
        }

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
            String fileName = testName.replaceAll("[^a-zA-Z0-9_-]", "_") + "_" + timestamp + ".png";

            File destinationDir = new File("test-output" + File.separator + "screenshots");
            if (!destinationDir.exists()) {
                destinationDir.mkdirs();
            }

            File destinationFile = new File(destinationDir, fileName);
            FileUtils.copyFile(source, destinationFile);

            System.out.println("Screenshot captured successfully: " + destinationFile.getAbsolutePath());
            return destinationFile.getAbsolutePath();
        } catch (IOException e) {
            System.err.println("Exception while taking screenshot: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Unexpected error during screenshot capture: " + e.getMessage());
            return null;
        }
    }
}
