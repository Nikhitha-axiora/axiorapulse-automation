package application;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class automation {
	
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

//	// Enter survey text through AI generator
	WebElement textarea = wait.until(
	    ExpectedConditions.visibilityOfElementLocated(By.tagName("textarea"))
	);

	textarea.sendKeys("cafe with music band");

	
	WebElement btn = driver.findElement(
		    By.xpath("//button[contains(.,'Generate Title')]")
		);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click();", btn);
		
		//Q3 manually
		
	WebElement surveyTitle = driver.findElement(
		    By.xpath("//input[@placeholder='e.g. Q3 Customer Satisfaction Study']")
		);

		surveyTitle.sendKeys("Customer Feedback Survey");
//		
//		
//		
//	WebElement descriptionBox = driver.findElement(
//			    By.xpath("//textarea[@placeholder=\"What's this research about?\"]")
//			);
//
//			descriptionBox.sendKeys("This survey is about customer satisfaction and feedback.");
//			
//	WebElement landingScreenBox = driver.findElement(
//				    By.xpath("//textarea[@placeholder='Shown on the landing screen before Q1']")
//				);
//
//				landingScreenBox.sendKeys("Welcome to our survey. Your feedback helps us improve.");	
//			
//			
//	WebElement thankYouBox = driver.findElement(
//					    By.xpath("//textarea[@placeholder='Shown after submission']")
//					);
//
//					thankYouBox.clear();
//					thankYouBox.sendKeys("Thank you for participating in our survey!");
//			
//			
//	WebElement dateTimeField = driver.findElement(
//						    By.xpath("//input[@type='datetime-local']")
//						);
//
//						dateTimeField.clear();
//						dateTimeField.sendKeys("2026-06-19T06:17");	
//			
//			
//			
//	WebElement questionsTab = driver.findElement(
//							    By.xpath("//button[contains(@class,'sc-tab-btn') and contains(.,'Questions')]")
//							);
//
//							questionsTab.click();
//							
//	WebElement questionField = driver.findElement(
//								    By.xpath("//input[contains(@placeholder,'Type your question')]")
//								);
//
//								questionField.sendKeys("What is your feedback about our service?");
//								
//	WebElement helperTextField = driver.findElement(
//									    By.xpath("//input[contains(@placeholder,'Description or helper text')]")
//									);
//
//									helperTextField.sendKeys("Please provide your honest feedback.");
//							
//	WebElement shortTextBtn = driver.findElement(
//								    By.xpath("//button[.//span[text()='Short Text']]")
//								);
//
//								shortTextBtn.click();
//								
//	WebElement toggleSwitch = driver.findElement(
//									    By.xpath("//div[contains(@style,'width: 38px') and contains(@style,'height: 22px')]")
//									);
//
//									toggleSwitch.click();
//			
//			
//									WebElement addQuestionBtn = driver.findElement(
//										    By.xpath("//button[contains(.,'Add Question')]")
//										);
//
//										addQuestionBtn.click();		
//										WebElement questionField1 = driver.findElement(
//											    By.xpath("//input[contains(@placeholder,'Type your question')]")
//											);
//
//											questionField1.sendKeys("What is your feedback about our service?");
//											
//											WebElement helperTextField1 = driver.findElement(
//												    By.xpath("//input[contains(@placeholder,'Description or helper text')]")
//												);
//
//												helperTextField1.sendKeys("Please provide your honest feedback.");
//										
//										
//										WebElement longTextBtn = driver.findElement(
//											    By.xpath("//button[.//span[text()='Short Text']]")
//											);
//
//											longTextBtn.click();
//											
//											WebElement toggleSwitch1 = driver.findElement(
//												    By.xpath("//div[contains(@style,'width: 38px') and contains(@style,'height: 22px')]")
//												);
//
//												toggleSwitch1.click();		
//												
//												WebElement addQuestionBtn1 = driver.findElement(
//													    By.xpath("//button[contains(.,'Add Question')]")
//													);
//
//													addQuestionBtn1.click();	
//													WebElement questionField2 = driver.findElement(
//														    By.xpath("//input[contains(@placeholder,'Type your question')]")
//														);
//
//														questionField2.sendKeys("What is your feedback about our service?");
//														
//														WebElement helperTextField2 = driver.findElement(
//															    By.xpath("//input[contains(@placeholder,'Description or helper text')]")
//															);
//
//															helperTextField2.sendKeys("Please provide your honest feedback.");
//													
//									
//												WebElement singleChoiceBtn = driver.findElement(
//													    By.xpath("//button[contains(.,'Single Choice')]")
//													);
//
//													singleChoiceBtn.click();
//													
//													WebElement addOptionBtn = driver.findElement(
//														    By.xpath("//button[contains(.,'Add option')]")
//														);
//
//														addOptionBtn.click();
//														
//														WebElement option1Field = driver.findElement(
//															    By.xpath("//input[@placeholder='Option 1']")
//															);
//
//															option1Field.sendKeys("Excellent");	
//														
//									
//														WebElement addQuestionBtn2 = driver.findElement(
//															    By.xpath("//button[contains(.,'Add Question')]")
//															);
//
//															addQuestionBtn2.click();
//															
//															WebElement multipleChoiceBtn = driver.findElement(
//																    By.xpath("//button[contains(.,'Multiple Choice')]")
//																);
//
//																multipleChoiceBtn.click();	
//									
//									
//																WebElement addOptionBtn1 = driver.findElement(
//																	    By.xpath("//button[contains(.,'Add option')]")
//																	);
//
//																	addOptionBtn1.click();
//			
//																	
//																	WebElement option1Field1 = driver.findElement(
//																		    By.xpath("//input[@placeholder='Option 1']")
//																		);
//
//																		option1Field1.sendKeys("Excellent");	
//																	
//																		WebElement addOptionBtn2 = driver.findElement(
//																			    By.xpath("//button[contains(.,'Add option')]")
//																			);
//
//																			addOptionBtn2.click();
//					
//																		WebElement option1Field2 = driver.findElement(
//																			    By.xpath("//input[@placeholder='Option 2']")
//																			);
//
//																			option1Field2.sendKeys("Bad");	
//																			WebElement addQuestionBtn3 = driver.findElement(
//																				    By.xpath("//button[contains(.,'Add Question')]")
//																				);
//
//																				addQuestionBtn3.click();
//																	
//																				
//																				WebElement starRatingBtn = driver.findElement(
//																					    By.xpath("//button[contains(.,'Star Rating')]")
//																					);
//
//																					starRatingBtn.click();
//																					
//																					WebElement addQuestionBtn4 = driver.findElement(
//																						    By.xpath("//button[contains(.,'Add Question')]")
//																						);
//
//																						addQuestionBtn4.click();
//																			
//															
//																					WebElement scaleBtn = driver.findElement(
//																						    By.xpath("//button[contains(.,'Scale (1–10)')]")
//																						);
//
//																						scaleBtn.click();
																		
//		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		WebElement btn1 = wait1.until(
//		    ExpectedConditions.elementToBeClickable(
//		        By.xpath("//button[normalize-space()='Publish Survey']")
//		    )
//		);
//
//		btn1.click();
 
	 
	 
	 //template button
	
//	WebElement templateBtn = driver.findElement(
//		    By.xpath("//button[contains(.,'Templates')]")
//		);
//
//		templateBtn.click();
//		
//		  //gallery
//		WebElement galleryBtn = driver.findElement(
//			    By.xpath("//button[contains(text(),'Gallery')]")
//			);
//
//			galleryBtn.click();
//			
//			//select all 
//			WebElement allBtn = driver.findElement(
//				    By.xpath("//button[contains(text(),'All')]")
//				);
//
//				allBtn.click();
//				
//				//select any 
//				WebElement productBtn = driver.findElement(
//					    By.xpath("//button[contains(text(),'Product')]")
//					);
//
//					productBtn.click();
//					
//				//use template
//					WebElement templateBtn1 = driver.findElement(
//						    By.xpath("//button[contains(.,'Use this template')]")
//						);
//
//						templateBtn1.click();
		//publish survey
						
//						WebElement publishBtn = driver.findElement(
//							    By.xpath("//button[.//span[contains(text(),'Publish')]]")
//							);
//
//							publishBtn.click();
		
		WebElement publishSurveyBtn = driver.findElement(
			    By.xpath("//button[contains(.,'Publish Survey')]")
			);

		publishSurveyBtn.click();
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].click();",  publishSurveyBtn );
	 }
	 
	 
	 
	} 


