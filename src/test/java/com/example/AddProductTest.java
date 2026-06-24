package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AddProductTest {
    WebDriver driver;

    @BeforeEach
    public void setup(){
        driver = new FirefoxDriver();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @AfterEach
    public void TearDown(){
        if(driver!= null){//designe que le navigateur est ouvert 
            driver.quit(); //pour fermer le navigateur automatiquement 
            driver=null; //il devient null apres la fermeture 
        }
    } 

    @Test
    @Tag("testAdd")
    public void AddProduit(){
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        assertEquals("Remove", driver.findElement(By.id("remove-sauce-labs-backpack")).getText());
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        assertEquals("Remove", driver.findElement(By.id("remove-sauce-labs-bike-light")).getText());
        String chartText = driver.findElement(By.cssSelector("[data-test='shopping-cart-link']")).getText();
        assertEquals("2", chartText);
        driver.findElement(By.cssSelector("[data-test='shopping-cart-link']")).click();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());

    }
}
