package com.simulador.models;

import java.util.*;

public class AutomataPila {
    private Set<String> estados;
    private Set<Character> alfabetoEntrada;
    private Set<Character> alfabetoPila;
    private String estadoInicial;
    private Character simboloInicialPila;
    private Set<String> estadosFinales;
    private Map<String, List<TransicionAutomataPila>> transiciones;

    public AutomataPila(Set<String> estados, Set<Character> alfabetoEntrada, Set<Character> alfabetoPila,
            String estadoInicial,
            Character simboloInicialPila, Set<String> estadosFinales) {
        this.estados = estados;
        this.alfabetoEntrada = alfabetoEntrada;
        this.alfabetoPila = alfabetoPila;
        this.estadoInicial = estadoInicial;
        this.simboloInicialPila = simboloInicialPila;
        this.estadosFinales = estadosFinales;
        this.transiciones = new HashMap<>();
    }

    public void agregarTransicion(String origen, Character entrada, Character pop, String destino,
            List<Character> push) {
        if (!transiciones.containsKey(origen)) {
            transiciones.put(origen, new ArrayList<>());
        }
        transiciones.get(origen).add(new TransicionAutomataPila(origen, entrada, pop, destino, push));
    }

    public List<PasoAutomataPila> evaluar(String entrada) {
        // DFS para encontrar camino de aceptación
        List<Character> pilaInicial = new ArrayList<>();
        if (simboloInicialPila != null)
            pilaInicial.add(simboloInicialPila);

        return resolver(estadoInicial, entrada, pilaInicial, new ArrayList<>(), new HashSet<>());
    }

    private List<PasoAutomataPila> resolver(String estadoActual, String entradaActual, List<Character> pilaActual,
            List<PasoAutomataPila> camino,
            Set<String> visitados) {
        camino.add(new PasoAutomataPila(estadoActual, entradaActual, pilaActual));

        // Verificar aceptación: entrada vacía y (estado final O pila vacía dependiendo
        // del criterio)
        // Usualmente estado final para esta tarea a menos que se especifique lo
        // contrario.
        if (entradaActual.isEmpty() && estadosFinales.contains(estadoActual)) {
            return camino;
        }

        // Prevenir bucles infinitos en transiciones epsilon
        String hashEstado = estadoActual + "|" + entradaActual.length() + "|" + pilaActual.toString();
        if (visitados.contains(hashEstado)) {
            camino.remove(camino.size() - 1);
            return null;
        }
        visitados.add(hashEstado);

        if (transiciones.containsKey(estadoActual)) {
            for (TransicionAutomataPila t : transiciones.get(estadoActual)) {
                // Verificar coincidencia de entrada
                String siguienteEntrada = entradaActual;
                if (t.simboloEntrada != null) {
                    if (entradaActual.isEmpty() || entradaActual.charAt(0) != t.simboloEntrada) {
                        continue;
                    }
                    siguienteEntrada = entradaActual.substring(1);
                }

                // Verificar pop de pila
                List<Character> siguientePila = new ArrayList<>(pilaActual);
                if (t.simboloPop != null) {
                    if (siguientePila.isEmpty() || !siguientePila.get(siguientePila.size() - 1).equals(t.simboloPop)) {
                        continue;
                    }
                    siguientePila.remove(siguientePila.size() - 1);
                }

                // Push nuevos símbolos (en orden inverso para que el primer char esté en el
                // tope)
                for (int i = t.simbolosPush.size() - 1; i >= 0; i--) {
                    siguientePila.add(t.simbolosPush.get(i));
                }

                List<PasoAutomataPila> resultado = resolver(t.estadoDestino, siguienteEntrada, siguientePila, camino,
                        visitados);
                if (resultado != null)
                    return resultado;
            }
        }

        camino.remove(camino.size() - 1);
        visitados.remove(hashEstado);
        return null;
    }
}
