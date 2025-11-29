package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsRediffMailCreateAcc {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}

	@Test
	public void RediffCreateAccount() {
	driver.findElement(By.xpath("//*[contains(@name,'name')]")).sendKeys("Nancy Treesa Linu");
	driver.findElement(By.xpath("//*[contains(@id,'login')]")).sendKeys("nancytreesalinu@gmail.com");
	driver.findElement(By.xpath("//*[contains(@name,'passwd')]")).sendKeys("nancy@2003");
	driver.findElement(By.xpath("//*[contains(@name,'confirm_passwd')]")).sendKeys("nancy@2003");
	driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]")).click();
	
}
}