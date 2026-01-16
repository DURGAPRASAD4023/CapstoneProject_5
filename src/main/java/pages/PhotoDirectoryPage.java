package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PhotoDirectoryPage {

    WebDriver driver;

    By searchBox = By.id("search");
    By images = By.tagName("img");

    public PhotoDirectoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchPhoto(String name) {
        driver.findElement(searchBox).sendKeys(name);
    }

    public int getImageCount() {
        return driver.findElements(images).size();
    }
}
