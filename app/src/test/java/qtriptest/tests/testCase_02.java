package qtriptest.tests;

import qtriptest.DP;
// import qtriptest.DriverFactory;
import qtriptest.DriverSingleton;
import qtriptest.pages.*;

import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class testCase_02 {

    WebDriver driver;
    HomePage homePage;
    AdventurePage adventurePage;

    @BeforeMethod(alwaysRun = true)
    public void setup() throws Exception {

        driver = DriverSingleton.getDriver();

        driver.get(
                "https://qtripdynamic-qa-frontend.vercel.app/");

        homePage = new HomePage(driver);
        adventurePage = new AdventurePage(driver);
    }

    @Test(description = "Verify search and filter functionality", priority = 2, groups = {
            "Search and Filter Flow" }, dataProvider = "data-provider", dataProviderClass = DP.class)
    public void TestCase02(
            String cityName,
            String categoryFilter,
            String durationFilter,
            String expectedFilteredResults,
            String expectedUnFilteredResults) {

        SoftAssert softAssert = new SoftAssert();

        String result = homePage.searchCityAndGetTheResult(cityName);
        softAssert.assertEquals(result, cityName.toLowerCase());

        homePage.selectCityAndNavigate();

        softAssert.assertTrue(adventurePage.verifyCityInURL(cityName.toLowerCase()));
        softAssert.assertTrue(
                adventurePage.verifyFilteredCount(Integer.parseInt(expectedUnFilteredResults)));

        adventurePage.selectDuration(durationFilter);
        adventurePage.selectCategory(categoryFilter);

        softAssert.assertTrue(
                adventurePage.verifyFilteredCount(Integer.parseInt(expectedFilteredResults)));

        adventurePage.clearDurationFilter();
        adventurePage.clearCategoryFilter();

        softAssert.assertTrue(
                adventurePage.verifyFilteredCount(Integer.parseInt(expectedUnFilteredResults)));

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