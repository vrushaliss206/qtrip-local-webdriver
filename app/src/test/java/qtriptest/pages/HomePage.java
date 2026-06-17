package qtriptest.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
// import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
// import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    private final String url = "https://qtripdynamic-qa-frontend.vercel.app/";

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'Register')]")
    private WebElement registerButton;

    @FindBy(xpath = "//a[contains(text(),'Login')]")
    private WebElement loginButton;

    @FindBy(xpath = "//div[contains(text(),'Logout')]")
    private WebElement logoutButton;

    @FindBy(id = "autocomplete")
    private WebElement searchTextBox;

    @FindBy(id = "results")
    private WebElement searchResultText;

    public void clickLink(WebElement element) {
        element.click();
    }

    public WebElement find_register_web_element() {
        return registerButton;
    }

    public WebElement find_login_web_element() {
        return loginButton;
    }

    public WebElement find_logout_web_element() {
        return logoutButton;
    }

    public boolean isRegisterButtonVisible() {
        return registerButton.isDisplayed() && registerButton.isEnabled();
    }

    public boolean isLoginButtonVisible() {
        return loginButton.isDisplayed() && loginButton.isEnabled();
    }

    public boolean isLogoutVisible() {
        return logoutButton.isDisplayed();
    }
    public void navigateToRegister() {

        driver.get("https://qtripdynamic-qa-frontend.vercel.app/");
    
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("autocomplete")));
    
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Register']")))
            .click();
    }

    public void navigateToLoginPage() {
        driver.get(url);
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.elementToBeClickable(loginButton))
                .click();
    }

    public void logoutUser() {
        if (driver.getPageSource().contains("Logout")) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
            wait.until(ExpectedConditions.visibilityOf(loginButton));
        }
    }
    public String searchCityAndGetTheResult(String city) {

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement searchBox =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("autocomplete")));

    searchBox.clear();
    searchBox.sendKeys(city);

    WebElement result =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("results")));

    return result.getText().toLowerCase();
}

    // public String searchCityAndGetTheResult(String city) {
    //     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    //     wait.until(ExpectedConditions.visibilityOf(searchTextBox));
    //     searchTextBox.clear();
    //     searchTextBox.sendKeys(city);
    //     wait.until(ExpectedConditions.visibilityOf(searchResultText));
    //     return searchResultText.getText().toLowerCase();
    // }
public void selectCityAndNavigate() {

    WebDriverWait wait =
        new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement result =
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("results")));

    result.click();
}
//     public void selectCityAndNavigate() {
//         WebDriverWait wait = 
//         new WebDriverWait(driver, Duration.ofSeconds(10));
//                 wait.until(ExpectedConditions.elementToBeClickable(searchResultText)).click();
//     }
//     public void searchCity(String city) {
//     searchTextBox.clear();
//     searchTextBox.sendKeys(city);
// }

public void navigateToReservationPage() {
    driver.get("https://qtripdynamic-qa-frontend.vercel.app/pages/reservations/");
}
}
