package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class HandlingJsExecuter extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingJsExecuter obj = new HandlingJsExecuter();
		obj.browserLaunch();		obj.verifyJsExecuter();
	}
	
	public void verifyJsExecuter() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement messageBox = driver.findElement(By.id("single-input-field"));
		messageBox.sendKeys("test message");
		WebElement showMessageButton = driver.findElement(By.id("button-one"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", showMessageButton);
		//scroll using js 
		js.executeScript("window.scrollBy(0,350)", "");
		js.executeScript("window.scrollBy(0,-350)", "");
	}

}
