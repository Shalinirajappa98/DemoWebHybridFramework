package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends BasePage {
	public Homepage(WebDriver driver) {
		super(driver);
	}
	@FindBy(linkText="Register")
	private WebElement register;
	public WebElement getRegister() {
		return register;
	}
	public void clickRegister() {
	register.click();
	}
	@FindBy(linkText="Log in")
	private WebElement loginlink;
	public WebElement getLoginlink() {
		return loginlink;
	}
	public void setLoginlink() {
		loginlink.click();
	}
	@FindBy(linkText="Shopping cart")
	private WebElement shoppingcardlink;
	public WebElement getShoppingcardlink() {
		return shoppingcardlink;
	}
	public void setShoppingcardlink() {
		shoppingcardlink.click();
	}
	@FindBy(linkText="Wishlist")
	private WebElement wishlistlink;
	public WebElement getWishlistlink() {
		return wishlistlink;
	}
	public void setWishlistlink() {
		wishlistlink.click();
	}
	
	


}