package com.simulador.models;

import java.util.*;

public class MaquinaTuring {
    private Set<String> estados;
    private Set<Character> alfabetoCinta;
    private String estadoInicial;
    private Set<String> estadosAceptacion;
    private Map<String, Map<Character, TransicionMaquinaTuring>> transiciones;
    private char simboloBlanco = '_';

    public MaquinaTuring(Set<String> estados, Set<Character> alfabetoCinta, String estadoInicial,
            Set<String> estadosAceptacion) {
        this.estados = estados;
        this.alfabetoCinta = alfabetoCinta;
        this.estadoInicial = estadoInicial;
        this.estadosAceptacion = estadosAceptacion;
        this.transiciones = new HashMap<>();
    }

    public void agregarTransicion(String origen, Character lectura, String destino, Character escritura,
            Direccion dir) {
        if (!transiciones.containsKey(origen)) {
            transiciones.put(origen, new HashMap<>());
        }
        transiciones.get(origen).put(lectura, new TransicionMaquinaTuring(destino, escritura, dir));
    }

    public List<PasoMaquinaTuring> ejecutar(String entrada) {
        List<PasoMaquinaTuring> historial = new ArrayList<>();
        StringBuilder cinta = new StringBuilder(entrada);
        if (cinta.length() == 0)
            cinta.append(simboloBlanco);

        String estadoActual = estadoInicial;
        int cabezal = 0;
        int pasos = 0;
        int maxPasos = 1000;

        while (pasos < maxPasos) {
            if (cabezal < 0) {
                cinta.insert(0, simboloBlanco);
                cabezal = 0;
            } else if (cabezal >= cinta.length()) {
                cinta.append(simboloBlanco);
            }

            historial.add(new PasoMaquinaTuring(estadoActual, cinta.toString(), cabezal));

            if (estadosAceptacion.contains(estadoActual)) {
                return historial;
            }

            char simboloLeido = cinta.charAt(cabezal);
            if (!transiciones.containsKey(estadoActual) || !transiciones.get(estadoActual).containsKey(simboloLeido)) {
                return historial;
            }

            TransicionMaquinaTuring t = transiciones.get(estadoActual).get(simboloLeido);
            cinta.setCharAt(cabezal, t.simboloEscritura);
            estadoActual = t.estadoDestino;

            if (t.direccionMovimiento == Direccion.L)
                cabezal--;
            else if (t.direccionMovimiento == Direccion.R)
                cabezal++;

            pasos++;
        }

        historial.add(new PasoMaquinaTuring("TIEMPO_AGOTADO", cinta.toString(), cabezal));
        return historial;
    }
}
