package Mainproject.tests;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Testcasesorder.pageobjects.Checkoutpage;
import Testcasesorder.pageobjects.Itemqty;
import Testcasesorder.pageobjects.Landingpage;
import Testcasesorder.pageobjects.Mainpage;
import Testcasesorder.pageobjects.Merchnatpage;
import Testcasesorder.pageobjects.Paymentiframe;
import Testcasesorder.pageobjects.Storeselection;

public class Placingorder {
	static WebDriver driver;
	static ExtentReports extent;
	static ExtentTest test;
	@BeforeAll
	public static void setUp() {

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(
				"C:/Users/rangaraju.r.PAI/Desktop/spark-test-Placingorder-report.html");

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);

	}
	@Test
	public void placingorder1() throws InterruptedException {
		test = extent.createTest("fromcart Test");
		WebDriver driver = new ChromeDriver();

		String cname = "Beverage";
		String sname = "DS super market hsr layout Customization";
		String itemcat = "Biryani and others (custom)";
		String itemname = "Chicago Style.";
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		Landingpage landingpage = new Landingpage(driver);
		landingpage.loginurl();
		landingpage.loginapp("abhis1406@gmail.com", "Abhi@1998");
		test.pass("Logged in successfully");
		Mainpage mainpage = new Mainpage(driver);
		mainpage.pincode();
		test.pass("Entered pincode");
		mainpage.bcategory(cname);
		test.pass("selected"+ cname);
		
		Storeselection storeselection = new Storeselection(driver);
		storeselection.scrollapage();
		storeselection.selectstore(sname);
		test.pass("selected"+ sname);
		
		Merchnatpage merchnatpage = new Merchnatpage(driver);
		merchnatpage.selectitems(itemcat,itemname);
		test.pass("selected"+ itemcat + itemname);
		
		Itemqty itemqty = new Itemqty(driver);
		itemqty.additionofitem();
		test.pass("added"+ itemname);
		
		Checkoutpage checkoutpage = new Checkoutpage(driver);
		checkoutpage.itemcheckout();
		test.pass("checkout");
		
		Paymentiframe paymentiframe  = new Paymentiframe(driver);
		paymentiframe.paymentmode();
		test.pass("Payment done");
		
		test.pass("Test order placed successfully");
			
	}
	@AfterAll
	public static void tearDown() {
		if (driver != null) {
			driver.quit();
		}
		extent.flush();
	}
	
	

}
