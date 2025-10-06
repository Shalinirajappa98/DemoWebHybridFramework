package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class Myaccountpage extends BasePage{
	public Myaccountpage(WebDriver driver) {
		super(driver);
	}
	@FindBy(linkText="tenanta24@gmail.com")
	private WebElement accountid;
	public WebElement getAccountid() {
		return accountid;
	}
	public String setAccountid() {
		try {
		return accountid.getText();//try catch is because if invlid datas used logout may not be available so this is helpfullReasonataproviders
		}
		catch(Exception e) {
			return null;
		}
		
	}
	@FindBy(linkText="Log out")
	private WebElement logoutlink;
	public WebElement getLogoutlink() {
		return logoutlink;
	}
	public void setLogoutlink() {
		try {
		logoutlink.click();
	}
		catch(Exception e) {
			
		}}
		
		@FindBy(xpath="//div[@class='master-wrapper-page']/descendant::ul[2]/li[2]/a")
		private WebElement computer;
		public WebElement getComputer() {
			return computer;
		}
		public void setComputer() {
			computer.click();
		}
		@FindBy(linkText="$25 Virtual Gift Card")
		private WebElement virtualgift;
		public WebElement getVirtualgift() {
			return virtualgift;
		}
		public void setVirtualgift() {
			virtualgift.click();
		}
		
		
		

}