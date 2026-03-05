package seleniumbasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HandlingActions extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingActions obj = new HandlingActions();
		obj.browserLaunch();
//		obj.verifyRightClick();
//		obj.verifyMouseOver();
//		obj.verifyDragAndDrop();
		obj.verifyKeyboardActions();
		
	}
	
	public void verifyRightClick() {
		WebElement othersTab = driver.findElement(By.xpath("//a[@id='others']"));
		Actions act = new Actions(driver);
		act.contextClick(othersTab).build().perform();
	}
	
	public void verifyMouseOver() {
		WebElement othersTab = driver.findElement(By.xpath("//a[@id='others']"));
		Actions act = new Actions(driver);
		act.moveToElement(othersTab).build().perform();
	}
	
	public void verifyDragAndDrop() {
		driver.navigate().to("https://demoqa.com/droppable");
		WebElement dragMe = driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement dropMe = driver.findElement(By.xpath("//div[@id='droppable']"));
		Actions act = new Actions(driver);
		act.dragAndDrop(dragMe, dropMe).build().perform();
	}
	
	public void verifyKeyboardActions() {
		Robot robj;
		try {
			robj = new Robot();
			robj.keyPress(KeyEvent.VK_CONTROL);
			robj.keyPress(KeyEvent.VK_T);
			robj.keyRelease(KeyEvent.VK_CONTROL);
			robj.keyRelease(KeyEvent.VK_T);

		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
