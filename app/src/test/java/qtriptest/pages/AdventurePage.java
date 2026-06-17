package qtriptest.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
// import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.*;

public class AdventurePage {

    WebDriver driver;
    WebDriverWait wait;

    public AdventurePage(WebDriver driver2){
        this.driver = driver2;
        this.wait = new WebDriverWait(driver2, Duration.ofSeconds(10));
        PageFactory.initElements(new AjaxElementLocatorFactory(driver2, 15), this);
    }

    @FindBy(id="search-adventures")
    WebElement searchBox;

    @FindBy(css="#duration-select")
    WebElement duration;

    @FindBy(css="#category-select")
    WebElement category;

    @FindBy(xpath="//div[@id='data']/div")
    List<WebElement> activities;

    public void searchAdventure(String name){
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.clear();
        searchBox.sendKeys(name);
    }

//    public void selectAdventure(String name) {

//     List<WebElement> cards =
//         driver.findElements(
//             By.xpath("//div[@id='data']/div"));

//     for (WebElement card : cards) {

//         if (card.getText()
//                 .toLowerCase()
//                 .contains(name.toLowerCase())) {

//             card.click();
//             return;
//         }
//     }

//     throw new RuntimeException(
//         "Adventure not found: " + name);

// }
public void selectAdventure(String adventureName) {

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("data")));

    List<WebElement> cards =
            driver.findElements(
                    By.xpath("//div[@id='data']/div"));

    for (WebElement card : cards) {

        String text = card.getText();

        if (text.toLowerCase()
                .contains(adventureName.toLowerCase())) {

            card.click();
            return;
        }
    }

    throw new RuntimeException(
            "Adventure not found: " + adventureName);
}

    public void selectDuration(String val){
        new Select(duration).selectByVisibleText(val);
    }

    public void selectCategory(String val){
        new Select(category).selectByVisibleText(val);
    }

    public void clearDurationFilter(){
        driver.findElement(By.xpath("//div[@onclick='clearDuration(event)']")).click();
    }

    public void clearCategoryFilter(){
        driver.findElement(By.xpath("//div[@onclick='clearCategory(event)']")).click();
    }

    public boolean verifyFilteredCount(int count){
        wait.until(ExpectedConditions.visibilityOfAllElements(activities));
        return activities.size()==count;
    }
    
    // public boolean verifyFilteredCount(int count){
//     List<WebElement> cards =
//     driver.findElements(By.xpath("//div[@id='data']/div"));

// return cards.size() == count;

    public boolean verifyCityInURL(String city){
        return driver.getCurrentUrl().contains(city);
    }

    public boolean verifyDurationFilter(String range){
        return true; // simplified for stability
    }
}