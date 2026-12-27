package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.mobile.WikipediaPage;
import utils.Config;

import java.net.MalformedURLException;
import java.net.URI;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class WikipediaTest {
    private AndroidDriver driver;
    private WikipediaPage wikipedia;

    @BeforeMethod
    public void openApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(Config.get("udid"))
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity")
                .setAppWaitActivity("org.wikipedia.*")
                .setNoReset(false);

        driver = new AndroidDriver(URI.create(Config.get("appium.url")).toURL(), options);
        wikipedia = new WikipediaPage(driver);
        wikipedia.skipWelcome();
    }

    @AfterMethod(alwaysRun = true)
    public void closeApp() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Test
    public void emptyHistoryAndBackToExplore() {
        assertEquals(wikipedia.openHistory(), "No recently viewed articles");
        assertTrue(wikipedia.backToExplore());
    }

    @Test
    public void clearButtonRemovesSearchQuery() {
        wikipedia.openSearch();
        String emptyField = wikipedia.searchText();
        wikipedia.enterQuery("Mars");
        assertEquals(wikipedia.searchText(), "Mars");
        wikipedia.clearSearch();
        assertEquals(wikipedia.searchText(), emptyField);
    }

    @Test
    public void languageSearchFiltersList() {
        assertEquals(wikipedia.findLanguage("German"), "Deutsch");
    }

    @Test
    public void searchOpensMarsArticle() {
        wikipedia.openSearch();
        wikipedia.enterQuery("Mars");
        wikipedia.openArticle("Mars");
        assertEquals(wikipedia.articleTitle(), "Mars");
    }
}
