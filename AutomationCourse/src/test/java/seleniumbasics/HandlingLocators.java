package seleniumbasics;

import org.openqa.selenium.By;

public class HandlingLocators extends Base{

	public static void main(String[] args) {
		HandlingLocators obj = new HandlingLocators();
		obj.browserLaunch();
//		obj.verifyBrowserCommands();
		obj.verifyLocators();
	}
	
//	there are 8 locators in selenium
	public void verifyLocators() {
//		locate using id attribute
		driver.findElement(By.id("single-input-field"));
//		locate using class name attribute
		driver.findElement(By.className("form-control"));
//		locate using tag name attribute
		driver.findElement(By.tagName("input"));
//		locate using name attribute
		driver.findElement(By.name("viewport"));
//		locate using link text value
		driver.findElement(By.linkText("Simple Form Demo"));
//		locate using partial link text value
		driver.findElement(By.partialLinkText("Simple"));
//		locate using css selector
		driver.findElement(By.cssSelector("input[id='single-input-field']"));
//		locate using xpath (relative path)
		driver.findElement(By.xpath("//button[@id='button-one']"));
		driver.findElement(By.xpath("//button[starts-with(text(),'Show')]"));
		driver.findElement(By.xpath("//button[@id='button-one' and @type='button']"));
		driver.findElement(By.xpath("//button[@id='button-one' or @type='button']"));
//		locate using xpath access methods
		driver.findElement(By.xpath("//div[contains(text(),'Single Input Field')]//parent::div[@class='card']"));
		driver.findElement(By.xpath("//div[@class='card']//child::button[@id='button-one']"));
		//following
		driver.findElement(By.xpath("//button[@id='button-one']//following::div[@class='card']"));
		//preceding
		driver.findElement(By.xpath("//button[@id='button-one']//preceding::div[@class='card']"));
		//ancestor
		driver.findElement(By.xpath("//button[@id='button-one']//ancestor::div"));
		//descendant
		driver.findElement(By.xpath("//div[@class='card']//descendant::div"));

	}

}
