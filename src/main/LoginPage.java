package main;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	private By usernameInput;
	private By passwordInput;
	private By loginBtn;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	private void selectLocater(String locater) {
		if (locater.equalsIgnoreCase("id")) {
			usernameInput = By.xpath(".//input[@id=\"user-name\"]");
			passwordInput = By.xpath(".//input[@id=\"password\"]");
			loginBtn = By.xpath(".//input[@id=\"login-button\"]");
		} else if(locater.equalsIgnoreCase("name")) {
			usernameInput = By.xpath(".//input[@name=\"user-name\"]");
			passwordInput = By.xpath(".//input[@name=\"password\"]");
			loginBtn = By.xpath(".//input[@name=\"login-button\"]");
		} else if(locater.equalsIgnoreCase("className")) {
			usernameInput = By.xpath(".//input[@class='input_error form_input'][@type='text']");
			passwordInput = By.xpath(".//input[@class='input_error form_input'][@type='password']");
			loginBtn = By.xpath(".//input[@class='submit-button btn_action']");
		} else {
			System.out.println("Wrong Input!");
		}
	}
	
	private void enterUsername(String username) {
		driver.findElement(usernameInput).sendKeys(username);
	}
	private void enterPassword(String password) {
		driver.findElement(passwordInput).sendKeys(password);
	}
	private void clickLogin() {
		driver.findElement(loginBtn).click();
	}
	
	public void login(String username,String password,String locater) {
		Set<String> set = Set.of("id","name","classname");
		if (!set.contains(locater.toLowerCase())) {
			System.out.println("Wrong locater input!");
			return;
		}
		selectLocater(locater);
		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}
}
