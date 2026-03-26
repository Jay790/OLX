package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseTest.BaseTest;
import pages.SearchEmpty;

public class EmptyTest extends BaseTest {
SearchEmpty search;

@BeforeMethod
void initialize() {
	
	search =new SearchEmpty(driver);
}
    @Test
    public void verifyEmptySearch() {

    	String beforeUrl = driver.getCurrentUrl();
System.out.println(beforeUrl);

        search.verifySerach("");
        search.verifyClick();

        String afterUrl = driver.getCurrentUrl();
        System.out.println(afterUrl);
        Assert.assertEquals(afterUrl, beforeUrl,
                "Search should not work with empty input");
    }
}