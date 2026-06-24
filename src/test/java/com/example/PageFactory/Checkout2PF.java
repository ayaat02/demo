package com.example.PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Checkout2PF {
    WebDriver driver;

    @FindBy(id="item_4_title_link")
    private WebElement prd;

    @FindBy(css="[data-test='inventory-item-price']")
    private WebElement prix;

    @FindBy(id="finish")
    private WebElement btnFin;

    public Checkout2PF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean produitEx(){
        return prd.isDisplayed();
    }

    public String Prix(){
        return prix.getText();
    }

    public void BtnFinish(){
        btnFin.click();
    }
}
