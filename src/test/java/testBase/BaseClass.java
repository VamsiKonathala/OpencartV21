package testBase;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class BaseClass {
	public WebDriver driver;
	public Logger logger;
	public Properties prop;
	@BeforeClass(groups= {"Master","Regression","DataDriven","Sanity"})
	@Parameters({"os","browser"})
	public void setUp(String os,String browser ) throws IOException, IllegalAccessException {
		prop = new Properties();
		try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
		    if (input == null) {
		        throw new FileNotFoundException("config.properties not found in resources folder");
		    }
		    prop.load(input);
		}

		logger=LogManager.getLogger(this.getClass());
		switch (browser.toLowerCase()) {
		case "chrome": 
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();break;
		case "firefox": 
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();break;
		case "edge": 
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();break;
		default:
			logger.error("Invalid browser"+browser);
			throw new IllegalAccessException("Unsupported browser"+browser);
		}
		
		logger=LogManager.getLogger(this.getClass());
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
		driver.get(prop.getProperty("AppURL"));
		driver.manage().window().maximize();

	}
	@AfterClass(groups= {"Master","Regression","DataDriven","Sanity"})
	public void tearDown() {
     if(driver!=null) {
     driver.quit();
     }
	}
    
    public String randomString() {
    	String generateRandomString= RandomStringUtils.randomAlphabetic(5);
    	return generateRandomString;
    }
    
    public String randomNumber() {
    	String generateRandomNum= RandomStringUtils.randomNumeric(10);
    	return generateRandomNum;
    }
    public String randomPass() {
    	String generateRandomPass= RandomStringUtils.randomAlphanumeric(8);
    	return generateRandomPass;
    }
}
