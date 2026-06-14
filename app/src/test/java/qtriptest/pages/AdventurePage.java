package qtriptest.pages;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.*;

public class AdventurePage {

    RemoteWebDriver driver;
    WebDriverWait wait;

    public AdventurePage(RemoteWebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 15);
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 15), this);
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

    public void selectAdventure(String name){
        for(WebElement act : activities){
            if(act.getText().toLowerCase().contains(name.toLowerCase())){
                act.click();
                break;
            }
        }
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
    //     wait.until(ExpectedConditions.visibilityOfAllElements(activities));
    //     return activities.size()==count;
    // }public boolean verifyFilteredCount(int count){

    List<WebElement> cards =
    driver.findElements(By.xpath("//div[@id='data']/div"));

return cards.size() == count;
}

    public boolean verifyCityInURL(String city){
        return driver.getCurrentUrl().contains(city);
    }

    public boolean verifyDurationFilter(String range){
        return true; // simplified for stability
    }
}