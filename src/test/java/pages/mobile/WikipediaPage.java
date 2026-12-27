package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class WikipediaPage {
    private final WebDriverWait wait;

    public WikipediaPage(AndroidDriver driver) {
        wait = new WebDriverWait(driver, Config.timeout());
    }

    private By id(String name) {
        return AppiumBy.id("org.wikipedia:id/" + name);
    }

    private void tap(String name) {
        wait.until(elementToBeClickable(id(name))).click();
    }

    public void skipWelcome() {
        tap("fragment_onboarding_skip_button");
        wait.until(visibilityOfElementLocated(id("search_container")));
    }

    public String openHistory() {
        tap("nav_tab_search");
        return wait.until(visibilityOfElementLocated(id("history_empty_title"))).getText();
    }

    public boolean backToExplore() {
        tap("nav_tab_explore");
        return wait.until(visibilityOfElementLocated(id("search_container"))).isDisplayed();
    }

    public void openSearch() {
        tap("search_container");
    }

    public void enterQuery(String query) {
        wait.until(elementToBeClickable(id("search_src_text"))).sendKeys(query);
    }

    public String searchText() {
        return wait.until(visibilityOfElementLocated(id("search_src_text"))).getText();
    }

    public void clearSearch() {
        tap("search_close_btn");
        wait.until(invisibilityOfElementLocated(id("search_close_btn")));
    }

    public void openArticle(String title) {
        By result = AppiumBy.androidUIAutomator("new UiSelector()"
                + ".resourceId(\"org.wikipedia:id/page_list_item_title\").text(\"" + title + "\")");
        wait.until(elementToBeClickable(result)).click();
    }

    public String articleTitle() {
        By article = By.xpath("//android.webkit.WebView[@text != '']");
        return wait.until(visibilityOfElementLocated(article)).getText();
    }

    public String findLanguage(String language) {
        tap("nav_tab_more");
        tap("main_drawer_settings_container");
        wait.until(elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Wikipedia languages\")"))).click();
        wait.until(elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Add language\")"))).click();
        tap("menu_search_language");
        wait.until(elementToBeClickable(id("search_src_text"))).sendKeys(language);
        wait.until(textToBePresentInElementLocated(id("language_subtitle"), language));
        return wait.until(visibilityOfElementLocated(id("localized_language_name"))).getText();
    }
}
