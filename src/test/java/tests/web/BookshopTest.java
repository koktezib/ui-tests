package tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.BookPage;
import pages.web.CatalogPage;
import utils.Config;
import utils.WebDriverFactory;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

public class BookshopTest {
    private WebDriver driver;
    private CatalogPage catalog;

    @BeforeMethod
    public void openCatalog() {
        driver = WebDriverFactory.create();
        catalog = new CatalogPage(driver);
        catalog.open(Config.get("web.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Test
    public void mainPageShowsFirstTwentyBooks() {
        assertEquals(catalog.heading(), "All products");
        assertEquals(catalog.pageNumber(), "Page 1 of 50");
        assertEquals(catalog.titles().size(), 20);
    }

    @DataProvider
    public Object[][] categories() {
        return new Object[][] {
                {"Travel", 11, "It's Only the Himalayas"},
                {"Classics", 19, "The Secret Garden"}
        };
    }

    @Test(dataProvider = "categories")
    public void categoryShowsExpectedBooks(String category, int count, String book) {
        catalog.selectCategory(category);
        assertEquals(catalog.heading(), category);
        List<String> titles = catalog.titles();
        assertEquals(titles.size(), count);
        assertTrue(titles.contains(book), "В категории " + category + " нет книги " + book);
    }

    @Test
    public void nextAndPreviousSwitchPages() {
        List<String> firstPage = catalog.titles();
        catalog.nextPage();
        assertEquals(catalog.pageNumber(), "Page 2 of 50");
        assertNotEquals(catalog.titles(), firstPage);

        catalog.previousPage();
        assertEquals(catalog.pageNumber(), "Page 1 of 50");
        assertEquals(catalog.titles(), firstPage);
    }

    @Test
    public void bookTitleAndPriceMatchCatalog() {
        String title = catalog.titles().get(0);
        String price = catalog.firstPrice();
        BookPage book = catalog.openFirstBook();
        assertEquals(book.title(), title);
        assertEquals(book.price(), price);
    }

    @Test
    public void breadcrumbOpensCategoryContainingTheBook() {
        BookPage book = catalog.openFirstBook();
        String title = book.title();
        CatalogPage category = book.openCategory();
        assertEquals(category.heading(), "Poetry");
        assertTrue(category.titles().contains(title), "Книга не найдена в своём разделе");
    }

    @Test
    public void homeLinkReturnsToFullCatalog() {
        catalog.selectCategory("Travel");
        assertEquals(catalog.heading(), "Travel");
        catalog.goHome();
        assertEquals(catalog.heading(), "All products");
        assertEquals(catalog.pageNumber(), "Page 1 of 50");
    }
}
