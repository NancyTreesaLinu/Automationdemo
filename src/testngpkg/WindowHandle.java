package testngpkg;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandle {
ChromeDriver driver;
@BeforeTest
public void setUp()
{
	driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/popup.php");
	driver.manage().window().maximize();
	
}
@Test
public void windowHandle() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
	String parentWindow=driver.getWindowHandle();
	System.out.println("parent window title"+driver.getTitle());
	driver.findElement(By.xpath("/html/body/p[1]/a")).click();
	
	Set<String> allWindows=driver.getWindowHandles();
	for(String handle:allWindows) {
		if(!handle.equalsIgnoreCase(parentWindow))
		{
			driver.switchTo().window(handle);
			driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("nancytreesalinu@gmail.com");
			driver.close();
			
		}
	driver.switchTo().window(parentWindow);
	}
}
}
