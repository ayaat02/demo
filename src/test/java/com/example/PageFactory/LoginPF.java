package com.example.PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPF {
    WebDriver driver;

    //def locator 
    @FindBy(id="user-name")
    private WebElement username;

    @FindBy(id="password")
    private WebElement password;

    @FindBy(id="login-button")
    private WebElement loginClick;

    @FindBy(css="[data-test='error']")
    private WebElement msgErr;

    public LoginPF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void SaisirUser(String u){
        username.sendKeys(u);
    }

    public void SaisirPassword(String p){
        password.sendKeys(p);
    }

    public void ClickLogin(){
        loginClick.click();
    }

    public String Errmsg(){
        return msgErr.getText();
    }

    public boolean Err(){
        return msgErr.isDisplayed();
    }

    public void SaisirClick(String u, String p){
        SaisirUser(u);
        SaisirPassword(p);
        ClickLogin();
    }

}
