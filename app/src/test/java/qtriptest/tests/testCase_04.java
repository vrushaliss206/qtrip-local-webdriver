package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.*;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class testCase_04 {

    WebDriver driver;
    HomePage homePage;
    LoginPage loginPage;
    AdventurePage adventurePage;
    AdventureDetailsPage adventureDetailsPage;

   @BeforeMethod(alwaysRun = true)
public void setup() throws Exception {

    driver = DriverSingleton.getDriver();

    driver.get(
        "https://qtripdynamic-qa-frontend.vercel.app/");

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        adventurePage = new AdventurePage(driver);
        adventureDetailsPage = new AdventureDetailsPage(driver);
    }

    @Test(
    description = "Verify reliability of filters",
    priority = 4,
    groups = {"Reliability Flow"},
    dataProvider = "data-provider", dataProviderClass = DP.class
)
public void TestCase04(
        String username,
        String password,
        String dataset1,
        String dataset2,
        String dataset3)throws Exception {

    SoftAssert softAssert = new SoftAssert();

     // Register
    homePage.navigateToRegister();

    RegisterPage registerPage = new RegisterPage(driver);
    String uniqueEmail =
        username.split("@")[0]
        + System.currentTimeMillis()
        + "@gmail.com";

    registerPage.registerNewUser(
        username,
        password,
        password);
        
        new WebDriverWait(driver, Duration.ofSeconds(15))
        .until(ExpectedConditions.urlContains("login"));
    // Login
    homePage.navigateToLoginPage();
    loginPage.performLogin(uniqueEmail,password);

    // Create reservations
    createReservation(dataset1);
    createReservation(dataset2);
    createReservation(dataset3);

    // Open reservations page
    homePage.navigateToReservationPage();

    String pageSource = driver.getPageSource();

    String[] d1 = dataset1.split(";");
    String[] d2 = dataset2.split(";");
    String[] d3 = dataset3.split(";");

    softAssert.assertTrue(pageSource.contains(d1[1]));
    softAssert.assertTrue(pageSource.contains(d2[1]));
    softAssert.assertTrue(pageSource.contains(d3[1]));

    softAssert.assertAll();
}
private void createReservation(String dataset) throws Exception {

    String[] data = dataset.split(";");

    String city = data[0];
    String adventure = data[1];
    String guestName = data[2];
    String date = data[3];
    String persons = data[4];

    homePage.searchCityAndGetTheResult(city);
    homePage.selectCityAndNavigate();

    adventurePage.selectAdventure(adventure);

    adventureDetailsPage.reserveAdventure(
            guestName,
            date,
            persons);

    adventureDetailsPage.isBookingSuccessful();

    driver.navigate().back();
    driver.navigate().back();
}

@AfterMethod(alwaysRun = true)
public void tearDown() {

    if(driver != null){
        driver.quit();
    }

    DriverSingleton.resetDriver();
}
}