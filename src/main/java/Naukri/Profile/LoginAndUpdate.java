package Naukri.Profile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utill.ScreenshotUtil;

import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginAndUpdate {
    public static void main(String[] args) {
        // Credentials read from environment variables (set by Jenkins)
//        String user = System.getenv("NAUKRI_USER");
//        String pass = System.getenv("NAUKRI_PASS");
//
//        if (user == null || pass == null) {
//            System.err.println("Missing NAUKRI_USER or NAUKRI_PASS env variables");
//            System.exit(1);
//        }

        // path to chromedriver if required (if not on PATH)
        // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--headless=new"); // headless mode
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        //options.addArguments("--window-size=1920,1080");
 
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        try {
            driver.get("https://www.naukri.com/nlogin/login"); // or correct login URL

            // --- LOGIN ---
            // Replace selectors with actual ones found via Inspect
            WebElement emailInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='input-field col s12']//input[@id='usernameField']"))); // placeholder
            emailInput.clear();
            emailInput.sendKeys("preetirajauria15@gmail.com");

            WebElement passInput = driver.findElement(By.xpath("//div[@class='input-field password-wrapper col s12']//input[@id='passwordField']")); // placeholder
            passInput.clear();
            passInput.sendKeys("Rahul@96");

            WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login']"));
            loginBtn.click();

            // wait until logged in - check for some known element visible after login
            wait.until(ExpectedConditions.urlContains("/home")); 

            // --- NAVIGATE TO PROFILE EDIT PAGE ---
            //driver.get("https://www.naukri.com/mnjuser/profile");
            WebElement profileBtn = 
                    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='view-profile-wrapper']//a[contains(@href,'profile')]")));
            profileBtn.click();
            
          WebElement editBtn = 
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='s12']//em[@class='icon edit ']")));
            editBtn.click();
          
            // Example: update the "current location" field
            WebElement locationField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='suggest locationSuggCont']//input[@id='locationSugg']")));
            locationField.clear();
            locationField.sendKeys("Gur"); // example update - change per your need
            
            //suggesion loc
            By suggestion = By.xpath("//ul[@class='Sdrop']//li//div[@class='Sbtn' and contains(text(),'')]");

            wait.until(ExpectedConditions.visibilityOfElementLocated(suggestion));
            
            WebElement suggLoc = driver.findElement(By.xpath("(//ul[@class='Sdrop']//li//div[@class='Sbtn' and contains(text(),'')])[1]"));
            suggLoc.click();
            
         // WAIT till area enabled
            WebElement areaInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@id='locality-droope']//input[@id='locality-droopeFor']")
                )
            );
            
            areaInput.sendKeys("Sector 12");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='ul_locality-droope']//li//a//b[contains(text(),'Sector 12')]")
            )).click();
          //div[@class='sugCont  slideDown']//ul[@class='Sdrop']//li)[1]

            // Save/Update button
            WebElement saveBtn = driver.findElement(By.xpath("//div[@class='action s12']//button[@id='saveBasicDetailsBtn']"));
            saveBtn.click();

            // confirm save
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='mod-date']//span[contains(text(),'updated')]")));

            System.out.println("Profile updated successfully");
            
            
            //Logout
            WebElement profileClick = driver.findElement(By.xpath("//div[contains(@class,'nI-gNb-drawer__icon')]"));
            profileClick.click();
            
            WebElement logOut= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='nI-gNb-list-item']//a[contains(text(),'Log')]")));
            logOut.click();
            
            System.out.println("Profile Logout successfully");

            
        } catch (Exception e) {
            System.err.println("Automation failed: " + e.getMessage());
            
            ScreenshotUtil.takeScreenshot(driver, "Automation_Failure");
            
            e.printStackTrace();

            
        } finally {
            driver.quit();
        }
    }
}
