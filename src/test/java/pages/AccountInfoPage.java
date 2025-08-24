package pages;

import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.confProperties.ConfProperties;
import utils.waitUtils.WaitUtils;

public class AccountInfoPage {

    // Переменные
    private WebDriver driver;
    private Logger logger = LogManager.getLogger(AccountInfoPage.class);

    // Локаторы
    @FindBy(xpath = "//li/a[@href='/profile/settings']")
    private WebElement button_profile;
    @FindBy(xpath = "//a/div[@class='my-name']/span[@class='full-name']")
    private WebElement clickSpanProfile;
    private final By BUTTON_PROFILE = By.xpath("//li/a[@href='/profile/settings']");
    private final By CLICK_SPAN_PROFILE = By.xpath("//a/div[@class='my-name']/span[@class='full-name']");

    // Конструктор
    public AccountInfoPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
        logger.info("Драйвер инициализирован");
    }

    @Step("Клик по кнопке для открытия меню")
    public void clickSpanProfileMethod() {
        WaitUtils.waitForClickable(driver, clickSpanProfile).click();
        logger.info("Нажатие кнопки для открытия бара");
    }

    @Step("Клик по кнопке для перехода в профиль")
    public void clickButtonProfileMethod() {
        WaitUtils.waitForClickable(driver, button_profile).click();
        logger.info("Нажатие кнопки для перехода в профиль, переход по URL: " + ConfProperties.getProperty("path_profile"));
    }
}
