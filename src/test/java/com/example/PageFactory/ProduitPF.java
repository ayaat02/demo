package com.example.PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProduitPF {
    WebDriver driver;

    //locators
    @FindBy(id="add-to-cart-sauce-labs-backpack") 
    private WebElement clickBtn1;

    @FindBy(id="add-to-cart-sauce-labs-bike-light") 
    private WebElement clickBtn2;

    @FindBy(css="[data-test='shopping-cart-link']") 
    private WebElement chartP;

    @FindBy(css="[data-test='shopping-cart-link']")
    private WebElement panier;

    @FindBy(id="remove-sauce-labs-backpack")
    private WebElement removeBtn1;

    @FindBy(id="remove-sauce-labs-bike-light")
    private WebElement removeBtn2;

    public ProduitPF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // def les methodes 
   public void Btn1(){
        clickBtn1.click();
   }
    
    public void Btn2(){
        clickBtn2.click();
   }

   public String chartPanier(){
        return chartP.getText();
   }

   public void PanierClick(){
        panier.click();
   }

   public String Remove1(){
        return removeBtn1.getText();
   }

   public String Remove2(){
        return removeBtn2.getText();
   } 

}
