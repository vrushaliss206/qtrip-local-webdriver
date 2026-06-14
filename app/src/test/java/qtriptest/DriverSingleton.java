package qtriptest;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverSingleton {

    private static RemoteWebDriver driver;

    private DriverSingleton() {
    }

    public static RemoteWebDriver getDriver() throws MalformedURLException {

        if (driver == null || driver.getSessionId() == null) {
    
            ChromeOptions options = new ChromeOptions();
    
            driver = new RemoteWebDriver(
                    new URL("http://localhost:8082/wd/hub"),
                    options);
    
            driver.manage().window().maximize();
        }
    
        return driver;
    }
}