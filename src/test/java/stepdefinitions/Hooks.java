package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseTest {

    @Before
    public void setUp() {
        System.out.println("HOOK: Launching browser");
        startBrowser();
    }

    @After
    public void tearDown() {
        System.out.println("HOOK: Closing browser");
        closeBrowser();
    }
}
