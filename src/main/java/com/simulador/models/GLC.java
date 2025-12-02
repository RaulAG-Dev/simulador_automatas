package com.simulador.models;

import java.util.*;

public class GLC {
    private Map<String, List<String>> producciones;
    private String simboloInicial;

    public GLC(String simboloInicial) {
        this.simboloInicial = simboloInicial;
        this.producciones = new HashMap<>();
    }

    public void agregarProduccion(String noTerminal, String produccion) {
        if (!producciones.containsKey(noTerminal)) {
            producciones.put(noTerminal, new ArrayList<>());
        }
        producciones.get(noTerminal).add(produccion);
    }

    public List<String> obtenerDerivacion(String objetivo) {
        Queue<NodoGLC> cola = new LinkedList<>();
        cola.add(new NodoGLC(simboloInicial, Arrays.asList(simboloInicial)));

        Set<String> visitados = new HashSet<>();
        int maxProfundidad = 20;

        while (!cola.isEmpty()) {
            NodoGLC actual = cola.poll();
            String cadenaActual = actual.valor;

            if (cadenaActual.length() > objetivo.length() + 5)
                continue;
            if (actual.pasos.size() > maxProfundidad)
                continue;

            if (cadenaActual.equals(objetivo)) {
                return actual.pasos;
            }

            int primerIndiceNoTerminal = -1;
            for (int i = 0; i < cadenaActual.length(); i++) {
                if (Character.isUpperCase(cadenaActual.charAt(i))) {
                    primerIndiceNoTerminal = i;
                    break;
                }
            }

            if (primerIndiceNoTerminal != -1) {
                String noTerminal = String.valueOf(cadenaActual.charAt(primerIndiceNoTerminal));
                if (producciones.containsKey(noTerminal)) {
                    for (String ladoDerecho : producciones.get(noTerminal)) {
                        String reemplazo = ladoDerecho.equals("ε") ? "" : ladoDerecho;
                        String siguienteCadena = cadenaActual.substring(0, primerIndiceNoTerminal)
                                + reemplazo
                                + cadenaActual.substring(primerIndiceNoTerminal + 1);

                        if (!visitados.contains(siguienteCadena)) {
                            List<String> siguientesPasos = new ArrayList<>(actual.pasos);
                            siguientesPasos.add(siguienteCadena);
                            cola.add(new NodoGLC(siguienteCadena, siguientesPasos));
                            visitados.add(siguienteCadena);
                        }
                    }
                }
            }
        }
        return null;
    }

}
