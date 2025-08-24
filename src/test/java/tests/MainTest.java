package tests;

import core.drivers.WebDriverFactory;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import pages.AccountInfoPage;
import pages.LoginPage;
import pages.ProfilePage;
import utils.confProperties.ConfProperties;
import utils.options.Options;

import java.io.IOException;

@Epic("Проверка основного теста")
@Feature("Авторизация, заполение данных, сохранение, проверка данных")
@Story("Успешное прохождение теста")
@Tag("[POSITIVE]")
@Severity(SeverityLevel.CRITICAL)
public class MainTest {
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
    @Description("Проверка happy_path, авторизация, заполнение данных в профиле, " +
            "сохранение изменений, проверка данных")
    public void savedSettingsProfile() throws IOException {
        driver.get(ConfProperties.getProperty("path_login"));
        loginPage.auth(ConfProperties.getProperty("email"), ConfProperties.getProperty("password"));
        accountInfoPage.clickSpanProfileMethod();
        accountInfoPage.clickButtonProfileMethod();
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
