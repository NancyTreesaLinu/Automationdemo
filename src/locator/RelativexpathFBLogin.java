package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativexpathFBLogin {
ChromeDriver driver;
   @Before
   public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	
}

   @Test
   public void RelativexpathFBlogin() {
	   driver.findElement(By.xpath("//input[@id='email']")).sendKeys("anjana@gmail.com");
	   driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("abc@12345");
	   driver.findElement(By.xpath("//button[@name='login']")).click();
   }
}
