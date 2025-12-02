package com.simulador.controllers;

import java.io.IOException;
import java.util.*;
import com.simulador.App;
import com.simulador.models.MaquinaTuring;
import com.simulador.models.Direccion;
import com.simulador.models.PasoMaquinaTuring;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class ControladorTuring {

    @FXML
    private TextField campoEstados;
    @FXML
    private TextField campoAlfabetoCinta;
    @FXML
    private TextField campoEstadoInicial;
    @FXML
    private TextField campoEstadosAceptacion;
    @FXML
    private TextArea areaTransiciones;
    @FXML
    private TextField campoCintaEntrada;
    @FXML
    private TextArea areaTraza;

    private MaquinaTuring mt;

    @FXML
    private void crearMT() {
        try {
            Set<String> estados = new HashSet<>(Arrays.asList(campoEstados.getText().split(",")));
            Set<Character> alfabetoCinta = new HashSet<>();
            for (char c : campoAlfabetoCinta.getText().toCharArray()) {
                alfabetoCinta.add(c);
            }
            alfabetoCinta.add('_');
            String estadoInicial = campoEstadoInicial.getText().trim();
            Set<String> estadosAceptacion = new HashSet<>(Arrays.asList(campoEstadosAceptacion.getText().split(",")));

            mt = new MaquinaTuring(estados, alfabetoCinta, estadoInicial, estadosAceptacion);

            String[] lineas = areaTransiciones.getText().split("\n");
            for (String linea : lineas) {
                String[] partes = linea.split(",");
                if (partes.length == 5) {
                    String origen = partes[0].trim();
                    Character lectura = partes[1].trim().charAt(0);
                    String destino = partes[2].trim();
                    Character escritura = partes[3].trim().charAt(0);
                    String dirStr = partes[4].trim().toUpperCase();
                    Direccion dir = Direccion.valueOf(dirStr);

                    mt.agregarTransicion(origen, lectura, destino, escritura, dir);
                }
            }

            Alert alerta = new Alert(AlertType.INFORMATION);
            alerta.setTitle("MT Creada");
            alerta.setHeaderText(null);
            alerta.setContentText("La Máquina de Turing ha sido creada exitosamente.");
            alerta.showAndWait();

        } catch (Exception e) {
            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("Error al crear la MT");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void ejecutarMT() {
        if (mt == null) {
            areaTraza.setText("Primero crea la MT.");
            return;
        }
        String entrada = campoCintaEntrada.getText();
        List<PasoMaquinaTuring> historial = mt.ejecutar(entrada);

        StringBuilder sb = new StringBuilder("Ejecución:\n");
        for (PasoMaquinaTuring paso : historial) {
            sb.append(paso.toString()).append("\n");
        }

        areaTraza.setText(sb.toString());
    }

    @FXML
    private void irAlMenuPrincipal() throws IOException {
        App.setRoot("primary");
    }
}
