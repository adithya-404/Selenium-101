package tests;

import base.BaseTest;
import pages.SeleniumPlaygroundPage;
import pages.SimpleFormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Scenario 1: Simple Form Demo Verification.
 */
public class SimpleFormTest extends BaseTest {

    @Test(
        description = "Scenario 1: Validate Simple Form Demo message input and display"
    )
    public void testSimpleFormDemo() {

        SeleniumPlaygroundPage playgroundPage =
                new SeleniumPlaygroundPage(getDriver());

        // Step 2: Click "Simple Form Demo"
        SimpleFormPage simpleFormPage =
                playgroundPage.clickSimpleFormDemo();

        // Step 3: Validate URL
        String currentUrl =
                simpleFormPage.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("simple-form-demo"),
                "URL validation failed! Expected URL to contain " +
                "'simple-form-demo' but was: " +
                currentUrl
        );

        // Step 4
        String expectedMessage =
                "Welcome to TestMu AI";

        // Step 5 & 6
        simpleFormPage.enterMessage(
                expectedMessage
        );

        // Step 7
        simpleFormPage.clickGetCheckedValue();

        // Step 8 & 9
        String actualMessage =
                simpleFormPage.getDisplayedMessage();

        Assert.assertEquals(
                actualMessage,
                expectedMessage,
                "Message verification failed! " +
                "Displayed message does not match input."
        );
    }
}