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
		obj.verifyConfirmSimpleAlert();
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
		WebElement simpleAlert = driver.findElement(By.xpath("//button[@id='confirmButton']"));
		simpleAlert.click();
		
		Alert al = driver.switchTo().alert();
//		al.accept();
		al.dismiss();
	}
}
