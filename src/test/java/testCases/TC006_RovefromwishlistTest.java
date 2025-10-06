package testCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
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
public class TC006_RovefromwishlistTest extends Baseclass{
	@Test
	public void removeWishlist() throws InterruptedException {
		/*Homepage home=new Homepage(driver);
		home.setLoginlink();
		LoginPage login=new LoginPage(driver);
		ReadProperties rd=new ReadProperties();
		String Username=rd.fetchProperties("Username");
		String password=rd.fetchProperties("Password");
		login.setEmailid(Username);
		login.setPassword(password);
		login.setLoginbtn();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500);");
		Myaccountpage acc=new Myaccountpage(driver);
		acc.setVirtualgift();
		js.executeScript("window.scrollBy(0,500);");
		Productpage virtualgift=new Productpage(driver);
	
		virtualgift.setRecipientName("shalu");
		virtualgift.setRecipientEmail("shalu@gmail.com");
	
		virtualgift.setWishlitbtn();*/
		
		Homepage home=new Homepage(driver);
		home.setWishlistlink();
		WishListpage wish=new WishListpage(driver);
		Thread.sleep(2000);
		wish.setWishlistcheckbox();
		Thread.sleep(2000);
		wish.setUpdatebtn();
		Thread.sleep(4000);
		String text=wish.setWishlistemptytext();
		System.out.println(text);
		Assert.assertEquals(text, "The wishlist is empty!");//The wishlist is empty!
	}

}
