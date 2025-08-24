package tests;

import core.drivers.WebDriverFactory;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.AccountInfoPage;
import pages.LoginPage;
import pages.ProfilePage;
import utils.confProperties.ConfProperties;
import utils.options.Options;

import java.util.Collections;
import java.util.Map;

@Disabled("Предварительно нужна авторизация")
@Epic("Профиль")
@Feature("Сохранение настроек пользователя, проверка данных")
@Story("Успешное прохождение теста")
@Tag("[POSITIVE]")
@Severity(SeverityLevel.CRITICAL)
public class ProfileTest {
    // Переменные
    private WebDriver driver;
    private Options options;
    private ProfilePage profilePage;
    private LoginPage loginPage;
    private AccountInfoPage accountInfoPage;

    @BeforeEach
    public void setUp() {
        try {
            options = new Options();
            driver = WebDriverFactory.create("chrome", options.chromeOptions());
            driver.manage().window().maximize();
            driver.manage().window().setSize(new Dimension(1920, 1080));
            driver.get(ConfProperties.getProperty("path_profile"));
            loginPage = new LoginPage(driver);
            accountInfoPage = new AccountInfoPage(driver);
            profilePage = new ProfilePage(driver);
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
    @Description("Проверка ввода и сохранения данных в профиле пользователя, проверка данных")
    public void savedSettingsProfile() {
        driver.get(ConfProperties.getProperty("path_profile"));
        profilePage.uploadImage();
        profilePage.cleanAreaFirstName();
        profilePage.cleanAreaLastName();
        profilePage.enterFirstName("Philipp");
        profilePage.enterLastName("Krasnov");
        profilePage.enterCountryList();
        profilePage.enterLanguagesList();
        profilePage.enterAriaLabel();
        profilePage.enterButtonWait();

        String firstName = profilePage.getFirst_name();
        String lastName = profilePage.getLast_name();
        String countryList = profilePage.getCountry_list();
        String languagesList = profilePage.getLanguages_list();
        String ariaLabel = profilePage.getAria_label();
        String email = profilePage.getEmail();

        Assertions.assertEquals("Philipp", firstName);
        Assertions.assertEquals("Krasnov", lastName);
        Assertions.assertEquals("United States", countryList);
        Assertions.assertEquals("English", languagesList);
        Assertions.assertEquals("Alaska", ariaLabel);
        Assertions.assertEquals("good.boy.f@yandex.ru", email);
    }
}
