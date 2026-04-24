package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import steps.HerokuappSteps;

public class HerokuappTest {

    HerokuappSteps steps = new HerokuappSteps();

    @Test
    public void checkboxTest() {
        steps.openCheckboxPage();
        steps.selectFirstCheckbox();

        Assert.assertTrue(steps.isCheckboxSelected());
    }

    @Test
    public void dropdownTest() {
        steps.openDropdownPage();
        steps.selectDropdown("Option 2");

        Assert.assertEquals(steps.getSelectedValue(), "Option 2");
    }
}