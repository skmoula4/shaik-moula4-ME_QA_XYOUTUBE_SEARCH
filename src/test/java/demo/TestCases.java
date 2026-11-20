package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.Map;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider { // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        public static By sideMenuBtn = By.xpath("//yt-icon-button[@id='guide-button']/button[@aria-label='Guide']");

        @Test
        public void testCase01() {
                String currentUrl = Wrappers.getCurrentURL(driver);
                System.out.println(currentUrl);
                Assert.assertEquals(currentUrl, "https://www.youtube.com/",
                                "Expected URL not found in the current URL");
                Wrappers.clickOnElement(driver, sideMenuBtn);
                By about = By.xpath("//a[contains(text(),'About')]");
                Wrappers.scrolToElement(driver, about);
                Wrappers.clickOnElement(driver, about);
                By aboutMessage = By.xpath("//div[contains(@class,'glue-grid__col--span-10-xl')]");
                String message = Wrappers.getEementText(driver, aboutMessage);
                System.out.println(message);
        }

        @Test
        public void testCase02() throws Exception {
                Wrappers.clickOnElement(driver, sideMenuBtn);
                By moviesLoctor = By.xpath("//yt-formatted-string[contains(text(),'Movies & TV')]");
                Wrappers.clickOnElement(driver, moviesLoctor);
                By nextBtn = By.xpath(
                                "//span[contains(text(),'Top selling')]/ancestor::div[@id='dismissible']//button[@aria-label='Next']");

                Wrappers.clickNextBtn(driver, nextBtn);
                By movieList = By.xpath(
                                "//span[contains(text(),'Top selling')]/ancestor::div[@id='dismissible']//child::ytd-grid-movie-renderer");

                Map<String, String> map = Wrappers.lastMovieDetails(driver, movieList);
                SoftAssert softAssert = new SoftAssert();
                softAssert.assertTrue(map.get("Rating").equals("A") || map.get("Rating").equals("U")
                                || map.get("Rating").equals("U/A 13+") || map.get("Rating").equals("U/A"));
                softAssert.assertTrue(map.get("Genre").equals("Comedy") || map.get("Genre").equals("Animation")
                                || map.get("Genre").equals("Drama"));
                softAssert.assertAll();
        }

        @Test
        public void testCase03() throws Exception {

                Wrappers.clickOnElement(driver, sideMenuBtn);
                By musicLocator = By.xpath("//a[@title='Music']");
                Wrappers.clickOnElement(driver, musicLocator);

                By playlistLoctor = By.xpath("((//ytd-rich-shelf-renderer)[1]//child::div[@id='content'])[last()]");

                Wrappers.scrolToElement(driver, playlistLoctor);

                String title = Wrappers.lastPlaylistTitle(driver, playlistLoctor);
                System.out.println("Playlist title is : " + title);
                int count = Wrappers.lastPlaylistCount(driver, playlistLoctor);
                System.out.println("Playlist count is : " + count);

                SoftAssert softAssert = new SoftAssert();
                softAssert.assertTrue(count <= 55, "The number of tracks listed is grater than 50");
                softAssert.assertAll();
        }

        @Test
        public void testCase04() throws Exception {
                String NewsSectionxpath = "//span[contains(text(),'Live Now - News')]";
                String ancestor = "/ancestor::div[@id='dismissible']";
                Wrappers.clickOnElement(driver, sideMenuBtn);
                By liveLocator = By.xpath("//yt-formatted-string[contains(text(),'Live')]");
                Wrappers.clickOnElement(driver, liveLocator);
                By NewsSection = By.xpath(NewsSectionxpath);

                Wrappers.scrolToElement(driver, NewsSection);

                By newsTitlesEl = By.xpath(NewsSectionxpath + ancestor + "//child::h3");
                By liveCountsEl = By.xpath(
                                NewsSectionxpath + ancestor + "//child::span[contains(@class,'ytd-video-meta-block')]");
                String[] titles = Wrappers.newsTitle(driver, newsTitlesEl);
                for (String title : titles) {
                        System.out.println("Title : " + title);
                }

                long sumOfLiveCount = Wrappers.sumOfLiveWatches(driver, liveCountsEl);
                System.out.println("The sum of all news live watchings is:  " + sumOfLiveCount);
        }

        @BeforeMethod
        public void startBeforeMethod() {
                Wrappers.navigateTo(driver, "https://www.youtube.com/");
        }

        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}