package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class DemoPgm {

	public static void main(String[] args) {
		
	//	ChromeDriver
	
		
		ChromeDriver driver=new ChromeDriver();//to open browser
		driver.get("https://www.google.com/");//to launch/load web application or url
		driver.manage().window().maximize();
	   // driver.close();
	    //driver.quit();
		

	}

}
