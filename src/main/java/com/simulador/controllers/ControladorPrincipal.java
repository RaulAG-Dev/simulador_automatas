package com.simulador.controllers;

import java.io.IOException;
import com.simulador.App;
import javafx.fxml.FXML;

public class ControladorPrincipal {

    @FXML
    private void irAAFD() throws IOException {
        App.setRoot("afd");
    }

    @FXML
    private void irAGramatica() throws IOException {
        App.setRoot("grammar");
    }

    @FXML
    private void irAGLC() throws IOException {
        App.setRoot("glc");
    }

    @FXML
    private void irAAP() throws IOException {
        App.setRoot("pda");
    }

    @FXML
    private void irAMT() throws IOException {
        App.setRoot("turing");
    }
}
