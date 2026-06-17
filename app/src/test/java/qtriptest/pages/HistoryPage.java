package qtriptest.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
// import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HistoryPage {

    private WebDriver driver;
    private static String END_POINT = "/pages/adventures/reservations";

    public HistoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 15), this);
    }

    @FindBy(xpath = "//tbody[@id='reservation-table']/tr")
    private List<WebElement> reservationList;

    @FindBy(id = "no-reservation-banner")
    private WebElement noReservationBanner;

    public boolean isHistoryPageNavigationSucceded() {
        return driver.getCurrentUrl().contains(END_POINT);
    }

    public boolean cancelAllReservation() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        while (true) {

            List<WebElement> records = driver.findElements(
                    By.xpath("//tbody[@id='reservation-table']/tr"));

            if (records.isEmpty()) {
                break;
            }

            WebElement firstRecord = records.get(0);

            WebElement cancelBtn = firstRecord.findElement(
                    By.xpath(".//button[contains(text(),'Cancel')]"));

            cancelBtn.click();

            wait.until(ExpectedConditions.stalenessOf(firstRecord));
        }

        driver.navigate().refresh();

        wait.until(ExpectedConditions.visibilityOf(noReservationBanner));

        return noReservationBanner.getText()
                .contains("Oops! You have not made any reservations yet!");
    }
}