import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "https://stellarburgers.education-services.ru";

    @Before
    public void setUpBrowser() {
        String browser = System.getProperty("browser", "chrome");

        if ("yandex".equalsIgnoreCase(browser)) {
            ChromeOptions options = new ChromeOptions();
            String userHome = System.getProperty("user.home");
            String localAppDataPath = userHome + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";
            String programFilesPath = "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe";

            if (new File(localAppDataPath).exists()) {
                options.setBinary(localAppDataPath);
            } else if (new File(programFilesPath).exists()) {
                options.setBinary(programFilesPath);
            }
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(options);
        } else {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(BASE_URL);
    }

    @After
    public void tearDownBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
