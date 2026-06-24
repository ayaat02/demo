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
import com.example.Page.PanierPage;

public class PanierPomTest {
    WebDriver driver;
    AddProductPage ap;
    LoginPage lg;
    PanierPage pp;

     @BeforeEach
    public void setup(){
        driver = new FirefoxDriver();
        lg = new LoginPage(driver);
        ap = new AddProductPage(driver);
        pp = new PanierPage(driver);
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
    @Tag("Panier")
    public void Panier(){
        ap.Btn1();
        assertEquals("Remove", ap.Remove1());
        ap.PanierClick();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
        pp.RemoveBtn();
        pp.ContinuBtn();
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        ap.Btn2();
        String charText = ap.chartPanier();
        assertEquals("1", charText);
        ap.PanierClick();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
        pp.CheckOut();
        assertEquals("https://www.saucedemo.com/checkout-step-one.html", driver.getCurrentUrl());

    }
}
