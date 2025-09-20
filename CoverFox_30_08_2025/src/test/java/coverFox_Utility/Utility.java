package coverFox_Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class Utility 
{
	
	// ScreenShot
	// Excell
	// External File
	// Scroll Into View
	
	// ScreenShot
	
	public static void takeScreenShot(WebDriver driver,String fileName) throws IOException
	{
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		File dest = new File(System.getProperty("user.dir")+"//ScreenShot//"+fileName+".png");
		
		FileHandler.copy(src, dest);
		
	}
	
	// File From Excell
	
	public static String fileFromExcell(String filePath,String sheetName,int rowNum,int cellNum) throws EncryptedDocumentException, IOException
	{
		
		FileInputStream myFile=new FileInputStream(filePath);
		
		String value = WorkbookFactory.create(myFile).getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
		
		return value;
		
	}
	
	// File From External File
	
	public static String fileFromExternalFile(String filePath,String key) throws IOException
	{
		
		FileInputStream myFile=new FileInputStream(filePath);
		
		Properties pop=new Properties();
		
		pop.load(myFile);
		
	   String value	= pop.getProperty(key);
	   
	   return value;
		
	}
	
	// Scroll Into View
	
	public static void scrollIntoViwee(WebDriver driver,WebElement element)
	{
		
		JavascriptExecutor js= ((JavascriptExecutor)driver);
		
		js.executeScript("arguments[0].scrollIntoView(true)", element);
		
	}
	

}
