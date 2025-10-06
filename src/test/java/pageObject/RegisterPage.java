package pageObject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage{

	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(id="gender-male")
	private WebElement radiobtn;
	@FindBy(id="FirstName")
	private WebElement txtFirstname;
	@FindBy(id="LastName")
	private WebElement txtLastname;
	@FindBy(id="Email")
	private WebElement txtEmail;
	@FindBy(id="Password")
	private WebElement txtPassword;
	@FindBy(id="ConfirmPassword")
	private WebElement txtConfirmPassword;
	@FindBy(id="register-button")
	private WebElement registerbtn;
	
	
	@FindBy(xpath="//div[@class='master-wrapper-content']/div[4]/div/following-sibling::div/descendant::div[3]/div[1]")
	private WebElement successMsg;
	@FindBy(xpath="//input[@type='button' and @class='button-1 register-continue-button']")
	private WebElement continuebutton;
	
	public WebElement getContinuebutton() {
		return continuebutton;
	}
	public void clickontinue() {
		continuebutton.click();
	}
	public WebElement getRadiobtn() {
		return radiobtn;
	}
	public void gender() {
		radiobtn.click();
	}
	public WebElement getTxtFirstname() {
		return txtFirstname;
	}
	public void txtfirst(String firstname) {
		txtFirstname.sendKeys(firstname);
	}
	
	public String getMsg() {
		try {
		return successMsg.getText();
		}
		catch(Exception e){
			return e.getMessage();
		}
		
		
	}
	public WebElement getTxtLastname() {
		return txtLastname;
	}
	public void setTxtLastname(String lastname) {
		txtLastname.sendKeys(lastname);
	}
	public WebElement getTxtEmail() {
		return txtEmail;
	}
	public void setTxtEmail(String emailid) {
		txtEmail.sendKeys(emailid);
	}
	public WebElement getTxtPassword() {
		return txtPassword;
	}
	public void setTxtPassword(String Password) {
		txtPassword.sendKeys(Password);
	}
	public  WebElement getTxtConfirmPassword() {
		return txtConfirmPassword;
	}
	public void setTxtConfirmPassword(String ConfirmPassword) {
		txtConfirmPassword.sendKeys(ConfirmPassword);
	}
	public WebElement getRegisterbtn() {
		return registerbtn;
	}
	public void setRegisterbtn() {
		registerbtn.click();
	}
}
