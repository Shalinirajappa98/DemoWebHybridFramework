package testCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseclass.Baseclass;
import pageObject.Homepage;
import pageObject.LoginPage;
import pageObject.Myaccountpage;
import pageObject.Productpage;
import pageObject.WishListpage;
import utilities.ReadProperties;
@Listeners(utilities.MyLisener.class)
public class Tc005_addToWishlistTest extends Baseclass{
	@Test
	public void addToWishlist() throws InterruptedException {
		/*Homepage home=new Homepage(driver);
		home.setLoginlink();
		LoginPage login=new LoginPage(driver);
		ReadProperties rd=new ReadProperties();
		String Username=rd.fetchProperties("Username");
		String password=rd.fetchProperties("Password");
		login.setEmailid(Username);
		login.setPassword(password);
		login.setLoginbtn();*/
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500);");
		Myaccountpage acc=new Myaccountpage(driver);
		acc.setVirtualgift();
		js.executeScript("window.scrollBy(0,500);");
		Productpage virtualgift=new Productpage(driver);
		Thread.sleep(2000);
		virtualgift.setRecipientName("shalu");
		virtualgift.setRecipientEmail("shalu@gmail.com");
		Thread.sleep(2000);
		virtualgift.setWishlitbtn();
		Thread.sleep(2000);
}
}