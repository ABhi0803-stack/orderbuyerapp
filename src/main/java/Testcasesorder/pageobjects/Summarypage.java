package Testcasesorder.pageobjects;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Orderflow.Abstractcomponents.Abstractdata;

public class Summarypage extends Abstractdata {

	WebDriver driver;

	public Summarypage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".jss17")
	WebElement profile;

	@FindBy(xpath = "//li[text()='My Profile']")
	WebElement myprofile;

	@FindBy(xpath = "//li[text()='Order History']")
	WebElement orderhistory;
	@FindBy(xpath = "//li[text()='Complaints]")
	WebElement complaints;

	@FindBy(xpath = "//li[text()='Support]")
	WebElement support;
	@FindBy(xpath = "//li[text()='Test your catalogue]")
	WebElement testyourcatalogue;
	@FindBy(xpath = "//li[text()='Logout]")
	WebElement logout;
	@Test
	public void profilclick() {

		profile.click();
	}
	
	@Test
	public void myprofile() {

		myprofile.click();
	}
	@Test
	public void orderhistory() {

		orderhistory.click();
	}
	@Test
	public void complaints() {

		complaints.click();
	}
	@Test
	public void support() {

		support.click();
	}
	@Test
	public void Testyourcatalogue() {

		testyourcatalogue.click();
	}
	@Test
	public void logout() {

		logout.click();
	}

}
