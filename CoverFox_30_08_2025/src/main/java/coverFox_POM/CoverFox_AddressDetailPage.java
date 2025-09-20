package coverFox_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFox_AddressDetailPage 
{
	
	// Variable
    // Constructor
	// Method
	
	// Variable
	
	@FindBy(className = "mp-input-text") private WebElement pinCode;
	
	@FindBy(xpath = "//input[@id='want-expert']") private WebElement mobileNumber;
	
	@FindBy(className = "next-btn") private WebElement contineuButton;
	
	// Constructor
	
	public CoverFox_AddressDetailPage(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
		
	}
	
	// Method
	
	public void enterPinCode(String pinCodeFromExcell)
	{
		
		pinCode.sendKeys(pinCodeFromExcell);
		
	}
	
	public void enterMobileNumber(String mobileNumberFromExcell)
	{
		
		mobileNumber.sendKeys(mobileNumberFromExcell);
		
	}
	
	public void clickOnContineuButton()
	{
		
		contineuButton.click();
		
	}

}
