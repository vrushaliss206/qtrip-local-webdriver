package qtriptest;

import java.net.URL;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverFactory {

    private static RemoteWebDriver driver;

    public static RemoteWebDriver getDriver() throws Exception {

        if (driver == null) {

            ChromeOptions options = new ChromeOptions();

            driver = new RemoteWebDriver(
                    new URL("http://localhost:8082/wd/hub"),
                    options);

            driver.manage().window().maximize();
        }

        return driver;
    }
}