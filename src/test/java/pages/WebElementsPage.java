package pages;

import static com.codeborne.selenide.Selenide.*;

public class WebElementsPage {

    public void openPage() {
        open("http://the-internet.herokuapp.com/add_remove_elements/");
    }

    public void addElements(int count) {
        for (int i = 0; i < count; i++) {
            $("button[onclick='addElement()']").click();
        }
    }

    public String getLastButtonText() {
        return $$(".added-manually").last().getText();
    }
}