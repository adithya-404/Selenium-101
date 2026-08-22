package tests;

import base.BaseTest;
import pages.InputFormSubmitPage;
import pages.SeleniumPlaygroundPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Scenario 3: Input Form Submit Verification.
 */
public class InputFormSubmitTest extends BaseTest {

    @Test(description = "Scenario 3: Validate HTML5 form validation and successful form submission")
    public void testInputFormSubmit() {

        SeleniumPlaygroundPage playgroundPage =
                new SeleniumPlaygroundPage(getDriver());

        // Step 1: Click "Input Form Submit"
        InputFormSubmitPage inputFormPage =
                playgroundPage.clickInputFormSubmit();

        // Step 2: Without entering any information, click "Submit"
        inputFormPage.clickSubmit();

        // Step 3: Get HTML5 browser validation message
        String validationMessage =
                inputFormPage.getNameValidationMessage();

        System.out.println(
                "[INFO] Actual browser validation message: "
                        + validationMessage
        );

        /*
         * Chrome versions can return different wording.
         *
         * Chrome 151 returns:
         * "Fill out this field"
         *
         * Other browsers/versions may return:
         * "Please fill out this field."
         * "Please fill in this field."
         *
         * We only verify that the browser actually reports
         * a non-empty HTML5 validation message.
         */
        Assert.assertTrue(
                validationMessage != null
                        && !validationMessage.trim().isEmpty(),
                "Validation message was not displayed. Actual browser message: "
                        + validationMessage
        );

        // Additional verification that it is the expected
        // HTML5 required-field validation message.
        String normalizedMessage =
                validationMessage.toLowerCase().trim();

        Assert.assertTrue(
                normalizedMessage.contains("fill out this field")
                        || normalizedMessage.contains("fill in this field"),
                "Unexpected validation message: "
                        + validationMessage
        );

        // Step 4 to 9: Fill the form
        inputFormPage
                .fillName("Test User")
                .fillEmail("test.user@example.com")
                .fillPassword("SecretP@ss123")
                .fillCompany("TestMu AI")
                .fillWebsite("https://www.testmuai.com")
                .selectCountry("United States")
                .fillCity("Dallas")
                .fillAddress1("123 Automation Way")
                .fillAddress2("Suite 400")
                .fillState("Texas")
                .fillZip("75001");

        // Step 10: Click "Submit"
        inputFormPage.clickSubmit();

        // Step 11: Validate success message
        String actualSuccessMsg =
                inputFormPage.getSuccessMessage();

        System.out.println(
                "[INFO] Success message: "
                        + actualSuccessMsg
        );

        Assert.assertTrue(
                actualSuccessMsg.contains("Thanks for contacting"),
                "Form submission failed! Expected success message "
                        + "not displayed. Actual: "
                        + actualSuccessMsg
        );
    }
}