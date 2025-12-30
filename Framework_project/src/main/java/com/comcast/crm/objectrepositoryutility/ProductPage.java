package com.comcast.crm.objectrepositoryutility;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
	WebDriver driver;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(linkText = "Samsung galaxy s6")
	private WebElement galaxyS6Edt;

	@FindBy(linkText = "Add to cart")
	private WebElement AddcartBtn;

	@FindBy(linkText = "Dell i7 8gb")
	private WebElement DellEdt;
	
	@FindBy(xpath="//a[text()='Apple monitor 24']")
	private WebElement AppleMonitorEdt;
	

	public WebElement getDellEdt() {
		return DellEdt;
	}

	public WebElement getAppleMonitorEdt() {
		return AppleMonitorEdt;
	}

	public WebElement getGalaxyS6Edt() {
		return galaxyS6Edt;
	}

	public WebElement getAddcartBtn() {
		return AddcartBtn;
	}

	public void addProductToCart() {
		AddcartBtn.click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();

	}
}
