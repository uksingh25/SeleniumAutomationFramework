package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicScript1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
		driver.get("https://admin-demo.nopcommerce.com/login");
		String title= driver.getTitle();
		System.out.println("Title of Page:" +title);
		//driver.close();
		//driver.quit();
		
		driver.findElement( By.id("Email")).clear();
		driver.findElement( By.id("Email")).sendKeys("admin@yourstore.com");
		driver.findElement(By.id("Password")).sendKeys("admin");
		driver.findElement(By.xpath("/html/body/div[6]/div/div/div/div/div[2]/div[1]/div/form/div[3]/button")).click();

	}
}
