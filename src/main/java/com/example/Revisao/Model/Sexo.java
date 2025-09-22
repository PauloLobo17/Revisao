package com.example.Revisao.Model;

public enum Sexo {
    MASCULINO ("Masculino"),
    FEMININO ("Feminino");

    private String Texto;

    Sexo(String texto) {
        Texto = texto;
    }

    public String getTexto() {
        return Texto;
    }
}
