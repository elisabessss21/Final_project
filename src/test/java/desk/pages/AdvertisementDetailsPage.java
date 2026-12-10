package desk.pages;

import com.codeborne.selenide.SelenideElement;
import desk.model.Advertisement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class AdvertisementDetailsPage {
    private final SelenideElement deleteButton =
            $x("//button[normalize-space()='Удалить']");

    public void delete(Advertisement ad) {
        $$("h1").findBy(exactText(ad.getTitle())).shouldBe(visible);
        deleteButton.shouldBe(visible, enabled).click();
    }
}
