package utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    WebDriver driver;
    WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        this.driver = driver;

        ConfigReader config = new ConfigReader();

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(config.getTimeout()));
    }

    public WebElement waitForElementVisible(WebElement element) {

       return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForElementClickable(WebElement element) {

        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    //ih list lega
    public void waitForElementsVisible(List<WebElement> elements)
    {
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }
   
    
}