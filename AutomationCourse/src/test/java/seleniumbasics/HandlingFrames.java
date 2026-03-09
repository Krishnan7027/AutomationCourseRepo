package seleniumbasics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingFrames extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingFrames obj = new HandlingFrames();
		obj.browserLaunch();
//		obj.verifyFrames();
		obj.test();
//		obj.closeAndQuit();
	}
	
	public void verifyFrames() {
		driver.navigate().to("https://demoqa.com/frames/");
		List <WebElement> totalFrames = driver.findElements(By.tagName("iframe"));
		System.out.println(totalFrames.size());
		
		WebElement frame1 = driver.findElement(By.id("frame1"));
		driver.switchTo().frame(frame1);
		WebElement frame1Head = driver.findElement(By.id("sampleHeading"));
		System.out.println(frame1Head.getText());
		
		//switch to previous content
		driver.switchTo().defaultContent();
	}
	
	public void test() {
//		driver.navigate().to("https://www.booking.com/");
//		driver.findElement(By.xpath("//button[@aria-label='Dismiss sign-in info.']")).click();
		
		driver.navigate().to("https://www.booking.com");

		// Define a wait (up to 10 seconds)
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
		    // Wait for the 'X' button of the sign-in modal to appear and click it
		    WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[@aria-label='Dismiss sign-in info.']")));
		    
		    closeButton.click();
		    System.out.println("Modal closed successfully.");
		} catch (Exception e) {
		    System.out.println("Modal did not appear or locator changed.");
		}

		
		
	}

}
