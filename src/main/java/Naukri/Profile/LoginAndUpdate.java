package Naukri.Profile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginAndUpdate {
    public static void main(String[] args) {
        // Credentials read from environment variables (set by Jenkins)
        String user = System.getenv("NAUKRI_USER");
        String pass = System.getenv("NAUKRI_PASS");

        if (user == null || pass == null) {
            System.err.println("Missing NAUKRI_USER or NAUKRI_PASS env variables");
            System.exit(1);
        }

        // path to chromedriver if required (if not on PATH)
        // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // headless mode
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        try {
            driver.get("https://www.naukri.com/nlogin/login"); // or correct login URL

            // --- LOGIN ---
            // Replace selectors with actual ones found via Inspect
            WebElement emailInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("usernameField"))); // placeholder
            emailInput.clear();
            emailInput.sendKeys(user);

            WebElement passInput = driver.findElement(By.id("passwordField")); // placeholder
            passInput.clear();
            passInput.sendKeys(pass);

            WebElement loginBtn = driver.findElement(By.xpath("//button[contains(.,'Login')]")); // placeholder
            loginBtn.click();

            // wait until logged in - check for some known element visible after login
            wait.until(ExpectedConditions.urlContains("/home")); // or other condition

            // --- NAVIGATE TO PROFILE EDIT PAGE ---
            driver.get("https://www.naukri.com/mnjuser/profile"); // placeholder: actual profile/edit URL

            // Example: update the "current location" field
            WebElement locationField = wait.until(ExpectedConditions.elementToBeClickable(By.id("location"))); // placeholder
            locationField.clear();
            locationField.sendKeys("Bengaluru"); // example update - change per your need

            // Save/Update button
            WebElement saveBtn = driver.findElement(By.xpath("//button[contains(.,'Save')]")); // placeholder
            saveBtn.click();

            // confirm save
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Profile updated')]"))); // placeholder

            System.out.println("Profile updated successfully");
        } catch (Exception e) {
            System.err.println("Automation failed: " + e.getMessage());
            e.printStackTrace();
            // optionally take screenshot
        } finally {
            driver.quit();
        }
    }
}
