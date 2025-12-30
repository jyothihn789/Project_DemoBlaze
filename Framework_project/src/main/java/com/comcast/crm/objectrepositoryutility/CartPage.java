package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	WebDriver driver;

	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(linkText = "Cart")
	private WebElement cartBtn;

	@FindBy(xpath = "//td[text()='Dell i7 8gb']")
	private WebElement productName;

	@FindBy(xpath = "//td[text()='700']")
	private WebElement productPrice;
	
	@FindBy(xpath = "(//tbody[@id='tbodyid']/tr/td/a)[1]")
	private WebElement deletecart1;
	
	@FindBy(xpath = "(//tbody[@id='tbodyid']/tr/td/a)")
	private WebElement deletecart2;
	
	@FindBy(xpath="//a[text()='Log out']")
	private WebElement logoutBtn;

	
	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public WebElement getDeletecart1() {
		return deletecart1;
	}

	public WebElement getDeletecart2() {
		return deletecart2;
	}

	public String getProductName() {
		return productName.getText();
	}

	public String getProductPrice() {
		return productPrice.getText();
	}

	public WebElement getCartBtn() {
		return cartBtn;
	}

}
