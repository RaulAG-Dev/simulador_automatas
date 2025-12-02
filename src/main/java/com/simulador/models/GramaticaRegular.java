package com.simulador.models;

import java.util.*;

public class GramaticaRegular {
    private Map<String, List<String>> producciones;
    private String simboloInicial;

    public GramaticaRegular(String simboloInicial) {
        this.simboloInicial = simboloInicial;
        this.producciones = new HashMap<>();
    }

    public void agregarProduccion(String noTerminal, String produccion) {
        producciones.computeIfAbsent(noTerminal, k -> new ArrayList<>()).add(produccion);
    }

    public boolean evaluar(String entrada) {

        Set<String> estadosActuales = new HashSet<>();
        estadosActuales.add(simboloInicial);

        for (int i = 0; i < entrada.length(); i++) {
            char simbolo = entrada.charAt(i);
            Set<String> siguientesEstados = new HashSet<>();

            for (String estado : estadosActuales) {
                if (producciones.containsKey(estado)) {
                    for (String prod : producciones.get(estado)) {
                        if (prod.length() > 0 && prod.charAt(0) == simbolo) {
                            if (prod.length() == 1) {
                                siguientesEstados.add("ESTADO_ACEPTACION_FINAL");
                            } else if (prod.length() == 2) {
                                siguientesEstados.add(String.valueOf(prod.charAt(1)));
                            }
                        }
                    }
                }
            }
            estadosActuales = siguientesEstados;
            if (estadosActuales.isEmpty())
                return false;
        }

        return estadosActuales.contains("ESTADO_ACEPTACION_FINAL");
    }
}
