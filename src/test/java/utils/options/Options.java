package utils.options;

import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Collections;
import java.util.Map;

public class Options {
    public ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false
        ));
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-gpu");
        options.addArguments("--start-maximized");        // Попытка максимизировать
        options.addArguments("--force-device-scale-factor=1");
        options.addArguments("headless");
        return options;
    }
}
