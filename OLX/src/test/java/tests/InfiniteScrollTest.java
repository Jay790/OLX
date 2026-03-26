package tests;


import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseTest.BaseTest;
import pages.InfinitePage;
import pages.Searchproduct;

public class InfiniteScrollTest extends BaseTest {
	   Searchproduct sp;
	   InfinitePage inf;

	    @BeforeMethod
	    public void initiate() {

	        sp = new Searchproduct(driver);
	        inf=new InfinitePage(driver);
	    }

	    @Test
	    public void infinitescroll() {
	    	sp.searchItem("iphone");
	    	Assert.assertTrue(sp.clickFirstProduct());
	    	Assert.assertTrue(inf.scrollloadmore());
	    }
	}


