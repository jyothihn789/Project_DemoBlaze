package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.fileutility.ExcelUtility;

public class OrderPage extends ExcelUtility {
	public ExcelUtility eLib = new ExcelUtility();
	WebDriver driver;

	public OrderPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//button[text()='Place Order']")
	private WebElement OrderBtn1;

	@FindBy(id = "name")
	private WebElement nameBtn;

	@FindBy(id = "country")
	private WebElement countryBtn;

	@FindBy(id = "city")
	private WebElement cityBtn;

	@FindBy(id = "card")
	private WebElement cardBtn;

	@FindBy(id = "month")
	private WebElement monthBtn;

	@FindBy(id = "year")
	private WebElement yearBtn;

	@FindBy(xpath = "//button[text()='Purchase']")
	private WebElement purchaseBtn;

	@FindBy(xpath = "//h2[text()='Thank you for your purchase!']")
	private WebElement successMsg;

	public WebElement getOrderBtn1() {
		return OrderBtn1;
	}

	public WebElement getNameBtn() {
		return nameBtn;
	}

	public WebElement getCountryBtn() {
		return countryBtn;
	}

	public WebElement getCityBtn() {
		return cityBtn;
	}

	public WebElement getCardBtn() {
		return cardBtn;
	}

	public WebElement getMonthBtn() {
		return monthBtn;
	}

	public WebElement getYearBtn() {
		return yearBtn;
	}

	public WebElement getPurchaseBtn() {
		return purchaseBtn;
	}

	public String getSuccessMsg() {
		return successMsg.getText();
	}

	public void verifyorder(String Name, String Country, String City, String Creditcard, String Month, String Year) {
		nameBtn.sendKeys(Name);
		countryBtn.sendKeys(Country);
		cityBtn.sendKeys(City);
		cardBtn.sendKeys(Creditcard);
		monthBtn.sendKeys(Month);
		yearBtn.sendKeys(Year);

	}

}
