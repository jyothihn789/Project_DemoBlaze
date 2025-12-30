package frameworkproject;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.CartPage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrderPage;
import com.comcast.crm.objectrepositoryutility.ProductPage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class DemoBlazeTest extends BaseClass {
	@Test
	public void loginTest() throws InterruptedException {

		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(username, password);

	}

	@Test
	public void addProductToCartTest() throws Throwable {
		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		hp.getPhoneEdt().click();

		ProductPage pp = new ProductPage(driver);
		pp.getGalaxyS6Edt().click();

		pp.addProductToCart();
	}

	@Test
	public void verifyCartProductDetailsTest() throws Throwable {
		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		hp.getLaptopEdt().click();

		ProductPage pp = new ProductPage(driver);
		pp.getDellEdt().click();

		pp.addProductToCart();

		CartPage cp = new CartPage(driver);
		cp.getCartBtn().click();

		String actualProduct = cp.getProductName();
		System.out.println("product name verified successfully");
		String actualPrice = cp.getProductPrice();
		System.out.println("product price verified successfully");

		Assert.assertEquals(actualProduct, "Dell i7 8gb", "product name mismatch");
		Assert.assertEquals(actualPrice, "700", "price mismatch");

	}

	@Test
	public void verifyContactmessage() throws Throwable {
		String Email = eLib.getDataFromExcel("project", 1, 1);
		String Name = eLib.getDataFromExcel("ninza_hrm", 1, 2) + jLib.getRandomNumber();
		String Message = eLib.getDataFromExcel("ninza_hrm", 1, 3);

		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		hp.getContactEdt().click();

		ContactPage cp = new ContactPage(driver);
		cp.verifyContact(Email, Name, Message);
		cp.getSendmsgEdt().click();
		Thread.sleep(1000);

		String alertText = driver.switchTo().alert().getText();
		System.out.println("Message:" + alertText);
		Assert.assertEquals(alertText, "Thanks for the message!!");

		driver.switchTo().alert().accept();

	}

	@Test
	public void verifyPlaceOrderTest() throws Throwable {
		String Name = eLib.getDataFromExcel("project", 4, 0) + jLib.getRandomNumber();
		String Country = eLib.getDataFromExcel("project", 4, 1) + jLib.getRandomNumber();
		String City = eLib.getDataFromExcel("project", 4, 2);
		String CreditCart = eLib.getDataFromExcel("project", 4, 3);
		String Month = eLib.getDataFromExcel("project", 4, 4) + jLib.getRandomNumber();
		String Year = eLib.getDataFromExcel("project", 4, 5);

		Thread.sleep(4000);
		CartPage cp = new CartPage(driver);
		cp.getCartBtn().click();

		OrderPage op = new OrderPage(driver);
		op.getOrderBtn1().click();

		op.verifyorder(Name, Country, City, CreditCart, Month, Year);
		op.getPurchaseBtn().click();

		String successMsg = op.getSuccessMsg();
		String expectedMsg = "Thank you for your purchase!";
		System.out.println("Message:" + expectedMsg);
		Assert.assertEquals(successMsg, expectedMsg);
	}

	@Test
	public void deleteProductFromCartTest() throws Throwable {
		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		hp.getPhoneEdt().click();

		ProductPage pp = new ProductPage(driver);
		pp.getGalaxyS6Edt().click();

		pp.addProductToCart();

		LoginPage lp = new LoginPage(driver);
		lp.getHomeBtn().click();
		Thread.sleep(2000);

		hp.getLaptopEdt().click();
		pp.getDellEdt().click();
		pp.addProductToCart();

		CartPage cp = new CartPage(driver);
		cp.getCartBtn().click();

		cp.getDeletecart1().click();

		wlib.takeScreenShotDate(driver);
		Thread.sleep(2000);
		cp.getDeletecart2().click();
		Thread.sleep(2000);
		wlib.takeScreenShotDate(driver);

	}

}
