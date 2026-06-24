package com.example.PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PanierPF {
     WebDriver driver;

    @FindBy(id="remove-sauce-labs-backpack")
    private WebElement btnRem;

    @FindBy(id="continue-shopping")
    private WebElement contBtn;

    @FindBy(id="checkout")
    private WebElement OutBtn;

    @FindBy(css="[data-test='inventory-item-price']")
    private WebElement price;

    public PanierPF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);

   } 

   public void RemoveBtn(){
        btnRem.click();
   }

   public void ContinuBtn(){
        contBtn.click();
   }

   public void CheckOut(){
        OutBtn.click();
   }

   public String Price(){
        return price.getText();
   }
}
