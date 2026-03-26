package pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.Base;
import utils.ScreenShotUtils;
import utils.WaitUtils;

public class Productdetails extends Base{

	public Productdetails(WebDriver driver) {
		super(driver);
		wait = new WaitUtils(driver);
		sc = new ScreenShotUtils();
	}
    WaitUtils wait;
    ScreenShotUtils sc;

    @FindBy(xpath = "//h1[@data-aut-id='itemTitle']")
    WebElement productTitle;

    @FindBy(xpath = "//span[@data-aut-id='itemPrice']")
    WebElement productPrice;

    @FindBy(xpath = "//div[@data-aut-id='profileContainer']")
    WebElement sellerInfo;

    @FindBy(xpath = "//h3[@data-aut-id='itemDescriptonTitle']")
    WebElement productDescription;

    public boolean verifyProductTitle() {
        wait.waitForElementVisible(productTitle);
        return productTitle.isDisplayed();
    }
    public boolean verifyProductPrice() {
        wait.waitForElementVisible(productPrice);
        return productPrice.isDisplayed();
    }
    public boolean verifySellerInfo() {
        wait.waitForElementVisible(sellerInfo);
        return sellerInfo.isDisplayed();
    }
    public boolean verifyDescription() {
        wait.waitForElementVisible(productDescription);
        return productDescription.isDisplayed();
    }
    public String takeScreenshot() throws IOException {
    		wait.waitForElementVisible(productTitle);
    		wait.waitForElementVisible(productPrice);
    		wait.waitForElementVisible(sellerInfo);
    		wait.waitForElementVisible(productDescription);
    		String path=sc.captureScreenshot("ProductDetailScreenShot");
    		return path;
    }
}