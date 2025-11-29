package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTabpgm {
ChromeDriver driver;
@BeforeTest
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/popup.php");
	driver.manage().window().maximize();
}
@Test
public void newtabpgm() {
driver.switchTo().newWindow(WindowType.TAB);
driver.get("https://www.ebay.com/");
driver.switchTo().newWindow(WindowType.TAB);
driver.get("https://www.google.com/");
driver.switchTo().newWindow(WindowType.TAB);
driver.get("https://www.rediff.com/");

ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
driver.switchTo().window(li.get(3));
}
}
