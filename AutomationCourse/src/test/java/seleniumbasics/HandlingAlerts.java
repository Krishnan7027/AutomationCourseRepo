package seleniumbasics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandlingAlerts extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingAlerts obj = new HandlingAlerts();
		obj.browserLaunch();
//		obj.verifySimpleAlert();
//		obj.verifyConfirmSimpleAlert();
		obj.verifyPromptAlert();
	}
	
	public void verifySimpleAlert() {
		driver.navigate().to("https://demoqa.com/alerts");
		WebElement simpleAlert = driver.findElement(By.xpath("//button[@id='alertButton']"));
		simpleAlert.click();
		//changing control from webpage to alert box
		Alert al = driver.switchTo().alert();
		al.accept();
	}

	public void verifyConfirmSimpleAlert() {
		driver.navigate().to("https://demoqa.com/alerts");
		WebElement confirmAlert = driver.findElement(By.xpath("//button[@id='confirmButton']"));
		confirmAlert.click();
		
		Alert al = driver.switchTo().alert();
//		al.accept();
		al.dismiss();
	}
	
	public void verifyPromptAlert() {
		driver.navigate().to("https://demoqa.com/alerts");
		WebElement promptAlert = driver.findElement(By.xpath("//button[@id='promtButton']"));
		promptAlert.click();
		
		Alert al = driver.switchTo().alert();
		al.sendKeys("Krishnan");
		al.accept();
//		al.dismiss();
	}
}
