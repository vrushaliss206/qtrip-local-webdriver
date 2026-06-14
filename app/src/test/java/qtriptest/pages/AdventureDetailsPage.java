package qtriptest.pages;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.*;

public class AdventureDetailsPage {

    RemoteWebDriver driver;
    WebDriverWait wait;

    public AdventureDetailsPage(RemoteWebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,15);
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,15), this);
    }

    @FindBy(name="name")
    WebElement name;

    @FindBy(name="date")
    WebElement date;

    @FindBy(name="person")
    WebElement persons;

    @FindBy(css="button.reserve-button")
    WebElement reserveBtn;

    @FindBy(xpath="//a[text()='Reservations']")
    WebElement reservationLink;

    @FindBy(id="no-reservation-banner")
    WebElement banner;

    public void reserveAdventure(String n, String d, String p){
        name.sendKeys(n);
        String[] parts=d.split("-");
        date.sendKeys(parts[2]+"-"+parts[1]+"-"+parts[0]);
        persons.sendKeys(p);
        reserveBtn.click();
    }

    public boolean isBookingSuccessful(){
        return new WebDriverWait(driver,15)
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("reserved-banner")))
                .isDisplayed();
    }

    public void goToHistoryPage(){
        reservationLink.click();
    }

    public boolean cancelAllBookings(){
        List<WebElement> rows = driver.findElements(By.xpath("//tbody[@id='reservation-table']/tr"));
        for(WebElement row:rows){
            row.findElement(By.cssSelector(".cancel-button")).click();
        }
        driver.navigate().refresh();
        return true;
    }

    public boolean isAdventureDetailsPage(){
        return driver.getCurrentUrl().contains("detail");
    }
}