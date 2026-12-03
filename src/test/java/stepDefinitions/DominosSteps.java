package stepDefinitions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DominosHomePage;
import utils.ScreenshotUtil;

public class DominosSteps {

    private final String targetUrl =
            "https://pizzaonline.dominos.co.in/jfl-discovery-ui/en/dt/home-guest/6585R?v=463762971";

    private DominosHomePage homePage;
    private List<String> clickableLinks;

    private WebDriver getDriver() {
        WebDriver driver = BaseTest.getDriver();
        Assert.assertNotNull(driver, "WebDriver is null. Ensure Hooks (@Before) ran and glue includes 'hooks'.");
        return driver;
    }

    private DominosHomePage getHomePage() {
        if (homePage == null) {
            homePage = new DominosHomePage(getDriver());
        }
        return homePage;
    }

    @Given("I launch the Chrome browser")
    public void i_launch_the_chrome_browser() {
        getDriver();
    }

    @When("I navigate to the Domino's home page")
    public void i_navigate_to_the_dominos_home_page() {
        getHomePage().open(targetUrl);
    }

    @Then("I verify the page title is displayed")
    public void i_verify_the_page_title_is_displayed() {
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(d -> !d.getTitle().isEmpty());
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
        ScreenshotUtil.captureScreenshot(driver, "dominos_home");
    }

    @Then("I close the browser")
    public void i_close_the_browser() {
        // Handled in @After hook via BaseTest.quitDriver()
    }

    @Given("I am on the Domino's home page")
    public void i_am_on_the_dominos_home_page() {
        getHomePage().open(targetUrl);
    }

    @When("I collect all clickable links on the home page")
    public void i_collect_all_clickable_links_on_the_home_page() {
        clickableLinks = getHomePage().getClickableLinks();
    }

    @Then("I print all clickable links to the console")
    public void i_print_all_clickable_links_to_the_console() {
        System.out.println("Total unique clickable links found: " + clickableLinks.size());
        for (int i = 0; i < clickableLinks.size(); i++) {
            System.out.println((i + 1) + ". " + clickableLinks.get(i));
        }
    }
}