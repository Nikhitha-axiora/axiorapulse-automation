package application;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class survey_page {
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
		driver.findElement(By.xpath("//a[normalize-space()='Surveys']")).click();
		
//		
//		//search button
//		WebElement commandPaletteBtn = driver.findElement(
//			    By.xpath("//button[@title='Command palette (⌘K)']")
//			);
//
//			commandPaletteBtn.click();
//			
//			WebElement searchField = driver.findElement(
//				    By.xpath("//input[contains(@placeholder,'Search surveys')]")
//				);
//
//		searchField.sendKeys("Customer Survey");
				
//		WebElement analyticsOption = driver.findElement(
//	   By.xpath("//span[text()='Go to Analytics']"));
//
//	analyticsOption.click();
//	
//	WebElement goToTeamBtn = driver.findElement(
//		    By.xpath("//button[contains(.,'Go to Team')]")
//		);
//
//		goToTeamBtn.click();
		
		
		
		//notification
		
//		WebElement bellButton = driver.findElement(
//			    By.xpath("//button[@aria-label='Notifications']//*[name()='svg']")
//			);
//
//			bellButton.click();
		
//		WebElement searchBox = driver.findElement(
//			    By.xpath("//input[@placeholder='Search surveys…']")
//			);
//
//			searchBox.sendKeys("Product feedback");	
		
			WebElement allButton = driver.findElement(
				    By.xpath("//button[normalize-space()='All']")
				);

				allButton.click();	
		
		
		
		
}}