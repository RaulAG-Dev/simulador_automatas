package com.simulador.models;

import java.util.List;

public class NodoGLC {
    public String valor;
    public List<String> pasos;

    public NodoGLC(String valor, List<String> pasos) {
        this.valor = valor;
        this.pasos = pasos;
    }
}
