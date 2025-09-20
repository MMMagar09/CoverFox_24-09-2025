package coverFox_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFox_HealthPlan 
{

	//Variables
	//Constructor
	//Method
	
	//Variables
	
	@FindBy(xpath = "//div[text()=' Next ']") private WebElement nextButton;
	
	
	//Constructor
	
	public CoverFox_HealthPlan(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
		
	}
	
	// Method
	
	public void clickOnNextButton()
	{
		
		nextButton.click();
		
	}
	
	
}
