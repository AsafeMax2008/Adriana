package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.LojaDeRoupas;
import org.example.Conexao;
import org.example.DAO.LojaDeRoupaDAO;
import java.sql.Connection;

public class LojaDeRoupasController {

    // campos da tela
    @FXML private TextField txtNome;
    @FXML private TextField txtCidade;
    @FXML private TextField txtFuncionarios;
    @FXML private TextField txtContratar;
    @FXML private TextField txtCalcularFolha;
    @FXML private TextField txtCorTerno;
    @FXML private TextField txtTamanho;
    @FXML private TextField txtPreco;
    @FXML private TextField txtAplicarDesconto;
    @FXML private TextField txtCalcularParcela;
    @FXML private TextField txtAlturaCm;
    @FXML private TextField txtCorManequim;
    @FXML private TextField txtRoupa;
    @FXML private TextField txtVestir;
    @FXML private TextArea txtResultado;
    private final LojaDeRoupaDAO dao = new LojaDeRoupaDAO();
    private String nomeOriginal;

    @FXML
    void initialize() {
        Object registro = App.consumirRegistroParaEditar();
        if (registro instanceof LojaDeRoupas) {
            LojaDeRoupas loja = (LojaDeRoupas) registro;
            preencher(loja);
            nomeOriginal = loja.getNome();
        }
    }

    @FXML
    void salvar(ActionEvent event) {
        try (Connection conexao = Conexao.abrir()) {
            LojaDeRoupas loja = criarObjeto();
            dao.inserir(conexao, loja);
            nomeOriginal = loja.getNome();
            Util.mostrarRegistros("lojaderoupas");
        } catch (Exception e) {
            Util.erro("Erro ao cadastrar loja: " + e.getMessage());
        }
    }

    @FXML
    void atualizar(ActionEvent event) {
        if (nomeOriginal == null) nomeOriginal = txtNome.getText().trim();
        try (Connection conexao = Conexao.abrir()) {
            boolean atualizado = dao.atualizar(conexao, nomeOriginal, criarObjeto());
            if (!atualizado) Util.erro("Loja não encontrada para atualização.");
            else {
                Util.mostrarRegistros("lojaderoupas");
            }
        } catch (Exception e) {
            Util.erro("Erro ao atualizar loja: " + e.getMessage());
        }
    }

    @FXML
    void verRegistros(ActionEvent event) {
        Util.mostrarRegistros("lojaderoupas");
    }

    private void preencher(LojaDeRoupas loja) {
        txtNome.setText(loja.getNome());
        txtCidade.setText(loja.getCidade());
        txtFuncionarios.setText(String.valueOf(loja.getFuncionarios()));
        txtCorTerno.setText(loja.getCorTerno());
        txtTamanho.setText(loja.getTamanho());
        txtPreco.setText(String.valueOf(loja.getPreco()));
        txtAlturaCm.setText(String.valueOf(loja.getAlturaCm()));
        txtCorManequim.setText(loja.getCorManequim());
        txtRoupa.setText(loja.getRoupa());
    }

    // pega o que foi digitado na tela e cria o objeto
    private LojaDeRoupas criarObjeto() {
        String nome = Util.obrigatorio(txtNome, "Nome da loja");
        String cidade = Util.obrigatorio(txtCidade, "Cidade");
        int funcionarios = Util.inteiro(txtFuncionarios, "Número de funcionários");
        String corTerno = Util.obrigatorio(txtCorTerno, "Cor do terno");
        String tamanho = Util.obrigatorio(txtTamanho, "Tamanho do terno");
        double preco = Util.decimal(txtPreco, "Preço");
        double alturaCm = Util.decimal(txtAlturaCm, "Altura do manequim");
        String corManequim = Util.obrigatorio(txtCorManequim, "Cor do manequim");
        String roupa = Util.obrigatorio(txtRoupa, "Roupa do manequim");
        return new LojaDeRoupas(nome, cidade, funcionarios, corTerno, tamanho, preco,
                alturaCm, corManequim, roupa);
    }

    // botão Anunciar inauguração
    @FXML
    void anunciarInauguracao(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            String resultado = lojaDeRoupas.anunciarInauguracao();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Contratar
    @FXML
    void contratar(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            int quantidade = Util.inteiro(txtContratar, "Quantidade a contratar");
            String resultado = lojaDeRoupas.contratar(quantidade);
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Calcular folha
    @FXML
    void calcularFolha(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            double salarioMedio = Util.decimal(txtCalcularFolha, "Salário médio");
            double resultado = lojaDeRoupas.calcularFolha(salarioMedio);
            txtResultado.setText(String.format("Folha de pagamento: R$ %.2f", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Aplicar desconto
    @FXML
    void aplicarDesconto(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            double percentual = Util.decimal(txtAplicarDesconto, "Percentual de desconto");
            double resultado = lojaDeRoupas.aplicarDesconto(percentual);
            txtResultado.setText(String.format("Preço com desconto: R$ %.2f", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Calcular parcela
    @FXML
    void calcularParcela(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            int parcelas = Util.inteiro(txtCalcularParcela, "Número de parcelas");
            double resultado = lojaDeRoupas.calcularParcela(parcelas);
            txtResultado.setText(String.format("Valor da parcela: R$ %.2f", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Descrever terno
    @FXML
    void descreverTerno(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            String resultado = lojaDeRoupas.descreverTerno();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Vestir
    @FXML
    void vestir(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            String novaRoupa = Util.obrigatorio(txtVestir, "Nova roupa");
            String resultado = lojaDeRoupas.vestir(novaRoupa);
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Despir
    @FXML
    void despir(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            String resultado = lojaDeRoupas.despir();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Descrever manequim
    @FXML
    void descreverManequim(ActionEvent event) {
        try {
            LojaDeRoupas lojaDeRoupas = criarObjeto();
            String resultado = lojaDeRoupas.descreverManequim();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    @FXML
    void voltar(ActionEvent event) {
        Util.irPara("menu");
    }
}
