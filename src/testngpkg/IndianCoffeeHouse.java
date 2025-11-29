package testngpkg;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class IndianCoffeeHouse {
ChromeDriver driver;
@BeforeTest
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://www.indiancoffeehouse.com/");
	driver.manage().window().maximize();}
@Test
public void IndianCoffee() {
	WebElement logo=driver.findElement(By.xpath("/html/body/section[1]/div/div/div/div/a/img"));
    boolean logopresent=logo.isDisplayed();
	if(logopresent) {
		System.out.println("Logo is Present");}
	else{
		System.out.println("Logo Not Present");}
	 driver.findElement(By.xpath("/html/body/section[1]/div/div/div/nav/ul/li[2]/a")).click();
	 
	 WebElement au=driver.findElement(By.xpath("/html/body/section[1]/div/div/div/nav/ul/li[2]/ul/li[1]/a"));
	 au.click();
	 
	 String expTitle="Indian coffee house";
	 String acttitle=driver.getTitle();
	 System.out.println(acttitle);
	 
	 if(expTitle.equalsIgnoreCase(acttitle)){
		 System.out.println("Pass");
	 }
	 else {
		 System.out.println("Fail");}
	 JavascriptExecutor js=(JavascriptExecutor)driver;
	 js.executeScript("window.scrollBy(0,550)","");
	 driver.findElement(By.xpath("/html/body/footer/div/div/div[2]/a[7]/li")).click();
	 driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[1]")).sendKeys("Nancy Treesa Linu");
	 driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[2]")).sendKeys("9605345988");
	 driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[3]")).sendKeys("nancy123@gmail.com");
	 driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/textarea")).sendKeys("abcdrfgtrtyiihgg");
	 driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/button")).click();
}
}
