package com.example.PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class FinishPF {
    WebDriver driver;

    @FindBy(css="[data-test='complete-header']")
    private WebElement txt;


    public FinishPF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean textEx(){
        return txt.isDisplayed();
    }

}
