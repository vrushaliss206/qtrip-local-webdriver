package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.*;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
// import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class testCase_03 {

    WebDriver driver;
    HomePage homePage;
    RegisterPage registerPage;
    LoginPage loginPage;
    AdventurePage adventurePage;
    AdventureDetailsPage adventureDetailsPage;

    @BeforeMethod(alwaysRun = true)
    public void setup() throws Exception {

        driver = DriverSingleton.getDriver();

        driver.get(
                "https://qtripdynamic-qa-frontend.vercel.app/");

        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        adventurePage = new AdventurePage(driver);
        adventureDetailsPage = new AdventureDetailsPage(driver);
    }

    @Test(description = "Verify booking and cancellation flow", priority = 3, groups = {
            "Booking and Cancellation Flow" }, dataProvider = "data-provider", dataProviderClass = DP.class)
    public void TestCase03(
            String username,
            String password,
            String searchCity,
            String adventureName,
            String guestName,
            String date,
            String count) throws InterruptedException {

        SoftAssert softAssert = new SoftAssert();

        // Login
        homePage.navigateToRegister();

registerPage.registerNewUser(
        username,
        password,
        password);

new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.urlContains("login"));

loginPage.performLogin(username, password);
        // homePage.navigateToLoginPage();

        // LoginPage loginPage = new LoginPage(driver);

        // loginPage.performLogin(username, password);

        // Search city
        driver.get("https://qtripdynamic-qa-frontend.vercel.app/");
        homePage = new HomePage(driver);

        homePage.searchCityAndGetTheResult(searchCity);
        homePage.selectCityAndNavigate();


        // Select adventure
        adventurePage.searchAdventure(adventureName);
        
        adventurePage.selectAdventure(adventureName);
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(2000);

AdventureDetailsPage details =
        new AdventureDetailsPage(driver);

if (!details.isAdventureDetailsPage()) {
    throw new RuntimeException(
        "Adventure details page not opened");
}

      //  AdventureDetailsPage details = new AdventureDetailsPage(driver);

        softAssert.assertTrue(
                details.isAdventureDetailsPage());

        // Reserve
        details.reserveAdventure(
                guestName,
                date,
                count);

        softAssert.assertTrue(
                details.isBookingSuccessful());

        // History page
        details.goToHistoryPage();

        // Cancel booking
        softAssert.assertTrue(
                details.cancelAllBookings());

        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
public void tearDown() {

    if(driver != null){
        driver.quit();
    }

    DriverSingleton.resetDriver();
}
}