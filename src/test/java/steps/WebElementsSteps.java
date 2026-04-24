package steps;

import io.qameta.allure.Step;
import pages.WebElementsPage;

public class WebElementsSteps {

    WebElementsPage page = new WebElementsPage();

    @Step("Open page")
    public void openPage() {
        page.openPage();
    }

    @Step("Add elements {count} times")
    public void addElements(int count) {
        page.addElements(count);
    }

    @Step("Get last button text")
    public String getLastButtonText() {
        return page.getLastButtonText();
    }
}