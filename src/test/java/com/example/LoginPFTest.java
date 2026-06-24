package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.example.PageFactory.LoginPF;

public class LoginPFTest {
    WebDriver driver;
    LoginPF lp;

    @BeforeEach
    public void setup(){
        //initialiser le webdriver pour traduire la code ecrit en java vers le navigateur
        //Webdriver c comme le page dans playwright
        driver = new FirefoxDriver();
        lp = new LoginPF(driver);
        driver.get("https://www.saucedemo.com/");
    }

    @AfterEach
    public void TearDown(){
        if(driver!= null){//designe que le navigateur est ouvert 
            driver.quit(); //pour fermer le navigateur automatiquement 
            driver=null; //il devient null apres la fermeture 
        }
    }


    @Test
    @Tag("valide")
    public void LoginValid(){

        lp.SaisirUser("standard_user");
        lp.SaisirPassword("secret_sauce");
        lp.ClickLogin();
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());

    }

    @Test
    @Tag("Invalide")
    public void LoginInva(){

        lp.SaisirUser("standard_ur");
        lp.SaisirPassword("secret_sauce");
        lp.ClickLogin();
        assertTrue(lp.Err());
        String msgErr = lp.Errmsg();
        assertEquals("Epic sadface: Username and password do not match any user in this service", msgErr);
    }
    
}
