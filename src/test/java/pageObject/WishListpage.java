package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WishListpage extends BasePage {
	public WishListpage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(name="removefromcart")
	private WebElement wishlistcheckbox;
	
	public WebElement getWishlistcheckbox() {
		return wishlistcheckbox;
	}
	public void setWishlistcheckbox() {
		wishlistcheckbox.click();
	}
	
	@FindBy(css="input[name='updatecart']")
	private WebElement updatebtn;

	public WebElement getUpdatebtn() {
		return updatebtn;
	}
	public void setUpdatebtn() {
		updatebtn.click();
	}
	
	@FindBy(css="div[class='wishlist-content']")
	private WebElement wishlistemptytext;

	public WebElement getWishlistemptytext() {
		return wishlistemptytext;
	}
	public String setWishlistemptytext() {
		return wishlistemptytext.getText();
	}
	
}
