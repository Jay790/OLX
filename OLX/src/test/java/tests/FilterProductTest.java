package tests;


import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseTest.BaseTest;
import pages.FilterCheck;
import pages.Searchproduct;
public class FilterProductTest extends BaseTest{
Searchproduct sp;
FilterCheck filter;
    @BeforeMethod
    public void initiate() {
        sp = new Searchproduct(driver);
        filter=new FilterCheck(driver);
    }
//Ashwini kumar TC-03
	@Test
	void pricefilter() throws InterruptedException
	{
        sp.searchItem("iphone");
		filter.Gotobudgetpage();
		filter.filterbutton("10000", "25000");
		Assert.assertTrue(filter.comparerate());
	}
	
    @Test
    public void validateLocationFilter() throws InterruptedException {
        filter.searchCity("Bhopal");
        filter.selectLoc();
    }
	
}
