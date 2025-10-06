package testCases;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseclass.Baseclass;
import pageObject.Homepage;
import pageObject.LoginPage;
import pageObject.Myaccountpage;
import utilities.DaataProviders;
import utilities.Dataprovidersforexcel;
import utilities.JavaUtility;
import utilities.ReadExcel2;
import utilities.ReadProperties;
@Listeners(utilities.MyLisener.class)
public class TC002_LoginTest extends Baseclass{
	@Test//(dataProvider="listexcel", dataProviderClass=Dataprovidersforexcel.class)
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
		Myaccountpage acc=new Myaccountpage(driver);
		String text=acc.setAccountid();
		
		if (text != null && text.equals(username)) { // check null first
		    acc.setLogoutlink();
		    System.out.println("Login successful: " + username);//This is for dataproviders.
		} else {
		    System.out.println("Login failed: " + username);
		} 

		JavaUtility java=new JavaUtility();
		System.out.println(java.getSystemDateInFormat());
	}

	}

