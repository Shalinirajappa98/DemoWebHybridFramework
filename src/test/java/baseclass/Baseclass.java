package baseclass;

import java.io.IOException;
import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import pageObject.Homepage;
import pageObject.LoginPage;
import utilities.ReadProperties;
import utilities.WebDriverUtility;

public class Baseclass {
	public  WebDriver driver;
	public static WebDriver sdriver;
	WebDriverUtility web;
	
	@BeforeClass
    public void setUp() throws IOException {
    	driver=new ChromeDriver();
    	sdriver=driver;
    	web=new WebDriverUtility();
    	web.maximizeWindow(driver);
    	web.implicitWait(driver, 20);
    	ReadProperties read=new ReadProperties();
    	String url=read.fetchProperties("URL");
    	driver.get(url);
    }
	
	@BeforeMethod
	public void login() {
		Homepage home=new Homepage(driver);
		home.setLoginlink();
		LoginPage login=new LoginPage(driver);
		ReadProperties rd=new ReadProperties();
		String username=rd.fetchProperties("Username");
		String password=rd.fetchProperties("Password");
		login.setEmailid(username);
		login.setPassword(password);
		login.setLoginbtn();
	}
	
   
public String randomString() {
	String randomAlpha=RandomStringUtils.randomAlphabetic(5);
	return randomAlpha;
}	
public String randomNumber() {
	String randomnum=RandomStringUtils.randomAlphanumeric(3);
	return randomnum;
}
	public String alphaNumeric() {
		String ra=RandomStringUtils.randomAlphabetic(4);
		String rn=RandomStringUtils.randomNumeric(3);
		return ra+rn;
	}
	public String password() {
		String ra=RandomStringUtils.randomAlphabetic(4);
		String rn=RandomStringUtils.randomNumeric(3);
		return ra+"@"+rn;
	}
	
	
	 @AfterClass
	 public void tearUp() {
	    	driver.quit();
	    	
	    }
	
}	

