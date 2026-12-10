package desk.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.*;

public class HomePage {
    private final SelenideElement signIn = $x("//button[normalize-space()='Вход и регистрация']");
    private final SelenideElement profile = $("button.circleSmall");
    private final SelenideElement publish = $x("//button[normalize-space()='Разместить объявление']");

    private final SelenideElement search = $("input[name='name'][placeholder='Я хочу купить...']");
    private final SelenideElement applyFilters = $x("//button[normalize-space()='Применить']");

    public void openAdvertisement(String title) {
        openHome();
        search.shouldBe(visible, enabled).setValue(title);
        applyFilters.shouldBe(visible, enabled).click();
        $$(".card .about .h2").findBy(exactText(title)).shouldBe(visible).click();
    }

    public void shouldBeHome() {
        search.shouldBe(visible);
    }

    public void openHome() { open("/"); }
    public void openLogin() { signIn.shouldBe(visible, enabled).click(); }
    public void openProfile() { profile.shouldBe(visible, enabled).click(); }
    public void openCreation() { publish.shouldBe(visible, enabled).click(); }

    public void shouldBeAuthenticated() {
        profile.shouldBe(visible);
        signIn.shouldNotBe(visible);
    }
    public void shouldBeGuest() {
        signIn.shouldBe(visible);
        profile.shouldNotBe(visible);
    }
}
