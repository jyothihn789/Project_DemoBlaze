package frameworkproject;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.CartPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrderPage;
import com.comcast.crm.objectrepositoryutility.ProductPage;

import testng_com.crm.genericbaseUtility.BaseClass;
@Listeners(com.comcast.crm.generic.listenerutility.ListenerImplementation.class)
public class EndToEndUserActionTest extends BaseClass {
	@Test
	public void verifyEndToEndUserAction() throws Throwable {
		UtilityClassObject.getTest().log(Status.INFO, "Selecting Dell laptop & adding to cart");

		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		hp.getLaptopEdt().click();
		ProductPage pp = new ProductPage(driver);
		pp.getDellEdt().click();
		pp.addProductToCart();
		CartPage cp = new CartPage(driver);
		cp.getCartBtn().click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Verifying product name and price in cart");

		String actualProduct = cp.getProductName();
		System.out.println("product name verified successfully");
		String actualPrice = cp.getProductPrice();
		System.out.println("product price verified successfully");
		Assert.assertEquals(actualProduct, "Dell i7 8gb", "product name mismatch");
		Assert.assertEquals(actualPrice, "700", "price mismatch");
		
		UtilityClassObject.getTest().log(Status.INFO, "Placing order");

		String Name = eLib.getDataFromExcel("project", 4, 0) + jLib.getRandomNumber();
		String Country = eLib.getDataFromExcel("project", 4, 1) + jLib.getRandomNumber();
		String City = eLib.getDataFromExcel("project", 4, 2);
		String CreditCart = eLib.getDataFromExcel("project", 4, 3);
		String Month = eLib.getDataFromExcel("project", 4, 4) + jLib.getRandomNumber();
		String Year = eLib.getDataFromExcel("project", 4, 5);
		Thread.sleep(4000);
		cp.getCartBtn().click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Entering order details");
		OrderPage op = new OrderPage(driver);
		op.getOrderBtn1().click();
		op.verifyorder(Name, Country, City, CreditCart, Month, Year);
		op.getPurchaseBtn().click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Confirming purchase");
		String successMsg = op.getSuccessMsg();
		String expectedMsg = "Thank you for your purchase!";
		System.out.println("Message:" + expectedMsg);
		Assert.assertEquals(successMsg, expectedMsg);

	}

}
