# Selenium XPath Strategy: Dynamic Attribute Locator

This project demonstrates a professional approach to **XPath locator strategies**. Instead of hardcoding one method, this suite uses a dynamic selection logic to validate the login flow of [Swag Labs](https://saucedemo.com) using three different XPath attributes.

## 🎯 Assignment Coverage
This single repository covers three core automation objectives:
1.  **Task 1: XPath by ID** - Entire login flow driven by `[@id='...']`
2.  **Task 2: XPath by Name** - Entire login flow driven by `[@name='...']`
3.  **Task 3: XPath by ClassName** - Entire login flow driven by `[@class='...']`

## 🏗️ Technical Architecture (POM)
I implemented a **Page Object Model (POM)** with a dynamic switch mechanism:

*   **Dynamic `selectLocater(String type)`**: A private method in `LoginPage` that re-assigns the `By` locators for the entire page based on the requested strategy.
*   **Encapsulated Logic**: The test scripts only call `login(user, pass, "strategy")`, hiding the complex XPath strings from the test layer.
*   **Validation**: Uses `ProductsPage` verification to ensure each strategy successfully completes the authentication handshake.

## 📁 Project Structure
- **`LoginPage.java`**: The engine that switches XPaths between ID, Name, and ClassName.
- **`LoginTest.java`**: Contains three separate TestNG tests, each triggering a full locator re-assignment.
- **`TestBase.java`**: Standardizes the WebDriver lifecycle.

## 🚀 How to Run
1. **Clone**:
   ```bash
   git clone https://github.com/SAK3Rttv/Example-for-XPath-Assigment.git
   ```
2. **Import**: Open as an **Existing Maven Project** in Eclipse.
3. **Run**: Right-click `LoginTest.java` -> **Run As > TestNG Test**.

## 📊 Expected Output
Each test will refresh the browser and execute the login using a completely different set of XPaths:
* `XPath using ID Locator works!`
* `XPath using Name Locator works!`
* `XPath using ClassName Locator works!`

---
*Note: The ClassName strategy utilizes full attribute matching in XPath to handle multi-class elements that standard `By.className` cannot.*
