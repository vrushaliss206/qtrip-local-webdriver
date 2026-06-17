package qtriptest.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    private final static String ENDPOINT = "/pages/login";

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public boolean isLoginPageNavigationSucceded(){
        return driver.getCurrentUrl().contains(ENDPOINT);
    }
    public void performLogin(String email, String password) {

    WebDriverWait wait =
        new WebDriverWait(driver, Duration.ofSeconds(15));

    wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.name("email")));

    // driver.findElement(By.name("email")).clear();
    driver.findElement(By.name("email")).sendKeys(email);

    // driver.findElement(By.name("password")).clear();fc                                            
    driver.findElement(By.name("password")).sendKeys(password);

    driver.findElement(
            By.xpath("//button[contains(text(),'Login')]"))
            .click();


    // public void performLogin(String email, String password){

    //     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    //     wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")))
    //             .sendKeys(email);

    //     driver.findElement(By.name("password")).sendKeys(password);

    //     driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

    //     // wait.until(ExpectedConditions.urlToBe(
    //     //         "https://qtripdynamic-qa-frontend.vercel.app/"));

        wait.until(ExpectedConditions.or(
            ExpectedConditions.urlContains("vercel.app/"),
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(text(),'Logout')]"))));
    }
}