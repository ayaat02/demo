package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class AppTest {

    @Test
    @Tag("smoke")//tags pour cibler un test
    public void shouldInsertTrue(){
        int x = 10, y = 8;

        OppArithmetique oa = new OppArithmetique(x, y);
        if(x>=0 && y>=0){
            if(x-y >= 0){
                assertEquals(2, oa.soustractionPositife());
            }else{
                assertEquals(0, oa.soustractionPositife());
            }
        }else{
            assertThrows(RuntimeException.class, ()->oa.soustractionPositife());
        }
    }
    
    @ParameterizedTest //on l'utilise dans le cas ou le test utilise des jeux de données 
    @CsvFileSource(resources = "./resource/jdd.csv", numLinesToSkip = 1) //importer les jeux de données et an=ignorer la 1er ligne
    @Tags({@Tag("smoke"),@Tag("regression")})

    public void jddTest(int x, int y, String resultat){
        OppArithmetique oa = new OppArithmetique(x, y);
        if(x>=0 && y>=0){
            assertEquals(Integer.parseInt(resultat), oa.soustractionPositife());
        }else{
            assertThrows(RuntimeException.class, ()->oa.soustractionPositife());
        }
    }
}
