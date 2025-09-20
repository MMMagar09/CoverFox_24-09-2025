package coverFox_POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFox_ResultPage 
{

	// Variables
	// Constructor
	// Method
	
	// Variable
	
	@FindBy(xpath = "//div[contains(text(),'Health Insurance Plans')]") private WebElement text;
	
	@FindBy(className = "plan-card-container") private List<WebElement> banners;
	
	// Constructor
	
	public CoverFox_ResultPage(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
		
	}
	
	// Method
	
	public int resultFromText()
	{
		
		String[] myText = text.getText().split(" ");
		
		int result = Integer.parseInt(myText[0]);
		
		return result;
		
	}
	
	public int resultFromBanners()
	{
		
		int bannersSize = banners.size();
		
		return bannersSize;
		
	}
	
}
