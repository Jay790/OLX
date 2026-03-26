package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.Base;
import utils.WaitUtils;

public class Searchproduct extends Base {
    WaitUtils wait;
    public Searchproduct(WebDriver driver) {
		super(driver);
        wait=new WaitUtils(driver);
	}
	
    /*
     * Ashwini kumar
     */
    @FindBy(xpath="//li[@data-aut-id='itemBox3']")
    WebElement product;
    @FindBy(xpath="//li[@data-aut-id='itemBox3'][3]")
    WebElement firstproduct;
    
    // Invalid
    @FindBy(xpath="//li[@data-aut-id='itemBox3']")
    List<WebElement> products;

    @FindBy(xpath="//*[contains(text(),\"didn't find anything that matches this search\")]")
    WebElement noResult;
    
    public void searchItem(String item) {

        driver.get("https://www.olx.in/items/q-" + item);

        try {
            wait.waitForElementVisible(product);
        } 
        catch (Exception e) {
            System.out.println("No products found for search: " + item);
        }
    }
    public boolean clickFirstProduct() {
      wait.waitForElementClickable(firstproduct);
      return firstproduct.isDisplayed();
    }

    
    public int getProductCount() {

        return products.size();
    }

    public void openProductpage()
    {
       wait.waitForElementClickable(firstproduct);
       firstproduct.click();

    }

    public boolean isNoResultDisplayed() {

        try {
            return noResult.isDisplayed();
        }
        catch (Exception e) {
            return false;
        }
    }

    
}