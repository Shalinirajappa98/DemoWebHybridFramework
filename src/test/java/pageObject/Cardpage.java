package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Cardpage extends BasePage {
	public Cardpage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(name="removefromcart")
	private WebElement checkboxcard;
	public WebElement getCheckboxcard() {
		return checkboxcard;
	}
	public void setCheckboxcard() {
		checkboxcard.click();
	}
	@FindBy(xpath="//input[@class='button-2 update-cart-button']")
	private WebElement updatebtn;
	public WebElement getUpdatebtn() {
		return updatebtn;
	}
	public void setUpdatebtn() {
		updatebtn.click();
	}
	

}
