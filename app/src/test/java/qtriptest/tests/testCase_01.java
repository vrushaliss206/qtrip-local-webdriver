package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.*;

import org.openqa.selenium.WebDriver;
// import java.net.MalformedURLException;
// import java.net.URL;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
// import org.testng.asserts.SoftAssert;

public class testCase_01 {
    public WebDriver driver;
    RegisterPage registerPage;
    LoginPage loginPage;
    HomePage homePage;
    AdventurePage adventurePage;

    @BeforeMethod(alwaysRun = true)
    public void setup() throws Exception {

        driver = DriverSingleton.getDriver();

        driver.get(
                "https://qtripdynamic-qa-frontend.vercel.app/");

        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        adventurePage = new AdventurePage(driver);
    }

    @Test(description = "Verify user registration flow", priority = 1, groups = {
            "Login Flow" }, dataProvider = "data-provider", dataProviderClass = DP.class)
    public void TestCase01(String username, String password) throws InterruptedException {
        String uniqueEmail = username.split("@")[0] + System.currentTimeMillis() + "@gmail.com";
        homePage.navigateToRegister();
        registerPage.registerPageNavigationSucceed();
        registerPage.registerNewUser(uniqueEmail, password, password);
        loginPage.isLoginPageNavigationSucceded();
        loginPage.performLogin(uniqueEmail, password);
        // WebElement logout = homePage.find_logout_web_element();
        // if (logout.isDisplayed()) {
        //     logout.click();
        // }
        if (driver.getPageSource().contains("Logout")) {
    homePage.logoutUser();
}
    }

    @AfterMethod(alwaysRun = true)
public void tearDown() {

    if(driver != null){
        driver.quit();
    }

    DriverSingleton.resetDriver();
}
}
