package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class Productpage extends BasePage {
	public Productpage(WebDriver driver) {
      super(driver);
}
	@FindBy(xpath="//div[@class='master-wrapper-content']/div[4]/descendant::h2[1]/a")
	private WebElement desktop;
	
	public WebElement getDesktop() {
		return desktop;
	}
	public void setDesktop() {
		Actions act=new Actions(driver);
		act.moveToElement(desktop).click().perform();
	}
	@FindBy(linkText="Build your own cheap computer")
	private WebElement specificdesktop;
	public WebElement getSpecificdesktop() {
		return specificdesktop;
	}
	public void setSpecificdesktop() {
		specificdesktop.click();
	}
	@FindBy(id="add-to-cart-button-72")
	private WebElement addtocardbtn;

	public WebElement getAddtocardbtn() {
		return addtocardbtn;
	}
	public void setAddtocardbtn() {
		addtocardbtn.click();
	}
	@FindBy(id="giftcard_2_RecipientName")
	private WebElement RecipientName;
	@FindBy(id="giftcard_2_RecipientEmail")
	private WebElement RecipientEmail;
	@FindBy(id="add-to-wishlist-button-2")
	private WebElement wishlitbtn;

	public WebElement getRecipientName() {
		return RecipientName;
	}
	public void setRecipientName(String name) {
		RecipientName.sendKeys(name);
	}
	public WebElement getRecipientEmail() {
		return RecipientEmail;
	}
	public void setRecipientEmail(String email) {
		RecipientEmail.sendKeys(email);
	}
	public WebElement getWishlitbtn() {
		return wishlitbtn;
	}
	public void setWishlitbtn() {
		wishlitbtn.click();
	}
	
}