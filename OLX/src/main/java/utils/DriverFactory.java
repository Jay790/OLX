package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver initDriver() {

        ConfigReader config = new ConfigReader();

        String browser = config.getBrowser();

        switch(browser.toLowerCase()) {

            case "chrome":

                ChromeOptions options = new ChromeOptions();

                // Disable notifications
                options.addArguments("--disable-notifications");

                // Disable location popup
                options.addArguments("--disable-geolocation");

                driver = new ChromeDriver(options);

                break;

            case "edge":

                driver = new EdgeDriver();

                break;

            default:

                System.out.println("Browser not supported");
        }

        driver.manage().window().maximize();

        driver.get(config.getURL());

        return driver;
    }

    public static WebDriver getDriver() {

        return driver;
    }
}





