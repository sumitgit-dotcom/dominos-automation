package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.DominosHomePage;

public class DominosSteps {

    private static final String MAIN_URL = "https://www.dominos.co.in/";
    private DominosHomePage homePage;

    private DominosHomePage getHomePage() {
        WebDriver driver = BaseTest.getDriver();
        Assert.assertNotNull(driver, "WebDriver is not initialized. Check Hooks and glue.");
        if (homePage == null) {
            homePage = new DominosHomePage(driver);
        }
        return homePage;
    }

    @Given("I open the Domino's main website")
    public void i_open_the_dominos_main_website() {
        getHomePage().open(MAIN_URL);
    }

    @When("I click on OUR MENU in the header")
    public void i_click_on_our_menu_in_the_header() {
        getHomePage().clickOurMenu();
    }

    @When("I select the {string} category")
    public void i_select_the_category(String categoryName) {
        getHomePage().selectCategory(categoryName);
    }

    @When("I view the item {string}")
    public void i_view_the_item(String itemName) {
        getHomePage().focusItem(itemName);
    }

    @When("I click Order Now for {string}")
    public void i_click_order_now_for(String itemName) {
        getHomePage().clickOrderNow(itemName);
    }
}