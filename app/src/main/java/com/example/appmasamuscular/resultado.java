package com.example.appmasamuscular;

public class resultado {
    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public resultado(String resultado) {
        this.resultado = resultado;
    }

    public String resultado;

    @Override
    public String toString(){
        return "resultado: "+resultado;
    }
}
