package desk.pages;

import com.codeborne.selenide.SelenideElement;
import desk.model.User;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.*;

public class AuthPage {
    private final SelenideElement email = $("input[name='email']");
    private final SelenideElement password = $("input[name='password']");
    private final SelenideElement confirmation = $("input[name='submitPassword']");
    private final SelenideElement registerLink = $x("//*[self::button or self::a][normalize-space()='Нет аккаунта']");
    private final SelenideElement registerButton = $x("//button[normalize-space()='Создать аккаунт']");
    private final SelenideElement loginButton = $x("//button[normalize-space()='Войти']");
    private final SelenideElement error = $x("//span[normalize-space()='Ошибка'] | //*[@role='alert' and contains(.,'Ошибка')]");

    public void openRegistration() { registerLink.shouldBe(visible, enabled).click(); }

    private void fillCredentials(User user) {
        email.shouldBe(visible).setValue(user.getEmail());
        password.shouldBe(visible).setValue(user.getPassword());
    }

    public void register(User user) {
        fillCredentials(user);
        confirmation.shouldBe(visible).setValue(user.getPassword());
        registerButton.shouldBe(visible, enabled).click();
    }

    public void login(User user) {
        fillCredentials(user);
        loginButton.shouldBe(visible, enabled).click();
    }

    public void shouldRejectRegistration() {
        error.shouldBe(visible);
        registerButton.shouldBe(visible);
    }
}
