package com.example.Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    //def des locators
    By username = By.id("user-name");
    By password = By.id("password");
    By loginButt = By.id("login-button");
    By errMsg = By.cssSelector("[data-test='error']");

    //def les methodes 
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void SaisirNom(String User){
        driver.findElement(username).sendKeys(User);
    }

    public void SaisirPass(String pass){
        
        driver.findElement(password).sendKeys(pass);
    }

    public void ClickLogin(){
        driver.findElement(loginButt).click();
    }

    public String msgErr(){
        return driver.findElement(errMsg).getText();
    }  
    
    public Boolean msgErreur(){
        return driver.findElement(errMsg).isDisplayed();
    } 

    public void LoginClick(String u, String p){
        SaisirNom(u);
        SaisirPass(p);
        ClickLogin();
    }
}
