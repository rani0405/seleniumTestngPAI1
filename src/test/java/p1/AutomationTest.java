package p1;

import java.io.File;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AutomationTest {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://Devcon2025");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void registrationPage() {
		driver.get("https://Devcon2025");
		String exceptedTitle="Devcon2025";
		String actualTitle=driver.getTitle();
		Assert.assertTrue(actualTitle.contains(exceptedTitle),
				"Title is correct");
		System.out.println(" title is wrong");
		try {
			WebElement promoPopup=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("")));
			WebElement closeBtn=promoPopup.findElement(By.className(""));
			closeBtn.click();
			System.out.println("promotional popup closed");
		}catch(Exception e) {
			System.out.println("NO promotiona; popup appered");
		}
		
	//form
		WebElement radiobtn=driver.findElement(By.id("Dietary Preference"));
		radiobtn.click();
		Assert.assertTrue(radiobtn.isSelected());
		System.out.println("Dietary Preference");
		
		WebElement checkBox=driver.findElement(By.id("Aera"));
		checkBox.click();
		Assert.assertTrue(checkBox.isSelected());
		System.out.println("Area of Interest selected");
		
		//handling element
		
		WebElement workShopTrack=driver.findElement(By.id("WorkShopTrack"));
		Select trackdropDown=new Select(workShopTrack);
		trackdropDown.selectByVisibleText("Data Science");
		System.out.println("Selected workshop track:Data Science");
		
		WebElement workshopdropdown=wait.until(ExpectedConditions.elementToBeClickable(By.id("Specificworkshop")));
		
		Select workShopss=new Select(workshopdropdown);
		workShopss.selectByIndex(1);
		System.out.println(" selected specific workshop option");
		
		
		WebElement calender=driver.findElement(By.className(".ui-datepacker"));
		calender.click();
		
		WebElement today=driver.findElement(By.className(".todaydate"));
		today.click();
//		WebElement seletectDate1=calender.getAttribute("value");
		
		WebElement logbtn=driver.findElement(By.id("logo"));
		logbtn.click();
		System.out.println("clicked on logo");
		
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("promoframe"));
		System.out.println("switch to iframe");
		
		driver.switchTo().defaultContent();
		System.out.println("switched back to main page");
		
		WebElement agreeCheckBox=driver.findElement(By.id("agreeTerms"));
		if(!agreeCheckBox.isSelected()) {
			agreeCheckBox.click();
		}
		Assert.assertTrue(agreeCheckBox.isSelected(),"Agree checkbox not selected");
		System.out.println("I Agree is selected");
		
		//submission
		
		WebElement registerBtn=driver.findElement(By.id("registrationButton"));
		registerBtn.click();
		System.out.println("click the Complete Registration button");
		
		Alert successAlert=wait.until(ExpectedConditions.alertIsPresent());
		String alertText=successAlert.getText();
		String exceptedMsg="REGISTRATION SUCCESSFULL";
		Assert.assertTrue(alertText.contains(exceptedMsg),"excepted msg not found!");
		System.out.println("success msg");
		
		successAlert.accept();
		System.out.println("Success alert accept");
		
		wait.until(ExpectedConditions.titleContains("Confirmation"));
		
		File design=new File("designatedFolder.png");
//		design.getParentFile().mkdir();
//		File.copy(screenshot.toPath())
	}

	@AfterTest
	public void teardown() {
		driver.quit();
	}
	
}
