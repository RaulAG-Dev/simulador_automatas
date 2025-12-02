package com.simulador.controllers;

import java.io.IOException;
import com.simulador.App;
import com.simulador.models.GramaticaRegular;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class ControladorGramatica {

    @FXML
    private TextField campoSimboloInicial;
    @FXML
    private TextArea areaProducciones;
    @FXML
    private TextField campoCadenaPrueba;
    @FXML
    private TextField campoResultado;

    private GramaticaRegular gramatica;

    @FXML
    private void crearGramatica() {
        try {
            String simboloInicial = campoSimboloInicial.getText().trim();
            if (simboloInicial.isEmpty())
                throw new IllegalArgumentException("El símbolo inicial no puede estar vacío.");

            gramatica = new GramaticaRegular(simboloInicial);

            String[] lineasProduccion = areaProducciones.getText().split("\n");
            for (String linea : lineasProduccion) {
                String[] partes = linea.split("->");
                if (partes.length == 2) {
                    String noTerminal = partes[0].trim();
                    String[] ladosDerechos = partes[1].split("\\|");
                    for (String ladoDerecho : ladosDerechos) {
                        gramatica.agregarProduccion(noTerminal, ladoDerecho.trim());
                    }
                }
            }

            Alert alerta = new Alert(AlertType.INFORMATION);
            alerta.setTitle("Gramática Creada");
            alerta.setHeaderText(null);
            alerta.setContentText("La gramática regular ha sido creada exitosamente.");
            alerta.showAndWait();

        } catch (Exception e) {
            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("Error al crear la gramática");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void probarCadena() {
        if (gramatica == null) {
            campoResultado.setText("Primero crea la gramática.");
            return;
        }
        String entrada = campoCadenaPrueba.getText();
        boolean aceptada = gramatica.evaluar(entrada);
        campoResultado.setText(aceptada ? "Aceptada" : "Rechazada");
        campoResultado.setStyle("-fx-text-fill: " + (aceptada ? "green" : "red") + ";");
    }

    @FXML
    private void irAlMenuPrincipal() throws IOException {
        App.setRoot("primary");
    }
}
