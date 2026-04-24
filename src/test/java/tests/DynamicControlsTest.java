package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import steps.DynamicControlsSteps;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class DynamicControlsTest {

    DynamicControlsSteps steps = new DynamicControlsSteps();

    @Test
    public void dynamicControlsTest() {
        steps.openPage();
        steps.removeCheckbox();
        steps.verifyCheckboxIsGone();
    }

    @AfterMethod
    public void tearDown() {
        closeWebDriver();
    }
}