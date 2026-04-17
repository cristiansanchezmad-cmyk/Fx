package org.example.fx;


public class Contador {
    private int contar;

    public Contador(){
        contar=0;
    }

    public void contar(){
        ++contar;
    }

    public void resetear(){
        contar=0;
    }

    public int getContar(){
        return contar;
    }
}