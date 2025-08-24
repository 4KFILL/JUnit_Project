package pages;

import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.confProperties.ConfProperties;

public class HomePage {

    // Переменные
    private WebDriver driver;
    private Logger logger = LogManager.getLogger(HomePage.class);

    // Локаторы
    @FindBy(css = "a[id='login-desktop']")
    private WebElement login_button;

    // Конструктор
    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
        logger.info("Драйвер инициализирован");
    }

    @Step("Клик по кнопке для перехода на страницу логина")
    public void clickLogginButton() {
        login_button.click();
        logger.info("Клик на кнопку логина, переход по URL: " + ConfProperties.getProperty("path_login"));
    }
}
