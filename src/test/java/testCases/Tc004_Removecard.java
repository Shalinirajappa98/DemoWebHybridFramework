package testCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseclass.Baseclass;
import pageObject.Cardpage;
import pageObject.Homepage;
import pageObject.LoginPage;
import pageObject.Myaccountpage;
import pageObject.Productpage;
import utilities.ReadProperties;
@Listeners(utilities.MyLisener.class)
public class Tc004_Removecard extends Baseclass{
	@Test()
	public void removeFromCard() throws InterruptedException {
		/*Homepage home=new Homepage(driver);
		home.setLoginlink();
		LoginPage login=new LoginPage(driver);
		ReadProperties rd=new ReadProperties();
		String Username=rd.fetchProperties("Username");
		String password=rd.fetchProperties("Password");
		login.setEmailid(Username);
		login.setPassword(password);
		login.setLoginbtn();
		Myaccountpage acc=new Myaccountpage(driver);
		acc.setComputer();
		Productpage product=new Productpage(driver);
		product.setDesktop();
		product.setSpecificdesktop();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500);");
		product.setAddtocardbtn();*/
		Homepage home=new Homepage(driver);
		Thread.sleep(2000);
		home.setShoppingcardlink();
		Cardpage card=new Cardpage(driver);
		Thread.sleep(2000);
		card.setCheckboxcard();
		Thread.sleep(2000);
		card.setUpdatebtn();
		
		
	}

}
