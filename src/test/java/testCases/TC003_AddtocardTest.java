package testCases;



import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseclass.Baseclass;
import pageObject.Myaccountpage;
import pageObject.Productpage;
@Listeners(utilities.MyLisener.class)
public class TC003_AddtocardTest extends Baseclass{
	@Test
	public void addToCard() throws InterruptedException {
		Myaccountpage acc=new Myaccountpage(driver);
		acc.setComputer();
		Productpage product=new Productpage(driver);
		product.setDesktop();
		product.setSpecificdesktop();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500);");
		product.setAddtocardbtn();
	}

}
