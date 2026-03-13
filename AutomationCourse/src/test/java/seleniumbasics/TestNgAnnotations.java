package seleniumbasics;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgAnnotations {

	@Test
	public void sampleTest() {
		System.out.println("Sample Test");
	}
	
	@BeforeMethod
	public void before() {
		System.out.println("before()");
	}
	
	@AfterMethod
	public void after() {
		System.out.println("after()");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("beforeClass()");
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("afterClass()");
	}
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("beforeTest()");
	}
	
	@AfterTest
	public void afterTest() {
		System.out.println("afterTest()");
	}
	
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("beforeSuite()");
	}
	
	@AfterSuite
	public void afterSuite() {
		System.out.println("afterSuite()");
	}

}
