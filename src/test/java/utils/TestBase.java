package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {
	public WebDriver driver;
	public String Product;
	public String url;
	
	public WebDriver DriverInvoke() throws IOException {
		//To convert file into stream
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//global.properties");
		//To call global properties we have to call obj of Properties
		Properties prop=new Properties();
		prop.load(fis);
		url=prop.getProperty("QAUrl");
		
		String browser_Properties=prop.getProperty("browser");
		//to get values from cmd prompt related to browser details then we have to code it below way
		String browser_maven=System.getProperty("browser");
		//result = testcondition? value1 : value2
		String browser= browser_maven!=null ? browser_maven : browser_Properties ;
		
		
		if(driver==null) {
			if(browser.equalsIgnoreCase("chrome")) {
	   System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"//src//test//resources//chromedriver.exe");
		driver=new ChromeDriver();
		}
			if(browser.equalsIgnoreCase("firefox")) {
				   System.setProperty("webdriver.gecko.driver",System.getProperty("user.dir")+"//src//test//resources//geckodriver.exe");
					driver=new FirefoxDriver();
					}	
			
	
		}
		driver.manage().window().maximize();
		driver.get(url);
		return driver;
		}

}


/*  public WebDriver DriverInvoke() throws IOException {
		//To convert file into stream
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//global.properties");
		//To call global properties we have to call obj of Properties
		Properties prop=new Properties();
		prop.load(fis);
		url=prop.getProperty("QAUrl");
		
		
		if(driver==null) {
			if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
	   System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"//src//test//resources//chromedriver.exe");
		driver=new ChromeDriver();
		}
			if(prop.getProperty("browser").equalsIgnoreCase("firefox")) {
				   System.setProperty("webdriver.gecko.driver",System.getProperty("user.dir")+"//src//test//resources//geckodriver.exe");
					driver=new FirefoxDriver();
					}	
			
	
		}
		driver.get(url);
		return driver;
		}
		*/
