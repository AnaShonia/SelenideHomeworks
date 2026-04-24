package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import steps.WebElementsSteps;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class WebElementsTest {

    WebElementsSteps steps = new WebElementsSteps();

    @Test
    public void addRemoveElementsTest() {
        steps.openPage();
        steps.addElements(4);

        String text = steps.getLastButtonText();
        assert text.equals("Delete");
    }

    @AfterMethod
    public void tearDown() {
        closeWebDriver();
    }
}