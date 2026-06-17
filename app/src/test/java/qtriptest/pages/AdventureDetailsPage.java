package qtriptest.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
// import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.*;

public class AdventureDetailsPage {

    WebDriver driver;
    WebDriverWait wait;

    public AdventureDetailsPage(WebDriver driver2) {
        this.driver = driver2;
        this.wait = new WebDriverWait(driver2, Duration.ofSeconds(10));
        PageFactory.initElements(new AjaxElementLocatorFactory(driver2, 15), this);
    }

    @FindBy(name = "name")
    WebElement name;

    @FindBy(name = "date")
    WebElement date;

    @FindBy(name = "person")
    WebElement persons;

    @FindBy(css = "button.reserve-button")
    WebElement reserveBtn;

    @FindBy(xpath = "//a[text()='Reservations']")
    WebElement reservationLink;

    @FindBy(id = "no-reservation-banner")
    WebElement banner;

    public void reserveAdventure(String n, String d, String p) {
        // name.clear();
        // name.sendKeys(n);
        // date.clear();
        // String[] parts = d.split("-");
        // String formattedDate =
        // parts[2] + "-" + parts[1] + "-" + parts[0];
        // date.sendKeys(formattedDate);
        // persons.clear();
        // persons.sendKeys(p);

        wait.until(ExpectedConditions.visibilityOf(name));

        name.sendKeys(n);
        String[] parts = d.split("-");
        date.sendKeys(parts[2] + "-" + parts[1] + "-" + parts[0]);
        persons.click();
        persons.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        persons.sendKeys(Keys.DELETE);
        persons.sendKeys(p);
        reserveBtn.click();
       
    }

    public boolean isBookingSuccessful() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("reserved-banner")))
                .isDisplayed();
    }

    public void goToHistoryPage() {
        reservationLink.click();
    }

    public boolean cancelAllBookings() {
        List<WebElement> rows = driver.findElements(By.xpath("//tbody[@id='reservation-table']/tr"));
        for (WebElement row : rows) {
            row.findElement(By.cssSelector(".cancel-button")).click();
        }
        driver.navigate().refresh();
        return true;
    }

    public boolean isAdventureDetailsPage() {
        return driver.getCurrentUrl().contains("detail");
    }
}