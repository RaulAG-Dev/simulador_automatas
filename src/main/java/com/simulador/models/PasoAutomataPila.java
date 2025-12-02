package com.simulador.models;

import java.util.ArrayList;
import java.util.List;

public class PasoAutomataPila {
    public String estado;
    public String entradaRestante;
    public List<Character> pila;

    public PasoAutomataPila(String estado, String entradaRestante, List<Character> pila) {
        this.estado = estado;
        this.entradaRestante = entradaRestante;
        this.pila = new ArrayList<>(pila);
    }

    @Override
    public String toString() {
        return String.format("(%s, \"%s\", %s)", estado, entradaRestante, pila.toString());
    }
}
