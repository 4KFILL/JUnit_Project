package pages;

import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.waitUtils.WaitUtils;

import java.io.File;
import java.time.Duration;

public class ProfilePage {

    // Переменные
    private WebDriver driver;
    private String fileName = "images/image.png";
    private Logger logger = LogManager.getLogger(ProfilePage.class);

    // Локаторы
    @FindBy(css = "input[name='first_name']")
    private WebElement first_name;
    @FindBy(css = "input[name='last_name']")
    private WebElement last_name;
    @FindBy(xpath = "//select[@name='country_list']/option[@value='1']")
    private WebElement country_list;
    @FindBy(xpath = "//select[@name='languages_list']/option[@value='1']")
    private WebElement languages_list;
    @FindBy(xpath = "//select[@aria-label]/optgroup[@rel='US']/option[@value='8']")
    private WebElement aria_label;
    @FindBy(name = "email")
    private WebElement email;
    @FindBy(xpath = "//div[@class='centered-block']/button[last()]")
    private WebElement button_enter;
    @FindBy(css = "button[class='photo-veil'][type='button']")
    private WebElement photo_viel;
    @FindBy(css = "input[type='file']")
    private WebElement input_type_file;
    @FindBy(css = "button[name='apply_avatar_btn']")
    private WebElement apply_avatar;
    private final By INPUT_TYPE_FILE = By.cssSelector("input[type='file']");
    private final By PREVIEW = By.xpath("//div[@class='preview']/div/img");


    // Конструктор
    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        logger.info("Драйвер инициализирован");
    }


    // Getter
    public String getFirst_name() {
        return first_name.getAttribute("value");
    }

    public String getLast_name() {
        return last_name.getAttribute("value");
    }

    public String getCountry_list() {
        return country_list.getText();
    }

    public String  getLanguages_list() {
        return languages_list.getText();
    }

    public String getAria_label() {
        return aria_label.getText();
    }

    public String  getEmail() {
        return email.getAttribute("value");
    }

    @Step("Ввод first_name")
    public void enterFirstName(String firstName) {
        first_name.sendKeys(firstName);
        logger.info("Ввод first_name: " + firstName);
    }

    @Step("Ввод last_name")
    public void enterLastName(String lastName) {
        last_name.sendKeys(lastName);
        logger.info("Ввод last_name: " + lastName);
    }

    @Step("Ввод country")
    public void enterCountryList() {
        country_list.click();
        logger.info("Ввод зоны");
    }

    @Step("Ввод language")
    public void enterLanguagesList() {
        languages_list.click();
        logger.info("Ввод languages");
    }

    @Step("Ввод aria")
    public void enterAriaLabel() {
        aria_label.click();
        logger.info("Ввод aria");
    }

    @Step("Очистить first_name")
    public void cleanAreaFirstName() {
        first_name.clear();
        logger.info("Очищено поле first_name");
    }

    @Step("Очистить last_name")
    public void cleanAreaLastName() {
        last_name.clear();
        logger.info("Очищено поле last_name");
    }

    @Step("Клик по кнопке Сохранить настройки")
    public void enterButtonWait() {
        try {
            WaitUtils.waitForClickable(driver, button_enter).click();
            logger.info("Настройки сохранены");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Произошла ошибка при нажатии кнопки сохранения настроек");
        }
    }

    @Step("Загрузка изображения в профиль")
    public void uploadImage() {
        try {
            // Абсолютный путь до файла
            File file = new File(
                    getClass().getClassLoader().getResource(fileName).getFile()
            );
            String filePath = file.getAbsolutePath();
            // Ждем кликабельности кнопки загрузки изображения
            WaitUtils.waitForClickable(driver, photo_viel).click();
            //WaitUtils.waitForVisibility(driver, INPUT_TYPE_FILE).sendKeys(filePath);
            input_type_file.sendKeys(filePath);
            WebElement imgSrc = driver.findElement(PREVIEW);
            String initialSrc = imgSrc.getAttribute("src");
            WebDriverWait waitButton = new WebDriverWait(driver, Duration.ofSeconds(10));
            waitButton.until(d -> {
                String currentSrc = imgSrc.getAttribute("src");
                return !currentSrc.equals(initialSrc);
            });
            WaitUtils.waitForClickable(driver, apply_avatar).click();
            logger.info("Изображение загруженно успешно: " + fileName);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("При загрузке изображения возникли ошибки");
        }
    }
}
