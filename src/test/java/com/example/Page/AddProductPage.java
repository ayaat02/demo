package com.example.Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddProductPage {
    WebDriver driver;

    By clickBtn1 = By.id("add-to-cart-sauce-labs-backpack");
    By clickBtn2 = By.id("add-to-cart-sauce-labs-bike-light");
    By chartP = By.cssSelector("[data-test='shopping-cart-link']");
    By panier = By.cssSelector("[data-test='shopping-cart-link']");
    By removeBtn1 = By.id("remove-sauce-labs-backpack");
    By removeBtn2 = By.id("remove-sauce-labs-bike-light");

   public AddProductPage(WebDriver driver){
        this.driver = driver;
   }

   // def les methodes 
   public void Btn1(){
        driver.findElement(clickBtn1).click();
   }
    
    public void Btn2(){
        driver.findElement(clickBtn2).click();
   }

   public String chartPanier(){
        return driver.findElement(chartP).getText();
   }

   public void PanierClick(){
        driver.findElement(panier).click();
   }

   public String Remove1(){
        return driver.findElement(removeBtn1).getText();
   }

   public String Remove2(){
        return driver.findElement(removeBtn2).getText();
   }
}
