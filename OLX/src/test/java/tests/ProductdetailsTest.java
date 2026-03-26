package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

import baseTest.BaseTest;
import pages.Productdetails;
import pages.Searchproduct;

public class ProductdetailsTest extends BaseTest {
	Productdetails detail;
	Searchproduct sp;
	
	@BeforeMethod
	public void initilization() {
		
		sp = new Searchproduct(driver);
	}
	
	@Test
    public void validateOpenProductPage() {
		sp.searchItem("Used Mobile Phone");
		sp.openProductpage();
		detail = new Productdetails(driver);
		Assert.assertTrue(detail.verifyProductTitle());
		System.out.println("product title verify");
	}
	
	@Test
    public void validateProductDetails() {
		sp.searchItem("Used Mobile Phone");
		sp.openProductpage();
		detail = new Productdetails(driver);
        Assert.assertTrue(detail.verifyProductTitle(), "Product title not visible");
        System.out.println("product title verify");
        Assert.assertTrue(detail.verifyProductPrice(), "Product price not visible");
        System.out.println("product price verify");
        Assert.assertTrue(detail.verifySellerInfo(), "Seller info not visible");
        System.out.println("seller info verify");
        Assert.assertTrue(detail.verifyDescription(), "Description not visible");
        System.out.println("product description verify");
    }
	@Test
    public void TakeScreenShotProductDetailPage() throws IOException {
		sp.searchItem("Used Mobile Phone");
		sp.openProductpage();
		detail = new Productdetails(driver);
		String path=detail.takeScreenshot();
		System.out.println("ScreenShot Path is " + path);
		//yaha ache se dekhne hoga
		File file = new File(path);
	    Assert.assertTrue(file.exists(), "Screenshot not captured!");
	}

}