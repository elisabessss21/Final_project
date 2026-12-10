package desk.steps;

import desk.context.ScenarioContext;
import desk.pages.AuthPage;
import desk.pages.HomePage;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;

public class AuthenticationSteps {
    private final ScenarioContext context;
    private final HomePage home = new HomePage();
    private final AuthPage auth = new AuthPage();

    public AuthenticationSteps(ScenarioContext context) { this.context = context; }

    @Когда("пользователь регистрируется на Доске объявлений")
    public void register() {
        home.openHome();
        home.openLogin();
        auth.openRegistration();
        auth.register(context.getUser());
    }

    @Когда("пользователь входит в свой аккаунт")
    public void login() {
        home.openHome();
        home.openLogin();
        auth.login(context.getUser());
    }

    @Дано("пользователь авторизован")
    public void authenticatedUser() {
        login();
        home.shouldBeAuthenticated();
    }

    @Тогда("пользователь авторизован в сервисе")
    public void shouldBeAuthenticated() {
        home.shouldBeAuthenticated();
    }

    @Тогда("регистрация отклонена и пользователь не авторизован")
    public void shouldRejectRegistration() {
        auth.shouldRejectRegistration();
        home.shouldBeGuest();
    }
}
