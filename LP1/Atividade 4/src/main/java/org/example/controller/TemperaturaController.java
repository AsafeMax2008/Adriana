package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.Temperatura;
import org.example.Conexao;
import org.example.DAO.TemperaturaDAO;
import java.sql.Connection;

public class TemperaturaController {

    @FXML private TextField txtAno;
    @FXML private TextField txtJaneiro;
    @FXML private TextField txtFevereiro;
    @FXML private TextField txtMarco;
    @FXML private TextField txtAbril;
    @FXML private TextField txtMaio;
    @FXML private TextField txtJunho;
    @FXML private TextField txtJulho;
    @FXML private TextField txtAgosto;
    @FXML private TextField txtSetembro;
    @FXML private TextField txtOutubro;
    @FXML private TextField txtNovembro;
    @FXML private TextField txtDezembro;
    @FXML private TextArea txtResultado;
    private final TemperaturaDAO dao = new TemperaturaDAO();
    private int anoOriginal;

    @FXML void initialize() {
        Object registro = App.consumirRegistroParaEditar();
        if (registro instanceof Temperatura) {
            Temperatura temperatura = (Temperatura) registro;
            preencher(temperatura);
            anoOriginal = temperatura.getAno();
        }
    }

    @FXML void salvar(ActionEvent event) {
        try (Connection conexao = Conexao.abrir()) {
            Temperatura temperatura = criarObjeto();
            dao.inserir(conexao, temperatura);
            anoOriginal = temperatura.getAno();
            Util.mostrarRegistros("temperatura");
        } catch (Exception e) { Util.erro("Erro ao cadastrar temperaturas: " + e.getMessage()); }
    }
    @FXML void atualizar(ActionEvent event) {
        try (Connection conexao = Conexao.abrir()) {
            if (anoOriginal == 0) anoOriginal = Integer.parseInt(txtAno.getText().trim());
            if (dao.atualizar(conexao, anoOriginal, criarObjeto())) {
                anoOriginal = Integer.parseInt(txtAno.getText().trim());
                Util.mostrarRegistros("temperatura");
            } else Util.erro("Ano não encontrado para atualização.");
        } catch (NumberFormatException e) { Util.erro("Informe um ano válido."); }
        catch (Exception e) { Util.erro("Erro ao atualizar temperaturas: " + e.getMessage()); }
    }

    @FXML void verRegistros(ActionEvent event) {
        Util.mostrarRegistros("temperatura");
    }

    private Temperatura criarObjeto() {
        Temperatura temperatura = new Temperatura();
        temperatura.setAno(Util.inteiro(txtAno, "Ano"));
        TextField[] campos = {txtJaneiro, txtFevereiro, txtMarco, txtAbril, txtMaio, txtJunho,
                txtJulho, txtAgosto, txtSetembro, txtOutubro, txtNovembro, txtDezembro};
        String[] nomesMeses = temperatura.getMeses();
        for (int i = 0; i < campos.length; i++) {
            temperatura.setTemperatura(i, Util.decimal(campos[i], nomesMeses[i]));
        }
        return temperatura;
    }
    private void preencher(Temperatura t) {
        txtAno.setText(String.valueOf(t.getAno()));
        TextField[] campos = {txtJaneiro, txtFevereiro, txtMarco, txtAbril, txtMaio, txtJunho,
                txtJulho, txtAgosto, txtSetembro, txtOutubro, txtNovembro, txtDezembro};
        for (int i = 0; i < campos.length; i++) campos[i].setText(String.valueOf(t.getTemperatura(i)));
    }

    @FXML
    void calcular(ActionEvent event) {
        Temperatura temperatura = new Temperatura();

        try {
            TextField[] campos = {txtJaneiro, txtFevereiro, txtMarco, txtAbril, txtMaio, txtJunho,
                    txtJulho, txtAgosto, txtSetembro, txtOutubro, txtNovembro, txtDezembro};
            String[] nomesMeses = temperatura.getMeses();
            for (int i = 0; i < campos.length; i++) {
                temperatura.setTemperatura(i, Util.decimal(campos[i], nomesMeses[i]));
            }
        } catch (IllegalArgumentException e) {
            Util.erro(e.getMessage());
            return;
        }

        String texto = "";
        String[] nomes = temperatura.getMeses();
        for (int i = 0; i < nomes.length; i++) {
            texto = texto + nomes[i] + ": " + temperatura.classificarMes(i) + "\n";
        }
        texto = texto + String.format("\nTemperatura média anual: %.1f °C\n", temperatura.getMedia());
        texto = texto + temperatura.classificarAno();
        txtResultado.setText(texto);
    }

    @FXML
    void voltar(ActionEvent event) {
        Util.irPara("menu");
    }
}
