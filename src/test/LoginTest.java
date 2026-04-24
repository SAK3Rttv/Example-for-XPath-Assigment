package test;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import main.LoginPage;
import main.ProductsPage;

public class LoginTest extends TestBase {
	private LoginPage loginPage;
	private ProductsPage productsPage;
	private String username = "standard_user";
	private String password = "secret_sauce";
	
	@BeforeMethod
	public void setUpPage() {
		loginPage = new LoginPage(driver);
		productsPage = new ProductsPage(driver);
	}
	
	@Test (priority = 1)
	public void testValidLoginById() {
		loginPage.login(username, password, "id");
		assertTrue(productsPage.isInventoryDisplayed(), "Products page should be displayed after successfully login");
		System.out.println("XPath using ID Locator works!");
	}
	
	@Test (priority = 2)
	public void testValidLoginByName() {
		loginPage.login(username, password, "name");
		assertTrue(productsPage.isInventoryDisplayed(), "Products page should be displayed after successfully login");
		System.out.println("XPath using Name Locator works!");
	}
	
	@Test (priority = 3)
	public void testValidLoginByClassName() {
		loginPage.login(username, password, "className");
		assertTrue(productsPage.isInventoryDisplayed(), "Products page should be displayed after successfully login");
		System.out.println("XPath using ClassName Locator works!");
	}
}
