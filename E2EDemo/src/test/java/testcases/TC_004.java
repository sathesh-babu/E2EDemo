 package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC_004 {
	
	@Test
	public void testCase1() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D:\\driver\\chromedriver_V145.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");
		driver.manage().window().maximize();
		driver.wait(2000);
		String txt= driver.findElement(By.xpath("//button[text()='Customer Login']")).getText();
		System.out.println(txt);
		driver.quit();
	}

}
