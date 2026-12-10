package desk.steps;

import desk.context.ScenarioContext;
import desk.data.TestData;
import desk.pages.AdvertisementForm;
import desk.pages.AdvertisementDetailsPage;
import desk.pages.HomePage;
import desk.pages.ProfilePage;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import static com.codeborne.selenide.Selenide.refresh;

public class AdvertisementSteps {
    private final ScenarioContext context;
    private final TestData data = new TestData();
    private final HomePage home = new HomePage();
    private final AdvertisementForm form = new AdvertisementForm();
    private final AdvertisementDetailsPage details = new AdvertisementDetailsPage();
    private final ProfilePage profile = new ProfilePage();

    public AdvertisementSteps(ScenarioContext context) { this.context = context; }

    @Когда("пользователь публикует новое объявление")
    public void create() {
        context.setOriginal(data.newAdvertisement());
        home.openCreation();
        form.create(context.getOriginal());
    }

    @Тогда("новое объявление отображается в его личном кабинете")
    public void shouldBeCreated() {
        home.openProfile();
        profile.shouldContain(context.getOriginal());
        refresh();
        profile.shouldContain(context.getOriginal());
    }

    @Дано("у пользователя есть собственное опубликованное объявление")
    public void existingAdvertisement() {
        create();
        shouldBeCreated();
    }

    @Когда("пользователь изменяет название, описание и цену своего объявления")
    public void update() {
        context.setUpdated(data.updatedAdvertisement());
        profile.edit(context.getOriginal());
        form.shouldContain(context.getOriginal());
        form.update(context.getUpdated());
    }

    @Тогда("в личном кабинете отображаются сохранённые изменения объявления")
    public void shouldBeUpdated() {
        home.openProfile();
        profile.shouldContain(context.getUpdated());
        profile.shouldNotContain(context.getOriginal().getTitle());
        refresh();
        profile.shouldContain(context.getUpdated());
        profile.edit(context.getUpdated());
        form.shouldContain(context.getUpdated());
    }

    @Когда("пользователь удаляет своё объявление")
    public void delete() {
        home.openAdvertisement(context.getOriginal().getTitle());
        details.delete(context.getOriginal());
    }

    @Тогда("удалённое объявление отсутствует в его личном кабинете")
    public void shouldBeDeleted() {
        home.shouldBeHome();
        home.openProfile();
        profile.shouldNotContain(context.getOriginal().getTitle());
        profile.shouldHaveNoOwnAdvertisements();
        refresh();
        profile.shouldHaveNoOwnAdvertisements();
        profile.shouldNotContain(context.getOriginal().getTitle());
    }
}
