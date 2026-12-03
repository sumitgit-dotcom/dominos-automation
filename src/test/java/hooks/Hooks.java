package hooks;

import org.openqa.selenium.WebDriver;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtil;

public class Hooks {
	
	@Before
    public void setUp(Scenario scenario) {
        System.out.println("Starting scenario: " + scenario.getName());
        BaseTest.initDriver();
    }
	
	@After
    public void tearDown(Scenario scenario) {
        WebDriver driver = BaseTest.getDriver();
        if (driver != null) {
            if (scenario.isFailed()) {
                byte[] screenshot = ScreenshotUtil.captureScreenshot(driver, "FAILED_" + scenario.getName());
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            }
        }
        BaseTest.quitDriver();
    }

}
