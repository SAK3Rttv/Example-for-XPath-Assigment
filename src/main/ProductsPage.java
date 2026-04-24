package main;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductsPage {
	private WebDriver driver;
	private By inventoryList = By.className("inventory_item");
	
	public ProductsPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public List<WebElement> getInventoryItems() {
		return driver.findElements(inventoryList);
	}
	
	public boolean isInventoryDisplayed() {
		return !getInventoryItems().isEmpty();
	}
}
