package qtriptest.tests;

import qtriptest.DP;
import qtriptest.pages.*;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class testCase_04 {

    RemoteWebDriver driver;
    HomePage homePage;
    LoginPage loginPage;
    AdventurePage adventurePage;
    AdventureDetailsPage adventureDetailsPage;

    @BeforeMethod
    public void setup() throws MalformedURLException {

        ChromeOptions options = new ChromeOptions();
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), options);
        driver.manage().window().maximize();

        driver.get("https://qtripdynamic-qa-frontend.vercel.app/");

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
        String cityName,
        String category,
        String duration,
        String expectedFilteredCount,
        String expectedUnfilteredCount) {

    SoftAssert softAssert = new SoftAssert();

    homePage.searchCityAndGetTheResult(cityName);

    homePage.selectCityAndNavigate();

    softAssert.assertTrue(
        adventurePage.verifyFilteredCount(
            Integer.parseInt(expectedUnfilteredCount)));

    for(int i = 0; i < 3; i++) {

        adventurePage.selectDuration(duration);

        adventurePage.selectCategory(category);

        softAssert.assertTrue(
            adventurePage.verifyFilteredCount(
                Integer.parseInt(expectedFilteredCount)));

        adventurePage.clearDurationFilter();

        adventurePage.clearCategoryFilter();

        softAssert.assertTrue(
            adventurePage.verifyFilteredCount(
                Integer.parseInt(expectedUnfilteredCount)));
    }

    softAssert.assertAll();
}
}