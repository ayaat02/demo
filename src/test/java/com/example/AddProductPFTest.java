package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import com.example.PageFactory.LoginPF;
import com.example.PageFactory.ProduitPF;

public class AddProductPFTest {
    WebDriver driver;
    LoginPF lp;
    ProduitPF ppf;

    @BeforeEach
    public void setup(){
        driver = new FirefoxDriver();
        lp = new LoginPF(driver);
        ppf = new ProduitPF(driver);
        driver.get("https://www.saucedemo.com/");
        lp.SaisirClick("standard_user","secret_sauce");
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
        ppf.Btn1();
        assertEquals("Remove", ppf.Remove1());
        String chartText = ppf.chartPanier();
        assertEquals("1", chartText);
        ppf.PanierClick();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());

    }
}
