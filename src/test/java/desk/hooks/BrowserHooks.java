package desk.hooks;

import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BrowserHooks {
    @After
    public void closeBrowser(Scenario scenario) {
        try {
            if (scenario.isFailed() && WebDriverRunner.hasWebDriverStarted()) {
                try {
                    byte[] image = ((TakesScreenshot) WebDriverRunner.getWebDriver()).getScreenshotAs(OutputType.BYTES);
                    scenario.attach(image, "image/png", "Состояние страницы при ошибке");
                } catch (WebDriverException ignored) {
                    scenario.log("Скриншот недоступен: окно браузера закрыто или сессия потеряна.");
                }
            }
        } finally {
            closeWebDriver();
        }
    }
}
