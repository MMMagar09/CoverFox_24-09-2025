package coverFox_Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Base 
{
    static protected WebDriver driver;
	public void openBrowser()
	{
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--disable-notifications");
	    driver=new ChromeDriver(option);
		driver.get("https://www.coverfox.com/");
		
	}
	
	public void closeBrowser()
	{
		
		driver.close();
		
	}
	
}
