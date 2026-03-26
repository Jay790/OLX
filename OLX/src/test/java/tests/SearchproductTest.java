package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseTest.BaseTest;
import pages.Searchproduct;
import utils.ExcelUtils;

public class SearchproductTest extends BaseTest {

    Searchproduct sp;
    ExcelUtils eu;
    

    @BeforeMethod
    public void initiate() {

        sp = new Searchproduct(driver);
        eu = new ExcelUtils();
    }

    @Test
    public void VerifySearch() {
    	sp.searchItem("Used Mobile Phone");
    	Assert.assertTrue(sp.clickFirstProduct());
    	
    	
    }
    @Test
    public void verifyInvalidSearch() {

        sp.searchItem("12345678987");

        Assert.assertTrue(sp.isNoResultDisplayed(),
                "Invalid search message not displayed");
    }
}