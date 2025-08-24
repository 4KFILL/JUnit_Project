package tests;

import core.drivers.WebDriverFactory;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.confProperties.ConfProperties;
import utils.options.Options;

@Epic("Авторизация")
@Feature("Форма входа")
@Story("Успешная авторизация")
@Tag("[POSITIVE]")
@Severity(SeverityLevel.CRITICAL)
public class LoginTest {

    // Переменные
    private WebDriver driver;
    private LoginPage loginPage;
    private Options options;

    @BeforeEach
    public void setUp() {
        try {
            options = new Options();
            driver = WebDriverFactory.create("chrome", options.chromeOptions());
            driver.manage().window().maximize();
            driver.manage().window().setSize(new Dimension(1920, 1080));
            driver.get(ConfProperties.getProperty("path_login"));
            loginPage = new LoginPage(driver);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterEach
    public void setOff() {
        try {
            if (driver != null)
                driver.quit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @Description("Проверка авторизации пользователя, с использованием ввода email" +
            ", password, нажатие кнопки войти")
    public void login() {
        try {
            loginPage.auth(ConfProperties.getProperty("email"), ConfProperties.getProperty("password"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
