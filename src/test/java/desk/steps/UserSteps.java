package desk.steps;

import desk.api.UserApi;
import desk.context.ScenarioContext;
import desk.data.TestData;
import io.cucumber.java.ru.Дано;

public class UserSteps {
    private final ScenarioContext context;
    private final TestData data = new TestData();
    private final UserApi api = new UserApi();

    public UserSteps(ScenarioContext context) { this.context = context; }

    @Дано("новый пользователь с уникальным email")
    public void uniqueUser() {
        context.setUser(data.newUser());
    }

    @Дано("зарегистрированный пользователь")
    public void registeredUser() {
        context.setUser(data.newUser());
        api.register(context.getUser());
    }
}
