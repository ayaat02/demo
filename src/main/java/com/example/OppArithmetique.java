package com.example;

public class OppArithmetique {
    int a, b;
    public OppArithmetique(int a, int b){
        this.a =a;
        this.b = b;
    }

    public int soustractionPositife(){
        if(a>0 && b>=0){
            if(a<b) return 0;
            else return a-b;
        }
        else {
            throw new RuntimeException();
        }
    }
}
