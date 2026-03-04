package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandlingTables extends Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingTables obj = new HandlingTables();
		obj.browserLaunch();
		obj.handleTablesFn();
		
	}
	
	public void handleTablesFn() {
		driver.navigate().to("https://money.rediff.com/indices/nse");
		WebElement tableElement = driver.findElement(By.id("dataTable"));
//		System.out.println(tableElement.getText());
		
		WebElement tableRow = driver.findElement(By.xpath("//table[@id='dataTable']/tbody/tr[10]"));
		System.out.println(tableRow.getText());
	}

}
