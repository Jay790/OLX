package pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.Base;
import utils.WaitUtils;

public class InfinitePage extends Base {
     WaitUtils wait;
     JavascriptExecutor js;
	public InfinitePage(WebDriver driver) {
		super(driver);
		wait=new WaitUtils(driver);
	}
	/*
	 * Ashwini kumar Infinite scroll
	 */
	
	@FindBy(xpath="//button[@class='rui-apowA rui-htytx rui-UGVY0']/span")
	WebElement loadmore;
	@FindBy(xpath="//li[@data-aut-id='itemBox3']")
    WebElement product;
    @FindBy(xpath="//ul[@class='_266Ly _10aCo']//li[contains(@class,'_1DNjI _6Iu2l')]")
    List<WebElement>allproduct;
	public boolean scrollloadmore()
	{
    	wait.waitForElementsVisible(allproduct);
	    js = (JavascriptExecutor) driver;
	    for(int i = 0; i < 3; i++)
	    {
	      wait.waitForElementClickable(loadmore);
	      js.executeScript("arguments[0].scrollIntoView(true);", loadmore);
	      js.executeScript("arguments[0].click();", loadmore);
	    }
	    return product.isDisplayed();
	}
}
