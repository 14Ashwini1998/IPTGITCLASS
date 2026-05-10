package com.runner;

import com.base.Base_class;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TestRunner extends Base_class {
   public static void main(String[] args) {
       launchBrowser("firefox");
       launchUrl("https://www.google.com/");
       WebElement element = driver.findElement(By.name("q"));
       passInput(element,"Rose");
       //driver.findElement(By.name("q")).click();
       windowHanding(2);
       browserTermination();
    }

}

