import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App_Login 
{
    public static void main (String[] args)
    {
        System.setProperty("webdriver.chrome.driver", 
        "C:\\Users\\Admin\\eclipse-workspace\\Java Practice\\Chromedriver.exe");
        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
                
        driver.get("https://supportdevcr.esopdirect.com/Login.aspx");
        
        driver.findElement(By.id("txtUserId")).click();
        driver.findElements(By.id("txtUserId")).clear();
        driver.findElement(By.id("txtUserId")).sendKeys("KewalV");
        
        driver.findElement(By.id("txtPassword")).click();
        driver.findElement(By.id("txtPassword")).clear();
        driver.findElement(By.id("txtPassword")).sendKeys("esop1234");
        
        driver.findElement(By.id("txtCompanyId")).click();
        driver.findElement(By.id("txtCompanyId")).clear();
        driver.findElement(By.id("txtCompanyId")).sendKeys("ABFRL");
        
        driver.findElement(By.id("login_btn")).click();  
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        
        //driver.findElement(By.linkText("System")).click();
        driver.findElement(By.xpath(" /html/body/form/table/tbody/tr[3]/td[1]/div/div/div/div/div[33]/a")).click();
       
        driver.findElement(By.linkText("Logout")).click();
                             
        //driver.quit();
    }
}
