package desk.pages;

import com.codeborne.selenide.SelenideElement;
import desk.model.Advertisement;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class AdvertisementForm {
    private final SelenideElement title = $("input[name='name']");
    private final SelenideElement description = $("textarea[name='description']");
    private final SelenideElement price = $("input[name='price']");
    private final SelenideElement publish = $x("//button[normalize-space()='Опубликовать']");
    private final String saveSelector = "//button[normalize-space()='Сохранить' or normalize-space()='Сохранить изменения' or normalize-space()='Опубликовать' or normalize-space()='Обновить']";

    public void fill(Advertisement ad) {
        title.shouldBe(visible).setValue(ad.getTitle());
        description.shouldBe(visible).setValue(ad.getDescription());
        price.shouldBe(visible).setValue(String.valueOf(ad.getPrice()));
    }

    public void create(Advertisement ad) {
        fill(ad);
        publish.shouldBe(visible, enabled).click();
    }

    public void shouldContain(Advertisement ad) {
        title.shouldBe(visible).shouldHave(value(ad.getTitle()));
        description.shouldHave(value(ad.getDescription()));
        price.shouldHave(value(String.valueOf(ad.getPrice())));
    }

    public void update(Advertisement ad) {
        fill(ad);
        $$x(saveSelector).findBy(visible).shouldBe(enabled).click();
    }
}
