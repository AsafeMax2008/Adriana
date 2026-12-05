package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MenuController {

    @FXML
    void abrirLojaDeRoupas(ActionEvent event) {
        Util.abrirAtividade("lojaderoupas");
    }

    @FXML
    void abrirCiclismoNaTrilha(ActionEvent event) {
        Util.abrirAtividade("ciclismonatrilha");
    }

    @FXML
    void abrirMascarasAfricanas(ActionEvent event) {
        Util.abrirAtividade("mascarasafricanas");
    }

    @FXML
    void abrirPenteadosDeManga(ActionEvent event) {
        Util.abrirAtividade("penteadosdemanga");
    }

    @FXML
    void abrirTemperatura(ActionEvent event) {
        Util.abrirAtividade("temperatura");
    }

    @FXML
    void abrirCompra(ActionEvent event) {
        Util.abrirAtividade("compra");
    }
}
