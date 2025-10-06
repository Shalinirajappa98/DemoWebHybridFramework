package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	public LoginPage(WebDriver driver) {
		super(driver);
	}
@FindBy(id="Email")
private WebElement emailid;
@FindBy(id="Password")
private WebElement Password;
@FindBy(xpath="//input[@class='button-1 login-button']")
private WebElement loginbtn;
public WebElement getEmailid() {
	return emailid;
}
public void setEmailid(String email) {
	emailid.sendKeys(email);
}
public WebElement getPassword() {
	return Password;
}
public void setPassword(String password) {
	Password.sendKeys(password);
}
public WebElement getLoginbtn() {
	return loginbtn;
}
public void setLoginbtn() {
	loginbtn.click();
}



}
