package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static WebDriverWait wait;

    public static void navigateTo(WebDriver driver, String URL) {
        try {
            driver.get(URL);
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                    WebDriver -> ((JavascriptExecutor) WebDriver).executeScript("return document.readyState")
                            .equals("complete"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getCurrentURL(WebDriver driver) {
        String currentURL;
        try {
            currentURL = driver.getCurrentUrl();
        } catch (Exception e) {
            e.printStackTrace();
            currentURL = "Null";
        }
        return currentURL;
    }

    public static void scrolToElement(WebDriver driver, By locator) {
        try {

            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("here it is failed");
        }

    }

    public static void clickOnElement(WebDriver driver, By locator) {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            element.click();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getEementText(WebDriver driver, By locator) {
        String text;
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            text = element.getText();
        } catch (Exception e) {
            e.printStackTrace();
            text = "Null";
        }
        return text;
    }

    public static void clickNextBtn(WebDriver driver, By locator) throws Exception {

        while (true) {
            Thread.sleep(3000);
            List<WebElement> nextBtn = driver.findElements(locator);
            if (nextBtn.isEmpty() || !nextBtn.get(0).isDisplayed()) {
                System.out.println("Reached to last or button hidden");
                break;
            }
            try {
                WebElement Button = wait.until(ExpectedConditions.elementToBeClickable(locator));
                Button.click();
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

    }

    public static Map<String, String> lastMovieDetails(WebDriver driver, By locator) {
        Map<String, String> movieContent = new LinkedHashMap<>();
        try {
            List<WebElement> all = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            WebElement lastMovie = all.get(all.size() - 1);
            WebElement movieRating = lastMovie
                    .findElement(By.xpath(".//badge-shape[contains(@class,'ytBadgeShapeMedia')]"));
            movieContent.put("Rating", movieRating.getText());
            WebElement movieGenre = lastMovie
                    .findElement(By.xpath(".//span[contains(@class,'grid-movie-renderer-metadata')]"));
            String[] genre = movieGenre.getText().trim().split(" ");
            movieContent.put("Genre", genre[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return movieContent;
    }

    public static int parseInt(String text) {
        String digits = text.replaceAll("[^0-9]", "");
        return digits.isEmpty() ? -1 : Integer.parseInt(digits);
    }

    public static Double parseDouble(String text) {
        String digits = text.replaceAll("[^0-9.]", "");
        return digits.isEmpty() ? -1 : Double.parseDouble(digits);
    }

    public static long convertKintoNo(double d) {
        double dd = d * 1000;
        return Math.round(dd);
    }

    public static long convertToNumericValue(String value) {
        // trim the string to remove any leading or triling spaces
        value = value.trim().toUpperCase();
        char lastChar = value.charAt(value.length() - 1);
        int multiplier = 1;
        switch ((lastChar)) {
            case 'K':
                multiplier = 1000;
                break;
            case 'M':
                multiplier = 1000000;
                break;
            case 'B':
                multiplier = 1000000000;
                break;
            default:
                if (Character.isDigit(lastChar)) {
                    return Long.parseLong(value);
                }
                throw new IllegalArgumentException("Invalid format: " + value);
        }
        //Extract the numeric part before the last character
        String numericPart = value.substring(0,value.length()-1);
        double number = Double.parseDouble(numericPart);

        //cCalculate the final value
        return (long) (number * multiplier);
    }

    public static String lastPlaylistTitle(WebDriver driver, By locator) {
        String title;
        try {
            WebElement lastPlaylist = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

            WebElement playlistTitle = lastPlaylist.findElement(
                    By.xpath(".//span[contains(@class,'ytAttributedStringHost ytAttributedStringWhiteSpacePreWrap')]"));
            title = playlistTitle.getText();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Exception occure : " + e);
            title = "Null";
        }
        return title;
    }

    public static int lastPlaylistCount(WebDriver driver, By locator) {
        int count;
        try {
            WebElement lastPlaylist = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            WebElement songsCount = lastPlaylist.findElement(By.xpath(".//div[contains(@class,'ytBadgeShapeText')]"));
            count = parseInt(songsCount.getText());

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
        return count;
    }

    public static String[] newsTitle(WebDriver driver, By Locator) {
        String[] titles;
        try {
            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(Locator));
            System.out.println(elements.size());
            titles = new String[elements.size() - 1];
            for (int i = 0; i < elements.size() - 1; i++) {
                titles[i] = elements.get(i).getText().trim();
            }
            return titles;
        } catch (Exception e) {
            e.printStackTrace();
            return new String[0];
        }

    }

    public static long sumOfLiveWatches(WebDriver driver, By Locator) {
        long sum = 0;
       
        try {
            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(Locator));
            for (int i = 0; i < elements.size(); i++) {
                String text = elements.get(i).getText().trim();
                String[] count = text.split(" ");

              sum += convertToNumericValue(count[0]);

            }
            return sum;
        } catch (Exception e) {
            e.printStackTrace();

            return 0;
        }

    }
}
