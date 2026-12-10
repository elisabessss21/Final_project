package desk.pages;

import com.codeborne.selenide.SelenideElement;
import desk.model.Advertisement;
import org.openqa.selenium.By;
import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ProfilePage {
    private final SelenideElement profileName = $(".profileText.name");
    private final String titleSelector = ".about .h2";
    private final String edit = ".editButton";

    // Карточка ищется по точному заголовку, а не по порядковому номеру.
    private By cardWithTitle(String title) {
        return By.xpath("//*[contains(concat(' ',normalize-space(@class),' '),' card ')][.//*[normalize-space()=" + literal(title) + "]]");
    }

    private String literal(String text) {
        // Генератор создаёт заголовки без кавычек.
        if (text.contains("'")) throw new IllegalArgumentException("Недопустимый заголовок тестовых данных");
        return "'" + text + "'";
    }

    public void shouldBeLoaded() {
        profileName.shouldBe(visible);
    }

    public void shouldContain(Advertisement ad) {
        shouldBeLoaded();
        $(cardWithTitle(ad.getTitle())).shouldBe(visible);
        $(cardWithTitle(ad.getTitle())).$(titleSelector).shouldHave(exactText(ad.getTitle()));
    }

    public void shouldNotContain(String title) {
        shouldBeLoaded();
        $$(cardWithTitle(title)).shouldHave(size(0));
    }

    public void edit(Advertisement ad) {
        $(cardWithTitle(ad.getTitle())).shouldBe(visible).$(edit).shouldBe(visible, enabled).click();
    }

    public void shouldHaveNoOwnAdvertisements() {
        $x("//h1[normalize-space()='Мои объявления']/following-sibling::h2[normalize-space()='Здесь пока пусто...']")
                .shouldBe(visible);
    }
}
