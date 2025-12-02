package com.simulador.controllers;

import java.io.IOException;
import java.util.List;
import com.simulador.App;
import com.simulador.models.GLC;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class ControladorGLC {

    @FXML
    private TextField campoSimboloInicial;
    @FXML
    private TextArea areaProducciones;
    @FXML
    private TextField campoCadenaPrueba;
    @FXML
    private TextArea areaDerivacion;

    private GLC glc;

    @FXML
    private void crearGLC() {
        try {
            String simboloInicial = campoSimboloInicial.getText().trim();
            if (simboloInicial.isEmpty()) {
                throw new IllegalArgumentException("El símbolo inicial no puede estar vacío.");
            }

            glc = new GLC(simboloInicial);

            String[] lineasProduccion = areaProducciones.getText().split("\n");
            for (String linea : lineasProduccion) {
                String[] partes = linea.split("->");
                if (partes.length == 2) {
                    String noTerminal = partes[0].trim();
                    String[] ladosDerechos = partes[1].split("\\|");
                    for (String ladoDerecho : ladosDerechos) {
                        glc.agregarProduccion(noTerminal, ladoDerecho.trim());
                    }
                }
            }

            Alert alerta = new Alert(AlertType.INFORMATION);
            alerta.setTitle("GLC Creada");
            alerta.setHeaderText(null);
            alerta.setContentText("La Gramática Libre de Contexto ha sido creada exitosamente.");
            alerta.showAndWait();

        } catch (Exception e) {
            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("Error al crear la GLC");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void probarCadena() {
        if (glc == null) {
            areaDerivacion.setText("Primero crea la GLC.");
            return;
        }
        String objetivo = campoCadenaPrueba.getText();
        List<String> pasos = glc.obtenerDerivacion(objetivo);

        if (pasos != null) {
            StringBuilder sb = new StringBuilder("Derivación encontrada:\n");
            for (String paso : pasos) {
                sb.append(paso).append("\n");
            }
            areaDerivacion.setText(sb.toString());
        } else {
            areaDerivacion.setText("La cadena no puede ser derivada (o excede el límite de profundidad).");
        }
    }

    @FXML
    private void irAlMenuPrincipal() throws IOException {
        App.setRoot("primary");
    }
}
