package qtriptest.pages;

import org.openqa.selenium.By;
// import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    RemoteWebDriver driver;
    private final static String ENDPOINT = "/pages/login";

    public LoginPage(RemoteWebDriver driver){
        this.driver = driver;
    }

    public boolean isLoginPageNavigationSucceded(){
        return driver.getCurrentUrl().contains(ENDPOINT);
    }

    public void performLogin(String email, String password){

        WebDriverWait wait = new WebDriverWait(driver, 15);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")))
                .sendKeys(email);

        driver.findElement(By.name("password")).sendKeys(password);

        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

        wait.until(ExpectedConditions.urlToBe(
                "https://qtripdynamic-qa-frontend.vercel.app/"));
    }
}