package coverFox_Test;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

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

	CoverFox_HomePage homePage;
	CoverFox_AddressDetailPage addressDetailPage;
	CoverFox_HealthPlan healthPlanPage;
	CoverFox_ResultPage resultPage;
	CoverFox_MemberDetailsPage memberDetailPage;
	String filePath;
	
	
	@BeforeTest
	
	public void initializing()
	{
		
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
		Thread.sleep(2000);
		homePage.clickOnMaleButton();
		Thread.sleep(2000);
		healthPlanPage.clickOnNextButton();
		Thread.sleep(2000);
		memberDetailPage.handleAgeDropDown(Utility.fileFromExcell(filePath, "Sheet1",0, 0));
		memberDetailPage.clickOnNextButton();
		Thread.sleep(2000);
		addressDetailPage.enterPinCode(Utility.fileFromExcell(filePath,"Sheet1",0,1));
		Thread.sleep(2000);
		addressDetailPage.enterMobileNumber(Utility.fileFromExcell(filePath, "Sheet1", 0, 2));
		Thread.sleep(2000);
		addressDetailPage.clickOnContineuButton();
		Thread.sleep(2000);
	}
	
	
	@Test
	
	public void validateBanners() throws InterruptedException
	{
		Thread.sleep(2000);
		assertEquals(resultPage.resultFromBanners(), resultPage.resultFromText());
		
	}
	
	@AfterTest
	
	public void close()
	{
		
		close();
		
	}
	
}
