package seleniumbasics;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class MultipleWindowHandling extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultipleWindowHandling obj = new MultipleWindowHandling();
		obj.browserLaunch();
		obj.verifyMultipleWindow();
	}
	
	public void verifyMultipleWindow() {
		driver.navigate().to("https://demo.guru99.com/popup.php");
		String window1 = driver.getWindowHandle();
		WebElement clickHere = driver.findElement(By.linkText("Click Here"));
		clickHere.click();
		Set <String> handleIds = driver.getWindowHandles();
		Iterator<String> iter = handleIds.iterator();
		while(iter.hasNext()) {
			String currentId = iter.next();
			if(!currentId.equals(window1)) {
				driver.switchTo().window(currentId);
				WebElement email = driver.findElement(By.xpath("//input[@name='emailid']"));
				email.sendKeys("krishnan702@gmail.com");
				WebElement submit = driver.findElement(By.xpath("//input[@name='btnLogin']"));
				submit.click();
			}
		}
	}

}
