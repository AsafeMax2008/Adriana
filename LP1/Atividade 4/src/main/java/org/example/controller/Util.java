package org.example.controller;

import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;

import java.io.IOException;

public class Util {

    public static String obrigatorio(TextField campo, String nome) {
        return obrigatorio(campo.getText(), nome);
    }

    public static String obrigatorio(String valor, String nome) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(nome + " é obrigatório.");
        }
        return valor.trim();
    }

    public static int inteiro(TextField campo, String nome) {
        return inteiro(campo.getText(), nome);
    }

    public static int inteiro(String valor, String nome) {
        valor = obrigatorio(valor, nome);
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nome + " deve ser um número inteiro válido.", e);
        }
    }

    public static double decimal(TextField campo, String nome) {
        return decimal(campo.getText(), nome);
    }

    public static double decimal(String valor, String nome) {
        valor = obrigatorio(valor, nome);
        try {
            double numero = Double.parseDouble(valor);
            if (!Double.isFinite(numero)) {
                throw new NumberFormatException();
            }
            return numero;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nome + " deve ser um número válido.", e);
        }
    }

    public static void mensagemComResultado(TextArea area, String mensagem) {
        String resultado = area.getText();
        area.setText(mensagem + (resultado == null || resultado.isEmpty() ? "" : "\n" + resultado));
    }

    // mostra uma janela de erro
    public static void erro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }

    // troca de tela
    public static void irPara(String tela) {
        try {
            App.setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void abrirAtividade(String tela) {
        try {
            App.abrirAtividade(tela);
        } catch (IOException e) {
            erro("Não foi possível abrir a atividade: " + e.getMessage());
        }
    }

    public static void mostrarRegistros(String tela) {
        try {
            App.mostrarRegistros(tela);
        } catch (IOException e) {
            erro("Não foi possível abrir os registros: " + e.getMessage());
        }
    }
}
