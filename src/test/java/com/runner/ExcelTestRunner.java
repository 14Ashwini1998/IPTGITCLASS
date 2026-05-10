package com.runner;

import com.utility.ReadExcelData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExcelTestRunner {
    //datadriven

    public static void main(String[] args)  {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com");

        String rowval1 = ReadExcelData.readParticularData(3,0);
        driver.findElement(By.name("email")).sendKeys(rowval1);

        String colval1 = ReadExcelData.readParticularData(3,1);
        driver.findElement(By.name("pass")).sendKeys(colval1);


    }
}
