package com.simulador.controllers;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;
import com.simulador.App;
import com.simulador.models.AutomataPila;
import com.simulador.models.PasoAutomataPila; // Changed PDA to AutomataPila

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class ControladorAP { // Changed PdaController to ControladorAP

    @FXML
    private TextField campoEstados; // Changed statesField to campoEstados
    @FXML
    private TextField campoAlfabetoEntrada; // Changed inputAlphabetField to campoAlfabetoEntrada
    @FXML
    private TextField campoAlfabetoPila; // Changed stackAlphabetField to campoAlfabetoPila
    @FXML
    private TextField campoEstadoInicial; // Changed initialStateField to campoEstadoInicial
    @FXML
    private TextField campoSimboloInicialPila; // Changed initialStackSymbolField to campoSimboloInicialPila
    @FXML
    private TextField campoEstadosFinales; // Changed finalStatesField to campoEstadosFinales
    @FXML
    private TextArea areaTransiciones; // Changed transitionsArea to areaTransiciones
    @FXML
    private TextField campoCadenaPrueba; // Changed testStringField to campoCadenaPrueba
    @FXML
    private TextArea areaTraza; // Changed traceArea to areaTraza

    private AutomataPila ap; // Changed PDA pda to AutomataPila ap

    @FXML
    private void crearAP() { // Changed createPDA to crearAP
        try {
            Set<String> estados = new HashSet<>(Arrays.asList(campoEstados.getText().split(","))); // Changed states to
                                                                                                   // estados,
                                                                                                   // statesField to
                                                                                                   // campoEstados
            Set<Character> alfabetoEntrada = campoAlfabetoEntrada.getText().chars().mapToObj(c -> (char) c) // Changed
                                                                                                            // inputAlphabet
                                                                                                            // to
                                                                                                            // alfabetoEntrada,
                                                                                                            // inputAlphabetField
                                                                                                            // to
                                                                                                            // campoAlfabetoEntrada
                    .collect(Collectors.toSet());
            Set<Character> alfabetoPila = campoAlfabetoPila.getText().chars().mapToObj(c -> (char) c) // Changed
                                                                                                      // stackAlphabet
                                                                                                      // to
                                                                                                      // alfabetoPila,
                                                                                                      // stackAlphabetField
                                                                                                      // to
                                                                                                      // campoAlfabetoPila
                    .collect(Collectors.toSet());
            String estadoInicial = campoEstadoInicial.getText().trim(); // Changed initialState to estadoInicial,
                                                                        // initialStateField to campoEstadoInicial
            Character simboloInicialPila = campoSimboloInicialPila.getText().isEmpty() ? null // Changed
                                                                                              // initialStackSymbol to
                                                                                              // simboloInicialPila,
                                                                                              // initialStackSymbolField
                                                                                              // to
                                                                                              // campoSimboloInicialPila
                    : campoSimboloInicialPila.getText().charAt(0);
            Set<String> estadosFinales = new HashSet<>(Arrays.asList(campoEstadosFinales.getText().split(","))); // Changed
                                                                                                                 // finalStates
                                                                                                                 // to
                                                                                                                 // estadosFinales,
                                                                                                                 // finalStatesField
                                                                                                                 // to
                                                                                                                 // campoEstadosFinales

            ap = new AutomataPila(estados, alfabetoEntrada, alfabetoPila, estadoInicial, simboloInicialPila,
                    estadosFinales); // Changed pda = new PDA to ap = new AutomataPila

            String[] lineasTransicion = areaTransiciones.getText().split("\n"); // Changed lines to lineasTransicion,
                                                                                // transitionsArea to areaTransiciones
            for (String linea : lineasTransicion) { // Changed line to linea
                String[] partes = linea.split(",");
                if (partes.length == 5) { // Changed parts.length >= 4 to parts.length == 5
                    String origen = partes[0].trim(); // Changed from to origen
                    Character entrada = partes[1].trim().equals("e") ? null : partes[1].trim().charAt(0); // Changed
                                                                                                          // input to
                                                                                                          // entrada
                    Character pop = partes[2].trim().equals("e") ? null : partes[2].trim().charAt(0);
                    String destino = partes[3].trim(); // Changed to to destino
                    String pushStr = partes[4].trim(); // Added pushStr
                    List<Character> push = new ArrayList<>();
                    if (!pushStr.equals("e")) { // Changed condition for push
                        for (char c : pushStr.toCharArray()) {
                            push.add(c);
                        }
                    }
                    ap.agregarTransicion(origen, entrada, pop, destino, push); // Changed pda.addTransition to
                                                                               // ap.agregarTransicion
                }
            }

            Alert alerta = new Alert(AlertType.INFORMATION); // Changed alert to alerta
            alerta.setTitle("AP Creado"); // Changed "PDA Creado" to "AP Creado"
            alerta.setHeaderText(null);
            alerta.setContentText("El autómata de pila ha sido creado exitosamente.");
            alerta.showAndWait();

        } catch (Exception e) {
            Alert alerta = new Alert(AlertType.ERROR); // Changed alert to alerta
            alerta.setTitle("Error");
            alerta.setHeaderText("Error al crear el AP"); // Changed "Error al crear el PDA" to "Error al crear el AP"
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void probarCadena() {
        if (ap == null) {
            areaTraza.setText("Primero crea el AP.");
            return;
        }
        String entrada = campoCadenaPrueba.getText();
        List<PasoAutomataPila> historial = ap.evaluar(entrada);

        if (historial != null) {
            StringBuilder sb = new StringBuilder("Cadena ACEPTADA. Traza:\n");
            for (PasoAutomataPila paso : historial) {
                sb.append(paso.toString()).append("\n");
            }
            areaTraza.setText(sb.toString());
            areaTraza.setStyle("-fx-text-fill: green;");
        } else {
            areaTraza.setText("Cadena RECHAZADA.");
            areaTraza.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void irAlMenuPrincipal() throws IOException { // Changed switchToPrimary to irAlMenuPrincipal
        App.setRoot("primary");
    }
}
