package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase {
	protected WebDriver driver;
	private static String baseUrl = "https://www.saucedemo.com/";
	
	@BeforeTest
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Open the browser.");
	}
	
	@BeforeMethod
	public void navigateToBase() {
		driver.get(baseUrl);
	}
	
	@AfterTest
	public void tearDown() {
		System.out.println("Close the browser!");
		if(driver!=null) {
			driver.quit();
		}
	}
}
