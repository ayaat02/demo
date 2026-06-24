package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.example.PageFactory.Checkout1PF;
import com.example.PageFactory.Checkout2PF;
import com.example.PageFactory.FinishPF;
import com.example.PageFactory.LoginPF;
import com.example.PageFactory.PanierPF;
import com.example.PageFactory.ProduitPF;

public class CheckoutPFTest {
    WebDriver driver;
    ProduitPF ppf;
    LoginPF lp;
    PanierPF pp;
    Checkout1PF c1;
    Checkout2PF c2;
    FinishPF fn;

     @BeforeEach
    public void setup(){
        driver = new FirefoxDriver();
        lp = new LoginPF(driver);
        ppf = new ProduitPF(driver);
        pp = new PanierPF(driver);
        c1 = new Checkout1PF(driver);
        c2 = new Checkout2PF(driver);
        fn = new FinishPF(driver);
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
    @Tag("Panier")
    public void Panier(){
        ppf.Btn1();
        assertEquals("Remove", ppf.Remove1());
        ppf.PanierClick();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
        pp.RemoveBtn();
        pp.ContinuBtn();
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        ppf.Btn2();
        String charText = ppf.chartPanier();
        assertEquals("1", charText);
        ppf.PanierClick();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
        pp.CheckOut();
        assertEquals("https://www.saucedemo.com/checkout-step-one.html", driver.getCurrentUrl());
        c1.SaisirfName("aya");
        c1.SaisirlName("chahdi");
        c1.SaisirCode("94200");
        c1.ClickBtnCon();
        assertEquals("https://www.saucedemo.com/checkout-step-two.html", driver.getCurrentUrl());
        //assertEquals(c2.Prix(),"$9.99");
        assertEquals(c2.Prix(), pp.Price());
        c2.BtnFinish();
        assertEquals("https://www.saucedemo.com/checkout-complete.html", driver.getCurrentUrl());
        assertTrue(fn.textEx());

    }
}
