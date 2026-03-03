package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdownCheckboxRadiobutton extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingDropdownCheckboxRadiobutton obj = new HandlingDropdownCheckboxRadiobutton();
		obj.browserLaunch();
		obj.verifyDropdownButton();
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

}
