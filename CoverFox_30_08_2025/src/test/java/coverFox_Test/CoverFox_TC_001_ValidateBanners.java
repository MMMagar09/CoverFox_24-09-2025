package coverFox_Test;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import coverFox_Base.Base;
import coverFox_POM.CoverFox_AddressDetailPage;
import coverFox_POM.CoverFox_HealthPlan;
import coverFox_POM.CoverFox_HomePage;
import coverFox_POM.CoverFox_MemberDetailsPage;
import coverFox_POM.CoverFox_ResultPage;
import coverFox_Utility.Utility;

public class CoverFox_TC_001_ValidateBanners extends Base
{

	public static Logger logger;
	CoverFox_HomePage homePage;
	CoverFox_AddressDetailPage addressDetailPage;
	CoverFox_HealthPlan healthPlanPage;
	CoverFox_ResultPage resultPage;
	CoverFox_MemberDetailsPage memberDetailPage;
	String filePath;
	
	
	@BeforeTest
	
	public void initializing()
	{
		logger=Logger.getLogger("CoverFox_30/08/2025");
		PropertyConfigurator.configure("log4j.properties");
		logger.info("Open Browser");
		openBrowser();
		homePage=new CoverFox_HomePage(driver);
		addressDetailPage=new CoverFox_AddressDetailPage(driver);
		healthPlanPage=new CoverFox_HealthPlan(driver);
		resultPage=new CoverFox_ResultPage(driver);
		memberDetailPage=new CoverFox_MemberDetailsPage(driver);
		filePath=System.getProperty("user.dir")+"//CoverFoxNew.xlsx//";
		//C:\Users\rahul\eclipse-workspace\CoverFox_30_08_2025\CoverFoxNew.xlsx
		
	}
	
	@BeforeClass
	
	public void preCondition() throws EncryptedDocumentException, IOException, InterruptedException
	{
		logger.info("Click On Male Button");
		Thread.sleep(2000);
		homePage.clickOnMaleButton();
		Thread.sleep(2000);
		logger.info("Click On Next Button");
		healthPlanPage.clickOnNextButton();
		Thread.sleep(2000);
		logger.info("Handle Age Drop Down");
		logger.warn("Age Between 18 to 75");
		memberDetailPage.handleAgeDropDown(Utility.fileFromExcell(filePath, "Sheet1",0, 0));
		logger.info("Click On Next Button");
		memberDetailPage.clickOnNextButton();
		Thread.sleep(2000);
		logger.info("Enter Pin Code");
		addressDetailPage.enterPinCode(Utility.fileFromExcell(filePath,"Sheet1",0,1));
		Thread.sleep(2000);
		logger.info("Enter Mobile Number");
		addressDetailPage.enterMobileNumber(Utility.fileFromExcell(filePath, "Sheet1", 0, 2));
		Thread.sleep(2000);
		logger.info("Click On Contineu Button");
		addressDetailPage.clickOnContineuButton();
		Thread.sleep(2000);
	}
	
	
	@Test
	
	public void validateBanners() throws InterruptedException
	{
		logger.info("Validate Banners");
		Thread.sleep(2000);
		assertEquals(resultPage.resultFromBanners(), resultPage.resultFromText());
		
	}
	
	@AfterTest
	
	public void close() throws InterruptedException
	{
		
		Thread.sleep(2000);
		logger.info("Close Browser");
		closeBrowser();
		
	}
	
}
