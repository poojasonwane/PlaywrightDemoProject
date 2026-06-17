package demo;

import java.util.Arrays;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LoginTests 
{
	Playwright play ;
	Browser browser;
	BrowserContext context;
	Page page;
	
	@BeforeTest
	public void setup()
	{
		 play = Playwright.create();
		
		 browser = play.chromium().launch
		(new BrowserType.LaunchOptions().setHeadless(false).
		setArgs(Arrays.asList("--start-maximized")));
		
		//separate session 
		 context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));

		page = context.newPage();
	}
	
	@Test
	public void loginTest()
	{
		page.navigate("https://automationexercise.com/login");
		
		page.fill("input[name='email']","sonwanepooja888@gmail.com");
		page.fill("input[name='password']","Pooja@123");
		page.locator("//button[text()=\"Login\"]").click();
	}
	
	
	@AfterTest
	public void close()
	{
		browser.close();
		play.close();
		
	}

}
