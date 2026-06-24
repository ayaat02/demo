package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.example.Page.LoginPage;

public class LoginPagePom {
    WebDriver driver;
    LoginPage lg;

    @BeforeEach
    public void setup(){
        //initialiser le webdriver pour traduire la code ecrit en java vers le navigateur
        //Webdriver c comme le page dans playwright
        driver = new ChromeDriver();
        lg = new LoginPage(driver);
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

        lg.SaisirNom("standard_user");
        lg.SaisirPass("secret_sauce");
        lg.ClickLogin();
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());

    }

    @Test
    @Tag("Invalide")
    public void LoginInva(){

        lg.SaisirNom("standard_nice");
        lg.SaisirPass("secret_sauce");
        lg.ClickLogin();
        assertTrue(lg.msgErreur());
        String msgErr = lg.msgErr();
        assertEquals("Epic sadface: Username and password do not match any user in this service", msgErr);
    }
    
}
