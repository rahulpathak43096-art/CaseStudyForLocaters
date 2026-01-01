package com.LocatersForIdNameXpath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LocatersChromeBrowser {
	@Test
	public void LocatersChromeBrowser() throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\SeleniumCompleteProgramm\\CaseStudyForLocaters\\ChromeBrowserJars\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();

		driver.navigate().to("https://www.easycalculation.com/date-day/age-calculator.php");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println(allLinks.size());
		
		int Count=0;
		
		for(WebElement ele: allLinks) {
			if(Count == 10) {
				break;
			}
			System.out.println(ele.getText());
			System.out.println(ele.isDisplayed());
			System.out.println(ele.isEnabled());
			System.out.println(ele.getAttribute("href"));
			Count++;
		}
		
		List<WebElement> allImages = driver.findElements(By.tagName("img"));
		System.out.println("Total images on this page" + allLinks.size());
		
		int ans=0;
		for(WebElement ele: allImages) {
			if(ans==5) {
				break;
			}
			System.out.println("src" + ele.getAttribute("src"));
			ans++;
		}
		
		
		driver.findElement(By.id("i21")).sendKeys("7");
		driver.findElement(By.id("i22")).sendKeys("3");
		driver.findElement(By.id("i23")).sendKeys("2003");
//		driver.findElement(By.xpath("//input[@name='but']")).click();
		driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[3]/form/table/tbody/tr[10]/td/input[1]")).click();
		

//        String ageYears   = driver.findElement(By.xpath("//input[@id='r1']")).getAttribute("value");
//        String ageDays    = driver.findElement(By.xpath("//input[@id='r4']")).getAttribute("value");
//        String ageHours   = driver.findElement(By.xpath("//input[@id='r3']")).getAttribute("value");
//        String ageMinutes = driver.findElement(By.xpath("//input[@id='r2']")).getAttribute("value");
		String ageYears   = driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[3]/form/div/table/tbody/tr[1]/td[2]/input")).getAttribute("value");
        String ageDays    = driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[3]/form/div/table/tbody/tr[2]/td[2]/input")).getAttribute("value");
        String ageHours   = driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[3]/form/div/table/tbody/tr[3]/td[2]/input")).getAttribute("value");
        String ageMinutes = driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[3]/form/div/table/tbody/tr[4]/td[2]/input")).getAttribute("value");
        

        System.out.println("Your Age is: " + ageYears);
        System.out.println("Your Age in Days: " + ageDays);
        System.out.println("Your Age in Hours: " + ageHours);
        System.out.println("Your Age in Minutes: " + ageMinutes);
        
        driver.findElement(By.xpath("//input[@value='Reset']")).click();


	}

}
