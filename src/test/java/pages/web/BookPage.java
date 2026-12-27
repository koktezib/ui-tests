package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class BookPage {
    private static final By TITLE = By.cssSelector(".product_main h1");
    private static final By PRICE = By.cssSelector(".product_main .price_color");
    private static final By CATEGORY = By.cssSelector(".breadcrumb a[href*='/category/books/']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public BookPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Config.timeout());
    }

    public String title() {
        return wait.until(visibilityOfElementLocated(TITLE)).getText();
    }

    public String price() {
        return wait.until(visibilityOfElementLocated(PRICE)).getText();
    }

    public CatalogPage openCategory() {
        wait.until(elementToBeClickable(CATEGORY)).click();
        return new CatalogPage(driver);
    }
}
