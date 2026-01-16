package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;

    By extendMenu = By.linkText("Extend");
    By communityMenu = By.linkText("Community");
    By photoDirectory = By.linkText("Photo Directory");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openWebsite() {
        driver.get("https://wordpress.org/");
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public void mouseOverExtendAndOpenGetWordPress() {

        System.out.println("Mouse over Extend menu");

        WebElement extend = driver.findElement(extendMenu);
        Actions actions = new Actions(driver);
        actions.moveToElement(extend).perform();

        driver.get("https://wordpress.org/download/");

        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }

        System.out.println("Get WordPress page loaded");
    }


    public void openPhotoDirectory() {

        System.out.println("Clicking Community menu");
        driver.findElement(communityMenu).click();

        System.out.println("Clicking Photo Directory");
        driver.findElement(photoDirectory).click();
    }
}
