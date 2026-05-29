package application;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class template {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://axiora-pulse-frontend-alb-qa-486397183.ap-south-1.elb.amazonaws.com/login");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='you@company.com']")).sendKeys("nikhitha.r@axioraglobalsolutions.com");
		driver.findElement(By.xpath("//input[@placeholder='••••••••']")).sendKeys("Atikin@28");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[normalize-space()='+ New Survey']")).click();
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
		 
		 //template button
		
		WebElement templateBtn = driver.findElement(
			    By.xpath("//button[contains(.,'Templates')]")
			);
	
			templateBtn.click();
			
			  //gallery
			WebElement galleryBtn = driver.findElement(
				    By.xpath("//button[contains(text(),'Gallery')]")
				);
	
				galleryBtn.click();
				
				//select all 
				WebElement allBtn = driver.findElement(
					    By.xpath("//button[contains(text(),'All')]")
					);
	
					allBtn.click();
					
					//select any 
					WebElement productBtn = driver.findElement(
						    By.xpath("//button[contains(text(),'Product')]")
						);
	
						productBtn.click();
						
					//use template
						WebElement templateBtn1 = driver.findElement(
							    By.xpath("//button[contains(.,'Use this template')]")
							);
	
							templateBtn1.click();
			//publish survey
							
							WebElement publishBtn = driver.findElement(
								    By.xpath("//button[.//span[contains(text(),'Publish')]]")
								);
	
								publishBtn.click();
	}

}
