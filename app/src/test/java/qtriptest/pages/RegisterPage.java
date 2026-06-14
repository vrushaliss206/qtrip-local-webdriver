package qtriptest.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class RegisterPage {

    RemoteWebDriver driver;
    private final static String ENDPOINT = "/pages/register/";

    public RegisterPage(RemoteWebDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 20), this);
    }

    @FindBy(name="email")
    WebElement email;

    @FindBy(name="password")
    WebElement password;

    @FindBy(name="confirmpassword")
    WebElement confirmPassword;

    @FindBy(xpath="//button[contains(text(),'Register')]")
    WebElement registerBtn;

    @FindBy(xpath="//h2[text()='Register']")
    WebElement title;

    public boolean registerPageNavigationSucceed(){
        return title.isDisplayed() && driver.getCurrentUrl().contains(ENDPOINT);
    }

    public void registerNewUser(String mail, String pass, String confirm){
        email.sendKeys(mail);
        password.sendKeys(pass);
        confirmPassword.sendKeys(confirm);
        registerBtn.click();
    }
}