package testngpkg;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;




public class AssertPg {
ChromeDriver driver;
@BeforeTest
public void setUp() {
	driver=new ChromeDriver ();
	driver.get("https://www.ebay.com/");
	driver.manage().window().maximize();
}
@Test
public void titleVerification() {

	String expTitle="Electronics, Cars, Fashion, Collectibles & More | eBay";
	String actualTitle=driver.getTitle();
	System.out.println(actualTitle);
	Assert.assertEquals(expTitle,actualTitle);

}
@Test
public void logoVerification() {
	boolean logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]")).isDisplayed();
Assert.assertTrue(logo);
}
}
