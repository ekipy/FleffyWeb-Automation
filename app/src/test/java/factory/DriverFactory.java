package factory;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    public static WebDriver driver;

    public static void initDriver(){
    //WebDriver duluan memastikan chromeDriver versinya cocok
        WebDriverManager.chromedriver().setup();

        //Membuat chromoption ketika menjalankan chromedriver nanti apa yang disable/enable
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-features=PasswordLeakDetection");
        options.addArguments("--disable-features=PasswordManagerUI");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--incognito");
        //headless
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1200");
        options.addArguments("--force-device-scale-factor=1");
        options.addArguments("--disable-gpu");
        options.addArguments("--start-maximized");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
    
}
