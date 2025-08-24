package pages;

import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.confProperties.ConfProperties;

public class LoginPage {

    // Переменные
    private WebDriver driver;
    private Logger logger = LogManager.getLogger(LoginPage.class);

    // Локаторы
    @FindBy(id = "login_email")
    private WebElement email_input;
    @FindBy(id = "password")
    private WebElement password_input;
    @FindBy(id = "loginformsubmit")
    private WebElement button_login;

    // Конструктор
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
        logger.info("Драйвер инициализирован");
    }

    @Step("Ввод email")
    public void enterEmailInput(String email) {
        email_input.sendKeys(email);
        logger.info("Ввод email: " + ConfProperties.getProperty("email"));
    }

    @Step("Ввод password")
    public void enterPasswordInput(String password) {
        password_input.sendKeys(password);
        logger.info("Ввод password: " + ConfProperties.getProperty("password"));
    }

    @Step("Клик по кнопке Войти")
    public void enterButtonLogin() {
        button_login.click();
        logger.info("Нажатие кнопки войти");
    }

    // Авторизация
    @Step("Авторизация")
    public void auth(String email, String password) {
        try {
            enterEmailInput(email);
            enterPasswordInput(password);
            enterButtonLogin();
            logger.info("Авторизация пройдена успешно, переход по URL: " + ConfProperties.getProperty("path_after_login"));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Произошла ошибка при авторизации");
        }
    }
}
