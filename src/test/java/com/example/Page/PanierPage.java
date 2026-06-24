package com.example.Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PanierPage {
    WebDriver driver;

    By btnRem = By.id("remove-sauce-labs-backpack");
    By contBtn = By.id("continue-shopping");
    By OutBtn = By.id("checkout");
    
    public PanierPage(WebDriver driver){
        this.driver = driver;
   } 

   public void RemoveBtn(){
        driver.findElement(btnRem).click();
   }

   public void ContinuBtn(){
        driver.findElement(contBtn).click();
   }

   public void CheckOut(){
        driver.findElement(OutBtn).click();
   }
}
