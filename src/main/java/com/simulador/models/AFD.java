package com.simulador.models;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AFD {
    private Set<String> estados;
    private Set<Character> alfabeto;
    private String estadoInicial;
    private Set<String> estadosFinales;
    private Map<String, Map<Character, String>> transiciones;

    public AFD(Set<String> estados, Set<Character> alfabeto, String estadoInicial, Set<String> estadosFinales) {
        this.estados = estados;
        this.alfabeto = alfabeto;
        this.estadoInicial = estadoInicial;
        this.estadosFinales = estadosFinales;
        this.transiciones = new HashMap<>();
    }

    public void agregarTransicion(String origen, Character simbolo, String destino) {
        if (!estados.contains(origen) || !estados.contains(destino)) {
            throw new IllegalArgumentException("Los estados deben existir en el conjunto de estados.");
        }
        if (!alfabeto.contains(simbolo)) {
            throw new IllegalArgumentException("El símbolo debe existir en el alfabeto.");
        }
        if (!transiciones.containsKey(origen)) {
            transiciones.put(origen, new HashMap<>());
        }
        transiciones.get(origen).put(simbolo, destino);
    }

    public boolean evaluar(String entrada) {
        String estadoActual = estadoInicial;
        for (char simbolo : entrada.toCharArray()) {
            if (!alfabeto.contains(simbolo)) {
                return false;
            }
            if (!transiciones.containsKey(estadoActual) || !transiciones.get(estadoActual).containsKey(simbolo)) {
                return false;
            }
            estadoActual = transiciones.get(estadoActual).get(simbolo);
        }
        return estadosFinales.contains(estadoActual);
    }
}
