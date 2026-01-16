package base;

import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class BaseTest {

    public static WebDriver driver;

    public void startBrowser() {
        driver = DriverFactory.initDriver();
    }

    public void closeBrowser() {
        driver.quit();
    }
}
