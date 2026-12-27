package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class CatalogPage {
    private static final By HEADING = By.cssSelector(".page-header h1");
    private static final By TITLES = By.cssSelector(".product_pod h3 a");
    private static final By FIRST_PRICE = By.cssSelector(".product_pod .price_color");
    private static final By PAGE_NUMBER = By.cssSelector(".pager .current");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CatalogPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Config.timeout());
    }

    public void open(String url) {
        driver.get(url);
    }

    public String heading() {
        return wait.until(visibilityOfElementLocated(HEADING)).getText();
    }

    public List<String> titles() {
        wait.until(visibilityOfElementLocated(TITLES));
        return driver.findElements(TITLES).stream()
                .map(link -> link.getDomAttribute("title"))
                .toList();
    }

    public String firstPrice() {
        return wait.until(visibilityOfElementLocated(FIRST_PRICE)).getText();
    }

    public String pageNumber() {
        return wait.until(visibilityOfElementLocated(PAGE_NUMBER)).getText();
    }

    public void selectCategory(String name) {
        wait.until(elementToBeClickable(By.linkText(name))).click();
    }

    public void nextPage() {
        wait.until(elementToBeClickable(By.cssSelector(".pager .next a"))).click();
    }

    public void previousPage() {
        wait.until(elementToBeClickable(By.cssSelector(".pager .previous a"))).click();
    }

    public void goHome() {
        wait.until(elementToBeClickable(By.linkText("Home"))).click();
    }

    public BookPage openFirstBook() {
        wait.until(elementToBeClickable(TITLES)).click();
        return new BookPage(driver);
    }
}
