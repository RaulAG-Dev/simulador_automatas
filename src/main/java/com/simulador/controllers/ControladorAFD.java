package com.simulador.controllers;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import com.simulador.App;
import com.simulador.models.AFD;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class ControladorAFD {

    @FXML
    private TextField campoEstados;
    @FXML
    private TextField campoAlfabeto;
    @FXML
    private TextField campoEstadoInicial;
    @FXML
    private TextField campoEstadosFinales;
    @FXML
    private TextArea areaTransiciones;
    @FXML
    private TextField campoCadenaPrueba;
    @FXML
    private TextField campoResultado;

    private AFD afd;

    @FXML
    private void crearAFD() {
        try {
            Set<String> estados = new HashSet<>(Arrays.asList(campoEstados.getText().split(",")));
            Set<Character> alfabeto = campoAlfabeto.getText().chars().mapToObj(c -> (char) c)
                    .collect(Collectors.toSet());
            String estadoInicial = campoEstadoInicial.getText().trim();
            Set<String> estadosFinales = new HashSet<>(Arrays.asList(campoEstadosFinales.getText().split(",")));

            afd = new AFD(estados, alfabeto, estadoInicial, estadosFinales);

            String[] lineasTransicion = areaTransiciones.getText().split("\n");
            for (String linea : lineasTransicion) {
                String[] partes = linea.split(",");
                if (partes.length == 3) {
                    afd.agregarTransicion(partes[0].trim(), partes[1].trim().charAt(0), partes[2].trim());
                }
            }

            Alert alerta = new Alert(AlertType.INFORMATION);
            alerta.setTitle("AFD Creado");
            alerta.setHeaderText(null);
            alerta.setContentText("El autómata ha sido creado exitosamente.");
            alerta.showAndWait();

        } catch (Exception e) {
            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("Error al crear el AFD");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void probarCadena() {
        if (afd == null) {
            campoResultado.setText("Primero crea el AFD.");
            return;
        }
        String entrada = campoCadenaPrueba.getText();
        boolean aceptada = afd.evaluar(entrada);
        campoResultado.setText(aceptada ? "Aceptada" : "Rechazada");
        campoResultado.setStyle("-fx-text-fill: " + (aceptada ? "green" : "red") + ";");
    }

    @FXML
    private void irAlMenuPrincipal() throws IOException {
        App.setRoot("primary");
    }
}
