package coverFox_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFox_HomePage
{
	
	//variables
	//constructor
	//method
	
	//variables
	
	@FindBy(xpath = "//div[text()='Male']") private WebElement maleButton;
	
	// Constructor
	
	public CoverFox_HomePage (WebDriver driver) 
	{
		
		PageFactory.initElements(driver, this);
		
	}
	
	// Method
	
	public void clickOnMaleButton()
	{
		
		maleButton.click();
		
	}

}
