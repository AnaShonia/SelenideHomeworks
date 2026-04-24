package steps;

import io.qameta.allure.Step;
import pages.HerokuappPage;

public class HerokuappSteps {

    HerokuappPage page = new HerokuappPage();

    @Step("Open checkbox page")
    public void openCheckboxPage() {
        page.openCheckboxPage();
    }

    @Step("Select first checkbox")
    public void selectFirstCheckbox() {
        page.selectFirstCheckbox();
    }

    @Step("Verify checkbox is selected")
    public boolean isCheckboxSelected() {
        return page.isFirstCheckboxChecked();
    }

    @Step("Open dropdown page")
    public void openDropdownPage() {
        page.openDropdownPage();
    }

    @Step("Select dropdown value: {value}")
    public void selectDropdown(String value) {
        page.selectDropdown(value);
    }

    @Step("Get selected dropdown value")
    public String getSelectedValue() {
        return page.getSelectedOption();
    }
}