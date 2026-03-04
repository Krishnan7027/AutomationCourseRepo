package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandlingWebElementCommands extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingWebElementCommands obj = new HandlingWebElementCommands();
		obj.browserLaunch();
		obj.verifyWebElement();
	}
	
	public void verifyWebElement() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement messageBox = driver.findElement(By.id("single-input-field"));
		messageBox.sendKeys("test message");
		
		WebElement showMessageButton = driver.findElement(By.id("button-one"));
		showMessageButton.click();
		//predefined methods
		System.out.println(showMessageButton.isDisplayed());
		System.out.println(showMessageButton.isEnabled());
		
		WebElement yourMessage = driver.findElement(By.id("message-one"));
		System.out.println(yourMessage.getText());
		
		messageBox.clear();
	}

}
