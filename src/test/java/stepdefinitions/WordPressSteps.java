package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;

import org.openqa.selenium.By;
import org.testng.Assert;
import pages.HomePage;
import pages.DownloadPage;
import pages.PhotoDirectoryPage;

public class WordPressSteps extends BaseTest {

    HomePage home;
    DownloadPage download;
    PhotoDirectoryPage photo;

    @Given("user opens wordpress site")
    public void openSite() {
        home = new HomePage(driver);
        home.openWebsite();
    }

    @Then("title should contain wordpress")
    public void verifyTitle() {
        Assert.assertTrue(home.getTitle().contains("WordPress"));
    }

    @When("user performs mouse action and opens Get WordPress")
    public void openGetWordPress() {
        home.mouseOverExtendAndOpenGetWordPress();
    }

    @Then("Get WordPress text should be displayed")
    public void verifyGetWordPressText() {
        String heading = driver.findElement(By.tagName("h1")).getText();
        Assert.assertEquals(heading, "Get WordPress");
    }


    @When("user opens photo directory")
    public void openPhotoDirectory() {
        home.openPhotoDirectory();
        photo = new PhotoDirectoryPage(driver);
        photo.searchPhoto("nature");
    }

    @Then("images should be displayed")
    public void verifyImages() {
        Assert.assertTrue(photo.getImageCount() > 0);
    }
}
