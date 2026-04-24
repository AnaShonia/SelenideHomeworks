package pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class HerokuappPage {

    // open checkbox page
    public void openCheckboxPage() {
        open("http://the-internet.herokuapp.com/checkboxes");
    }

    // select first checkbox
    public void selectFirstCheckbox() {
        $$("input[type='checkbox']").get(0).setSelected(true);
    }

    // verify checkbox
    public boolean isFirstCheckboxChecked() {
        return $$("input[type='checkbox']").get(0).isSelected();
    }

    // open dropdown
    public void openDropdownPage() {
        open("http://the-internet.herokuapp.com/dropdown");
    }

    // select dropdown value
    public void selectDropdown(String value) {
        $("#dropdown").selectOption(value);
    }

    // verify dropdown
    // verify dropdown
    public String getSelectedOption() {
        return $("#dropdown").getSelectedOption().getText();
    }
}