package seleniumbasics;

public class BrowserAndNavigationCommands extends Base {

	public static void main(String[] args) {
		BrowserAndNavigationCommands obj = new BrowserAndNavigationCommands();
		obj.browserLaunch();
//		obj.verifyBrowserCommands();
		obj.verifyNavigationCommands();
	}

	public void verifyBrowserCommands() {
//		get browser title
		String title = driver.getTitle();
		System.out.println("Title: " + title);
//		get browser url
		String url = driver.getCurrentUrl();
		System.out.println("Url: " + url);
//		get window handle ID
		String handleId = driver.getWindowHandle();
		System.out.println("Handle Id: "+handleId);
//		get page source
		String pageSource = driver.getPageSource();
		System.out.println("Page source: "+pageSource);
	}
	
	public void verifyNavigationCommands() {
		driver.navigate().to("https://www.amazon.in/");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
	}

}
