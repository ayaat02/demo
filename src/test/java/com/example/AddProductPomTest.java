package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.example.Page.AddProductPage;
import com.example.Page.LoginPage;

public class AddProductPomTest {
    WebDriver driver;
    LoginPage lg;
    AddProductPage ap;

    @BeforeEach
    public void setup(){
        driver = new FirefoxDriver();
        lg = new LoginPage(driver);
        ap = new AddProductPage(driver);
        driver.get("https://www.saucedemo.com/");
        lg.LoginClick("standard_user","secret_sauce");
    }

    @AfterEach
    public void TearDown(){
        if(driver!= null){//designe que le navigateur est ouvert 
            driver.quit(); //pour fermer le navigateur automatiquement 
            driver=null; //il devient null apres la fermeture 
        }
    } 

    @Test
    @Tag("AddProd")
    public void AddProduit(){
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        ap.Btn1();
        assertEquals("Remove", ap.Remove1());
        String chartText = ap.chartPanier();
        assertEquals("1", chartText);
        ap.PanierClick();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());

    }
}
