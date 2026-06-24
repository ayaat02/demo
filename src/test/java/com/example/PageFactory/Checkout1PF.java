package com.example.PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout1PF {
    WebDriver driver;

    @FindBy(id="first-name")
    private WebElement fName;

    @FindBy(id="last-name")
    private WebElement lName;

    @FindBy(id="postal-code")
    private WebElement codeP;

    @FindBy(css="[data-test='continue']")
    private WebElement btnCon;

    public Checkout1PF(WebDriver driver){
        this.driver = driver;   
        PageFactory.initElements(driver, this);

    }

    public void SaisirfName(String p){
        fName.sendKeys(p);
    }

    public void SaisirlName(String n){
        lName.sendKeys(n);
    }

    public void SaisirCode(String c){
        codeP.sendKeys(c);
    }

    public void ClickBtnCon(){
        btnCon.click();
    }

}
