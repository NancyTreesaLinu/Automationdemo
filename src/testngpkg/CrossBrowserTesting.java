package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
 WebDriver diver;
 
 @Parameters("browser")
 @BeforeTest
 public void setUp(String browser) {

	 if(browser.equalsIgnoreCase("chrome"))
	 {
		 diver=new ChromeDriver();
	 }
	 else if(browser.equalsIgnoreCase("edge"))
	 {
		 diver=new EdgeDriver();
	 }
	 else
	 {
		 diver=new FirefoxDriver();
	 }
 }
@Test
public void googleTest()
{
diver.get("https://www.google.com/");	
diver.findElement(By.name("q")).sendKeys("Books",Keys.ENTER);
}

}
