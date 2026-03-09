package seleniumbasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandlingFileUploads extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingFileUploads obj = new HandlingFileUploads();
		obj.browserLaunch();
//		obj.verifyFileUploadUsingSendkeys();
		try {
			obj.verifyFileUploadUsingRobot();
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void verifyFileUploadUsingSendkeys() {
		driver.navigate().to("https://demo.guru99.com/test/upload/");
		WebElement chooseFile = driver.findElement(By.xpath("//input[@id='uploadfile_0']"));
		chooseFile.sendKeys("C:\\Users\\GaminG\\git\\AutomationCourseRepo\\AutomationCourse\\src\\test\\resources\\test_document.pdf");
		WebElement terms = driver.findElement(By.xpath("//input[@id='terms']"));
		terms.click();
		WebElement submit = driver.findElement(By.xpath("//button[@id='submitbutton']"));
		submit.click();
	}
	
	public void verifyFileUploadUsingRobot() throws AWTException {
		driver.navigate().to("https://www.ilovepdf.com/pdf_to_word");
		WebElement chooseFile = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		chooseFile.click();
		
		StringSelection ss = new StringSelection("C:\\Users\\GaminG\\git\\AutomationCourseRepo\\AutomationCourse\\src\\test\\resources\\test_document.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		Robot r = new Robot();
			r.delay(2000);
			r.keyPress(KeyEvent.VK_ENTER); 
	 		r.keyRelease(KeyEvent.VK_ENTER); 
	 		r.keyPress(KeyEvent.VK_CONTROL); 
	 		r.keyPress(KeyEvent.VK_V); 
	 		r.keyRelease(KeyEvent.VK_CONTROL); 
	 		r.keyRelease(KeyEvent.VK_V); 
	 		r.keyPress(KeyEvent.VK_ENTER); 
	 		r.keyRelease(KeyEvent.VK_ENTER);
	 	
	}

}
