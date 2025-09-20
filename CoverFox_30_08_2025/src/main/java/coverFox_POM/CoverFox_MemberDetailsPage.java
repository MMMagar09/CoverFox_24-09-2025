package coverFox_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CoverFox_MemberDetailsPage 
{

	// Variables
	// Constructor
	// Method
	
	// Variables
	
	@FindBy(xpath = "//select[@id='Age-You']") private WebElement dropDown;
	
	@FindBy(className = "next-btn") private WebElement nextButton;
	
	// Constructor
	
	public CoverFox_MemberDetailsPage(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
		
	}
	
	// Method
	
	public void handleAgeDropDown(String age)
	{
		
		Select slt=new Select(dropDown);
		slt.selectByValue(age + "y");
		
	}
	
	public void clickOnNextButton()
	{
		
		nextButton.click();
		
	}
	
}
