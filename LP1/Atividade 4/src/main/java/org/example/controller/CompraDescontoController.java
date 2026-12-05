package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.CompraDesconto;
import org.example.Conexao;
import org.example.DAO.CompraDescontoDAO;
import java.sql.Connection;

public class CompraDescontoController {

    @FXML private TextField txtId;
    @FXML private TextField txtArroz;
    @FXML private TextField txtFeijao;
    @FXML private TextField txtOleo;
    @FXML private TextField txtAcucar;
    @FXML private TextField txtCafe;
    @FXML private TextField txtMacarrao;
    @FXML private TextField txtFarinha;
    @FXML private TextField txtFuba;
    @FXML private TextField txtMolho;
    @FXML private TextField txtSal;
    @FXML private TextArea txtRecibo;
    private final CompraDescontoDAO dao = new CompraDescontoDAO();

    @FXML void initialize() {
        Object registro = App.consumirRegistroParaEditar();
        if (registro instanceof CompraDesconto) {
            CompraDesconto compra = (CompraDesconto) registro;
            preencher(compra);
            txtId.setText(String.valueOf(compra.getId()));
        }
    }

    @FXML void salvar(ActionEvent event) {
        try (Connection conexao = Conexao.abrir()) {
            CompraDesconto compra = criarObjeto();
            dao.inserir(conexao, compra);
            txtId.setText(String.valueOf(compra.getId()));
            Util.mostrarRegistros("compra");
        } catch (Exception e) { Util.erro("Erro ao cadastrar compra: " + e.getMessage()); }
    }
    @FXML void atualizar(ActionEvent event) {
        try (Connection conexao = Conexao.abrir()) {
            int id = Integer.parseInt(txtId.getText().trim());
            if (dao.atualizar(conexao, id, criarObjeto())) {
                Util.mostrarRegistros("compra");
            }
            else Util.erro("Compra não encontrada para atualização.");
        } catch (NumberFormatException e) { Util.erro("Informe um ID válido."); }
        catch (Exception e) { Util.erro("Erro ao atualizar compra: " + e.getMessage()); }
    }

    @FXML void verRegistros(ActionEvent event) {
        Util.mostrarRegistros("compra");
    }

    private CompraDesconto criarObjeto() {
        CompraDesconto compra = new CompraDesconto();
        TextField[] campos = {txtArroz, txtFeijao, txtOleo, txtAcucar, txtCafe,
                txtMacarrao, txtFarinha, txtFuba, txtMolho, txtSal};
        String[] itens = compra.getItens();
        for (int i = 0; i < campos.length; i++) {
            double preco = Util.decimal(campos[i], itens[i]);
            if (preco < 0) {
                throw new IllegalArgumentException("O preço de " + itens[i] + " não pode ser negativo.");
            }
            compra.setPreco(i, preco);
        }
        return compra;
    }
    private void preencher(CompraDesconto c) {
        TextField[] campos = {txtArroz, txtFeijao, txtOleo, txtAcucar, txtCafe,
                txtMacarrao, txtFarinha, txtFuba, txtMolho, txtSal};
        for (int i = 0; i < campos.length; i++) campos[i].setText(String.valueOf(c.getPreco(i)));
    }

    @FXML
    void calcular(ActionEvent event) {
        CompraDesconto compra;
        try {
            compra = criarObjeto();
        } catch (IllegalArgumentException e) {
            Util.erro(e.getMessage());
            return;
        }

        String recibo = "=========== RECIBO ===========\n\n";
        String[] itens = compra.getItens();
        for (int i = 0; i < itens.length; i++) {
            recibo = recibo + String.format("1 %s  R$ %.2f\n", itens[i], compra.getPreco(i));
        }
        recibo = recibo + String.format("\nSubtotal: R$ %.2f\n", compra.getSubtotal());
        recibo = recibo + String.format("Desconto: R$ %.2f\n", compra.getDesconto());
        recibo = recibo + String.format("Total: R$ %.2f\n", compra.getTotal());
        txtRecibo.setText(recibo);
    }

    @FXML
    void voltar(ActionEvent event) {
        Util.irPara("menu");
    }
}
