package com.simulador.models;

import java.util.List;

public class TransicionAutomataPila {
    public String estadoOrigen;
    public Character simboloEntrada;
    public Character simboloPop;
    public String estadoDestino;
    public List<Character> simbolosPush;

    public TransicionAutomataPila(String estadoOrigen, Character simboloEntrada, Character simboloPop,
            String estadoDestino,
            List<Character> simbolosPush) {
        this.estadoOrigen = estadoOrigen;
        this.simboloEntrada = simboloEntrada;
        this.simboloPop = simboloPop;
        this.estadoDestino = estadoDestino;
        this.simbolosPush = simbolosPush;
    }
}
