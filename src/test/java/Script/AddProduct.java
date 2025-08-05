package Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddProduct {

	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
		//LOGIN
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		//open product tab
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement product = driver.findElement(By.linkText("Products"));
		Actions a = new Actions(driver);
		a.moveToElement(product).click().perform();
		//add product
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys("samsungS12 FE5G");
		WebElement category = driver.findElement(By.name("productCategory"));
		Select s = new Select(category);
		s.selectByVisibleText("Electronics");
		driver.findElement(By.name("quantity")).clear();
		driver.findElement(By.name("quantity")).sendKeys("1");
		driver.findElement(By.name("price")).clear();
		driver.findElement(By.name("price")).sendKeys("35000");
		WebElement vendor = driver.findElement(By.name("vendorId"));
		Select s1= new Select(vendor);
		s1.selectByVisibleText("Vendor_68300 - (Electronics)");
		//button
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		WebElement Toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(Toastmsg));
		String str = Toastmsg.getText();
		if(str.contains("samsungS12 FE5G"))
		{
			System.out.println("product created");
		}
		else
		{
			System.out.println("product not created");
		}
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
		//LOGOUT
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		 Actions a1= new Actions(driver);
		 a1.moveToElement(icon).perform();
		 WebElement logout = driver.findElement(By.xpath("//div[@class='dropdown-item logout']"));
		 a1.moveToElement(logout).click().perform();
		 driver.quit();

	}

}
