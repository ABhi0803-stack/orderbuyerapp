package Mainproject.Testcomponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseTest {

	public WebDriver driver;

	public WebDriver initailizer() throws IOException {
		Properties prop = new Properties();
		FileInputStream fil = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//ondc//resources//Globaldata.properties");
		prop.load(fil);
		String browsername = prop.getProperty("browser");

		if (browsername.equalsIgnoreCase(browsername)) {

			driver = new ChromeDriver();

		} else if (browsername.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browsername.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		return driver;

	}
	
	public void launcapp() throws IOException
	{
		
		driver=initailizer();
		
	}
	

}
