package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdownCheckboxRadiobutton extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingDropdownCheckboxRadiobutton obj = new HandlingDropdownCheckboxRadiobutton();
		obj.browserLaunch();
//		obj.verifyDropdownButton();
		obj.verifyCheckBoxButton();
//		obj.verifyRadioButton();
	}
	
	public void verifyDropdownButton() {
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement dropdownButton = driver.findElement(By.id("dropdowm-menu-1"));
		Select sobj = new Select(dropdownButton);
		
		// select by index
		sobj.selectByIndex(2);
		
		// select by value
		sobj.selectByValue("c#");
		
		//select by visible text
		sobj.selectByVisibleText("SQL");
	}
	
	public void verifyCheckBoxButton() {
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement checkBoxButton = driver.findElement(By.xpath("//input[@value='option-2']"));
		checkBoxButton.click();
		//predefined method
		System.out.println(checkBoxButton.isSelected());
	}
	
	public void verifyRadioButton() {
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement radioButton = driver.findElement(By.xpath("//input[@value='purple']"));
		radioButton.click();
	}

}
