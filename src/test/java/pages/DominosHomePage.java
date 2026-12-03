package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DominosHomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Common / static locators
    private final By ourMenuLink = By.xpath("//a[normalize-space()='OUR MENU']");

    public DominosHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Dynamic locator builders for reusable actions
    private By categoryLocator(String categoryName) {
        return By.xpath("//span[contains(normalize-space(),'" + categoryName + "')]");
    }

    private By itemLocator(String itemName) {
        return By.xpath("//span[normalize-space()='" + itemName + "']");
    }

    private By orderNowForItem(String itemName) {
        return By.xpath("//span[normalize-space()='" + itemName + "']/ancestor::*[self::div or self::li][contains(@class,'card') or position()<=6]//button[normalize-space()='Order Now']");
    }

    public void open(String url) {
        driver.get(url);
        wait.until(d -> "complete".equals(
                ((JavascriptExecutor) d).executeScript("return document.readyState")));
    }

    public void clickOurMenu() {
        clickElement(ourMenuLink);
    }

    public void selectCategory(String categoryName) {
        clickElement(categoryLocator(categoryName));
    }

    public void focusItem(String itemName) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(itemLocator(itemName)));
        scrollIntoView(el);
    }

    public void clickOrderNow(String itemName) {
        // Fallback to your specific section locator if needed
        clickElement(orderNowForItem(itemName));
    }

    private void clickElement(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        scrollIntoView(el);
        el.click();
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
    }
}