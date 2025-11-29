package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemo {
@BeforeTest
public void setUp() 
{
	System.out.println("Browser Opening");
}
@BeforeMethod
public void urlLoading() 
{
	System.out.println("Open Url");
}
@Test(priority = 2, invocationCount = 3)
public void test1()
{
	System.out.println("Test 1");
}
@Test(priority = 1, enabled = true)
public void test2()
{
	System.out.println("Test2");
}
@Test(priority= 4, groups = "smoke")
public void test3() 
{
	System.out.println("Test3");
}
@Test(priority = 3, dependsOnMethods = "test1")
public void test4()
{
	System.out.println("Test4");
}
@Test(groups = {"smoke","sanity"})
public void test5()
{
	System.out.println("Test5");
}
@Test
public void test6()
{
	System.out.println("test6");
}
@AfterMethod
public void aftermethod()
{
	System.out.println("Closing URL");
}
@AfterTest
public void end()
{
	System.out.println("Closing Browser");
}

}
