package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DominosHomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By clickableSelector =
            By.cssSelector("a[href], button, [role='link'], [role='button']");

    public DominosHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open(String url) {
        driver.get(url);
        wait.until(d -> "complete".equals(
                ((JavascriptExecutor) d).executeScript("return document.readyState")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        System.out.println("Loaded URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());
    }

    public List<String> getClickableLinks() {
        List<WebElement> candidates = driver.findElements(clickableSelector);
        Set<String> uniqueEntries = new LinkedHashSet<>();

        for (WebElement el : candidates) {
            if (!el.isDisplayed() || !el.isEnabled()) {
                continue;
            }

            String tag = el.getTagName().toLowerCase();
            String href = el.getAttribute("href");

            if ("a".equals(tag)) {
                if (href == null || href.trim().isEmpty()
                        || href.trim().startsWith("javascript:")
                        || "#".equals(href.trim())) {
                    continue;
                }
            }

            String label = el.getText().trim();
            if (label.isEmpty()) {
                label = el.getAttribute("aria-label");
                label = (label != null && !label.trim().isEmpty())
                        ? label.trim()
                        : "[" + tag + "]";
            }

            if (href != null && !href.trim().isEmpty()) {
                uniqueEntries.add(label + " -> " + href.trim());
            } else {
                uniqueEntries.add(label + " (" + tag + ")");
            }
        }

        return new ArrayList<>(uniqueEntries);
    }
}