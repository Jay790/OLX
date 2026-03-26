package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.Base;

public class SearchEmpty extends Base{

	public SearchEmpty(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//input[@data-aut-id='searchBox']")
    WebElement Searchbar;
	
	@FindBy(xpath="//div[@class='_3wPu_']//span//*[name()='svg']") WebElement ClickOnApply;
	
	public void verifySerach(String item) {
		Searchbar.sendKeys(item);
	}
	public void verifyClick() {
		ClickOnApply.click();
	}
}
