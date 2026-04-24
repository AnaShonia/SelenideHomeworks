package pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class DynamicControlsPage {

    public void openPage() {
        open("http://the-internet.herokuapp.com/dynamic_controls");
    }

    public void clickRemove() {
        $("button[onclick='swapCheckbox()']").click();
    }

    public void verifyCheckboxNotVisible() {
        $("#checkbox").shouldNotBe(visible);
    }

    public void clickEnable() {
        $("button[onclick='swapInput()']").click();
    }

    public void verifyInputEnabled() {
        $("input[type='text']").shouldBe(enabled);
    }
}