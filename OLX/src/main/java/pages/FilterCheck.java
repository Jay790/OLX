package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.Base;
import utils.WaitUtils;

public class FilterCheck extends Base {
	
	/*
	 * Store min and max rate
	 */
	 String minRate;
	  String maxRate;

    JavascriptExecutor js;
    WaitUtils wait;

    public FilterCheck(WebDriver driver) {
        super(driver);
        wait = new WaitUtils(driver);
    }

    /*
     * Code Ashwini kumar
     */
     
    @FindBy(xpath="//span[normalize-space()='Budget']")
    WebElement budegetbtn;

    @FindBy(xpath="//input[@placeholder='min']")
    WebElement minInput;

    @FindBy(xpath="//input[@placeholder='max']")
    WebElement maxInput;

    @FindBy(xpath="//span[normalize-space()='Apply']")
    WebElement Applybtn;
    @FindBy(xpath="//ul[@class='_266Ly _10aCo']//li[contains(@class,'_1DNjI _6Iu2l')]")
    List<WebElement>allproduct;
/*
 * Ashif khan
 */
    @FindBy(xpath="//input[@placeholder='Search city, area or locality']")
    WebElement locationSearchBox;

    @FindBy(xpath="(//div[@class='_3_Rdm'])")
    List<WebElement> locationOptions;
    
    public void searchCity(String city) throws InterruptedException {
        wait.waitForElementVisible(locationSearchBox);
        locationSearchBox.clear();
        locationSearchBox.sendKeys(city);   
        Thread.sleep(5000);
        wait.waitForElementsVisible(locationOptions);
    }
    public void selectLoc() {
    	if(locationOptions.size()>0) {
    		locationOptions.get(0).click();
    	}
    	else {
    		System.out.println("no suggestion ");
    	}
    }

    
    
    //FilterBy price
    public void Gotobudgetpage()
    {
        wait.waitForElementVisible(budegetbtn);
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", budegetbtn);
    }
    public void filterbutton(String minValue, String maxValue)
    {
    	minRate=minValue;
    	maxRate=maxValue;
        wait.waitForElementVisible(minInput);
        minInput.sendKeys(minValue);
        maxInput.sendKeys(maxValue);
        Applybtn.click();
    }
    public boolean comparerate()
    {
    	wait.waitForElementsVisible(allproduct);
        js = (JavascriptExecutor) driver;
    	int minimumrate = Integer.parseInt(minRate);
    	int maximumrate = Integer.parseInt(maxRate);
    	for(int i=0;i<allproduct.size();i++)
    	{
    		WebElement product=allproduct.get(i);
            js.executeScript("arguments[0].scrollIntoView(true);", product);
    		WebElement priceofProduct=product.findElement(By.xpath(".//span[@class='_2Ks63']"));
    		String price=priceofProduct.getText();
    		price=price.replaceAll("[^0-9]", "");
    		int rate=Integer.parseInt(price);
    		if(rate>=minimumrate && rate<=maximumrate)
    		{
        		System.out.println(price);
    		}
    		else
    		{
    			return false;
    		}
    	}
    	return true;	
    }
    
}