package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class testCase_03 {

    RemoteWebDriver driver;
    HomePage homePage;
    RegisterPage registerPage;
    LoginPage loginPage;
    AdventurePage adventurePage;
    AdventureDetailsPage adventureDetailsPage;

    @BeforeMethod(alwaysRun = true)
    public void setup() throws Exception {
    
        driver = (RemoteWebDriver) DriverSingleton.getDriver();
    
        driver.get(
            "https://qtripdynamic-qa-frontend.vercel.app/");
    
        homePage = new HomePage(driver);
        adventurePage = new AdventurePage(driver);
    }

   @Test(
    description = "Verify booking and cancellation flow",
    priority = 3,
    groups = {"Booking and Cancellation Flow"},
    dataProvider = "data-provider", dataProviderClass = DP.class
)
public void TestCase03(
        String newUserName,
        String password,
        String city,
        String adventure,
        String guestName,
        String date,
        String count) {

    SoftAssert softAssert = new SoftAssert();

    // Login
    homePage.navigateToLoginPage();

    LoginPage loginPage = new LoginPage(driver);

    loginPage.performLogin(newUserName, password);

    // Search city
    driver.get("https://qtripdynamic-qa-frontend.vercel.app/");

    homePage.searchCityAndGetTheResult(city);
    homePage.selectCityAndNavigate();

    // Select adventure
    adventurePage.searchAdventure(adventure);
    adventurePage.selectAdventure(adventure);

    AdventureDetailsPage details =
            new AdventureDetailsPage(driver);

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
    @AfterMethod
    public void tearDown() {
      //  driver.quit();
    }
}