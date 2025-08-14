package com.ninjaCRM;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateProductTest {

	public static void main(String[] args) throws IOException, InterruptedException {

		FileInputStream fis = new FileInputStream(
				"C:\\Users\\DELL\\eclipse-workspace\\ninja.RM\\src\\test\\resources\\NinjaCD.properties");

		// load()=>Load all the keys from prop file
		Properties pobj = new Properties();
		pobj.load(fis);

		System.setProperty("webdriver.edge.driver",
				"C:\\\\Users\\\\DELL\\\\Downloads\\\\edgedriver_win64 (1)\\\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();

//		String BROWSER = pobj.getProperty("bro");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("us_name");
		String PASSWORD = pobj.getProperty("us_pwd");

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get(URL);

		// Login
		WebElement un = driver.findElement(By.id("username"));
		un.click();
		un.sendKeys(USERNAME);
		Thread.sleep(2000);

		WebElement pw = driver.findElement(By.id("inputPassword"));
		pw.click();
		pw.sendKeys(PASSWORD);
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[@href='/products']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		Thread.sleep(2000);

		// Product Name

		FileInputStream fis1 = new FileInputStream(
				"C:\\Users\\DELL\\eclipse-workspace\\ninja.RM\\src\\test\\resources\\New Microsoft Excel NinjaData.xlsx");
        Workbook wb = WorkbookFactory.create(fis1);

		String nameofProduct = wb.getSheet("product").getRow(1).getCell(0).getStringCellValue();
		WebElement proname = driver.findElement(By.name("productName"));
		proname.sendKeys(nameofProduct);
		Thread.sleep(2000);

		// Category
		String category = wb.getSheet("product").getRow(1).getCell(1).getStringCellValue();
		Select cate = new Select(driver.findElement(By.name("productCategory")));
		cate.selectByVisibleText(category);
		Thread.sleep(2000);

		// Quantity
		String Quantity = wb.getSheet("product").getRow(1).getCell(2).getStringCellValue();
		WebElement quant = driver.findElement(By.name("quantity"));
		quant.click();
		quant.sendKeys(Quantity);
		Thread.sleep(2000);

		// Price

		String price = wb.getSheet("product").getRow(1).getCell(3).getStringCellValue();
		WebElement perunit = driver.findElement(By.name("price"));
		perunit.click();
		perunit.sendKeys(price);
		Thread.sleep(2000);

		// Vendor
		Select vendor = new Select(driver.findElement(By.name("vendorId")));
		vendor.selectByIndex(1);
		Thread.sleep(2000);

		// ADD Product

		driver.findElement(By.xpath("//button[text()='Add']")).click();
		Thread.sleep(3000);

	}

}
