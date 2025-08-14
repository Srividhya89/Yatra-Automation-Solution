package com.yatra.automation;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraAutomationScript {

	public static void main(String[] args) throws InterruptedException {
		
		//disable the notification pop-up
		EdgeOptions edgeOptions=new EdgeOptions();
		edgeOptions.addArguments("--disable-notifications");
		
	
		System.setProperty("webdriver.edge.driver", "C:\\Drivers\\edgedriver_win64\\msedgedriver.exe");
		WebDriver wd=new EdgeDriver(edgeOptions);
		WebDriverWait wait=new WebDriverWait(wd, Duration.ofSeconds(20));
		
		
		wd.get("https://www.yatra.com");
		wd.manage().window().maximize();
		
	
		closePopUp(wait);
		
		clickOnDepartureDate(wait);
		
		WebElement currentMonthWebElement= selectTheMonthFromCalendar(wait, 0);//current Month
		WebElement NextMonthWebElement= selectTheMonthFromCalendar(wait, 1);//Next Month
		
		
		Thread.sleep(3000);
		
		String lowestPriceForCurrentMonth=getMeLowestPrice(currentMonthWebElement);
		String lowestPriceForNextMonth=getMeLowestPrice(NextMonthWebElement);
		
		System.out.println(lowestPriceForCurrentMonth);
		System.out.println(lowestPriceForNextMonth);
		
		compareTwoMonthsPrices(lowestPriceForCurrentMonth,lowestPriceForNextMonth);	
		}

	private static void clickOnDepartureDate(WebDriverWait wait) {
		By departureDateButtonLocator=By.xpath("//div[@aria-label=\"Departure Date inputbox\" and @role=\"button\"]");
		
		WebElement departureDateButton = wait.
				until(ExpectedConditions.elementToBeClickable(departureDateButtonLocator));
		
		departureDateButton.click();
	}

	private static void closePopUp(WebDriverWait wait) {
		By popUpLocator = By.xpath("//div[contains(@class,\"style_popup\")][1]");
		try {
		WebElement popUpElement=wait.until(ExpectedConditions.visibilityOfElementLocated(popUpLocator));
		WebElement crossButton=popUpElement.findElement(By.xpath(".//img[@alt=\"cross\"]"));
		crossButton.click();
		
		}
		catch(TimeoutException e) {
			System.out.println("Pop up not shown the Screen");
			
		}
	}

	private static String getMeLowestPrice(WebElement monthWebElement) {
		By priceLocator=By.xpath(".//span[contains(@class,\"custom-day-content\")]");
		List<WebElement> AugustPriceList=monthWebElement.findElements(priceLocator);
		
		int lowestPrice=Integer.MAX_VALUE;
		WebElement priceElement=null;
		
		for (WebElement price:AugustPriceList) {
			
			
			String priceString=price.getText();
			if(priceString.length()>0) {
			priceString=priceString.replace("₹", "").replace(",", "");
			
			
		
			int priceInt=Integer.parseInt(priceString);
			if(priceInt<lowestPrice) {
				lowestPrice=priceInt;
				priceElement=price;
			}
			}
			
		}
			
			WebElement dateElement=priceElement.findElement(By.xpath(".//../.."));
			String result = dateElement.getAttribute("aria-label")+"---Price is Rs"+lowestPrice;
			return result;
	}
		
		public static WebElement selectTheMonthFromCalendar(WebDriverWait wait, int index) {
			By CalendarMonthLocator = By.xpath("//div[@class=\"react-datepicker__month-container\"]");
			List <WebElement> CalendarMonthsList= wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(CalendarMonthLocator));		
			System.out.println(CalendarMonthsList.size());
			WebElement monthCalendarWebElement = CalendarMonthsList.get(index); 
			return monthCalendarWebElement;
		}
		

public static void compareTwoMonthsPrices(String currentMonthPrice, String nextMonthPrice) {
	
	int currentMonthRSIndex=currentMonthPrice.indexOf("Rs");
	int NextMonthRSIndex=nextMonthPrice.indexOf("Rs");
	
	
	String currentPrice=currentMonthPrice.substring(currentMonthRSIndex+2);
	String nextPrice=nextMonthPrice.substring(NextMonthRSIndex+2);
	
	int current = Integer.parseInt(currentPrice);
	int next = Integer.parseInt(nextPrice);
	
	if (current <next) {
		System.out.println("The lowest price for the two months is" + current);
	}
	else if (current==next) {
		System.out.println("Price is same for both months! Choose whatever you prefer!");
	}
		else {
			System.out.println("The lowest price for the two months is" + next);
		}
	
	}
	
}
		
	

	



