package steps;

import io.qameta.allure.Step;
import pages.DynamicControlsPage;

public class DynamicControlsSteps {

    DynamicControlsPage page = new DynamicControlsPage();

    @Step("Open page")
    public void openPage() {
        page.openPage();
    }

    @Step("Remove checkbox")
    public void removeCheckbox() {
        page.clickRemove();
    }

    @Step("Verify checkbox is gone")
    public void verifyCheckboxIsGone() {
        page.verifyCheckboxNotVisible();
    }
}