package com.base;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public abstract class Base_class {
    public static WebDriver driver;
   // private static String anotherString;

    protected static WebDriver launchBrowser(String browserName){
   try {


       if(browserName.equalsIgnoreCase("chrome")){
        driver = new ChromeDriver();}

       else if(browserName.equalsIgnoreCase("firefox")){
           driver = new FirefoxDriver();}
       else if(browserName.equalsIgnoreCase("edge")){
           driver = new EdgeDriver();}
    } catch (Exception e) {
       Assert.fail("Error occurere=d");
   }

driver.manage().window().maximize();
   return driver;

}
protected static void launchUrl(String url){
        try{
            driver.get(url);
        } catch (Exception e) {
            Assert.fail("Excetion occured");
        }
}
    protected static void passInput(WebElement element, String value){
        try{
            element.sendKeys(value);
        } catch (Exception e) {
            Assert.fail("Exception occured");
        }
    }
    protected static void clickElement(WebElement element){
        try{
           element.click();

        } catch (Exception e) {
            Assert.fail("Exception occured");
        }
    }
    protected static void windowHanding(int num){
        try{
          ArrayList<String> allwindow =  new ArrayList<>(driver.getWindowHandles());
          driver.switchTo().window(allwindow.get(num));
        } catch (Exception e) {
            Assert.fail("Exception occured");
        }
    }
    protected static void browserTermination(){
        try{
            driver.quit();
        } catch (Exception e) {
            Assert.fail("Exception occured");
        }
    }
}
