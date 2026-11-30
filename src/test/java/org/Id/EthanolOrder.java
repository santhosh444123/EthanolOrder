package org.Id;

import java.time.Duration;

import javax.swing.JOptionPane;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;




public class EthanolOrder   {

	WebDriver driver;
@Test(priority = 0) 

public void pd() throws InterruptedException   {

	System.setProperty("webdriver.chrome.driver","D:\\E_Drive\\Eclipse Workspace\\EthanolOrder\\driver\\chromedriver.exe");
      
 
	  ChromeOptions options =new ChromeOptions();
		
	  options.addArguments("--incognito");
		
	  options.addArguments("--remote-allow-origins=*");
	try {
	 
	   driver= new ChromeDriver(options);
      
	   driver.get("https://wmsqa21.upexciseonline.co/");
	      
	   driver.manage().window().maximize();

	   Thread.sleep(1000); 
	   
	   driver.findElement(By.xpath("//*[@formcontrolname='mail']")).sendKeys("santhosh_id");
       
	   driver.findElement(By.xpath("//*[@placeholder='Password']")).sendKeys("Test@123");
	    
	   Thread.sleep(1000);
	   
	   String captcha = JOptionPane.showInputDialog("Enter Captcha");
	   
	   WebElement captchafield =driver.findElement(By.xpath("//*[@formcontrolname='captchatext']"));
	  
	   captchafield.sendKeys(captcha);       
	
	  
}  catch (Exception e) { System.out.println("Error: " + e.getMessage());
   

}}
  
@Test(priority = 1) 

public void loginButton () throws InterruptedException {
	 
	    	       
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'btn btn-block')]")));


 button.click();
 
 


 
}
     
	 
}
 
 


