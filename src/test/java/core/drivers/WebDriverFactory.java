package core.drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class WebDriverFactory {
    public static WebDriver create(String webDriverName, Object options) {
        switch (webDriverName.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = (options != null) ? (ChromeOptions) options : new ChromeOptions();
                return new ChromeDriver(chromeOptions);
            case "firefox":
                FirefoxOptions firefoxOptions = (options != null) ? (FirefoxOptions) options : new FirefoxOptions();
                return new FirefoxDriver(firefoxOptions);
            default:
                throw new IllegalArgumentException("Unsupported browser: " + webDriverName);
        }
    }
}
