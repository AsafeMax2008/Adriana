package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.MascarasAfricanas;
import org.example.Conexao;
import org.example.DAO.MascarasAfricanasDAO;
import java.sql.Connection;

public class MascarasAfricanasController {

    // campos da tela
    @FXML private TextField txtOrigem;
    @FXML private TextField txtMaterial;
    @FXML private TextField txtAlturaCm;
    @FXML private TextField txtUsarEmCerimonia;
    @FXML private TextField txtNome;
    @FXML private TextField txtAldeia;
    @FXML private TextField txtAnosDeOficio;
    @FXML private TextField txtEsculpir;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtNumeroMascaras;
    @FXML private TextField txtPrecoIngresso;
    @FXML private TextField txtAdicionarMascaras;
    @FXML private TextField txtCalcularReceita;
    @FXML private TextArea txtResultado;
    private final MascarasAfricanasDAO dao = new MascarasAfricanasDAO();
    private String nomeOriginal;

    @FXML void initialize() {
        Object registro = App.consumirRegistroParaEditar();
        if (registro instanceof MascarasAfricanas) {
            MascarasAfricanas mascara = (MascarasAfricanas) registro;
            preencher(mascara);
            nomeOriginal = mascara.getNome();
        }
    }

    @FXML void salvar(ActionEvent event) {
        try (Connection conexao = Conexao.abrir()) {
            MascarasAfricanas m = criarObjeto(); dao.inserir(conexao, m); nomeOriginal = m.getNome();
            Util.mostrarRegistros("mascarasafricanas");
        } catch (Exception e) { Util.erro("Erro ao cadastrar máscara: " + e.getMessage()); }
    }
    @FXML void atualizar(ActionEvent event) {
        if (nomeOriginal == null) nomeOriginal = txtNome.getText().trim();
        try (Connection conexao = Conexao.abrir()) {
            if (dao.atualizar(conexao, nomeOriginal, criarObjeto())) {
                Util.mostrarRegistros("mascarasafricanas");
            } else Util.erro("Máscara não encontrada para atualização.");
        } catch (Exception e) { Util.erro("Erro ao atualizar máscara: " + e.getMessage()); }
    }

    @FXML void verRegistros(ActionEvent event) {
        Util.mostrarRegistros("mascarasafricanas");
    }
    private void preencher(MascarasAfricanas m) {
        txtOrigem.setText(m.getOrigem()); txtMaterial.setText(m.getMaterial()); txtAlturaCm.setText(String.valueOf(m.getAlturaCm()));
        txtNome.setText(m.getNome()); txtAldeia.setText(m.getAldeia()); txtAnosDeOficio.setText(String.valueOf(m.getAnosDeOficio()));
        txtTitulo.setText(m.getTitulo()); txtNumeroMascaras.setText(String.valueOf(m.getNumeroMascaras())); txtPrecoIngresso.setText(String.valueOf(m.getPrecoIngresso()));
    }

    // pega o que foi digitado na tela e cria o objeto
    private MascarasAfricanas criarObjeto() {
        String origem = Util.obrigatorio(txtOrigem, "Origem da máscara");
        String material = Util.obrigatorio(txtMaterial, "Material da máscara");
        double alturaCm = Util.decimal(txtAlturaCm, "Altura da máscara");
        String nome = Util.obrigatorio(txtNome, "Nome do artesão");
        String aldeia = Util.obrigatorio(txtAldeia, "Aldeia");
        int anosDeOficio = Util.inteiro(txtAnosDeOficio, "Anos de ofício");
        String titulo = Util.obrigatorio(txtTitulo, "Título da exposição");
        int numeroMascaras = Util.inteiro(txtNumeroMascaras, "Número de máscaras");
        double precoIngresso = Util.decimal(txtPrecoIngresso, "Preço do ingresso");
        return new MascarasAfricanas(origem, material, alturaCm, nome, aldeia,
                anosDeOficio, titulo, numeroMascaras, precoIngresso);
    }

    // botão Descrever máscara
    @FXML
    void descreverMascara(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            String resultado = mascarasAfricanas.descreverMascara();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão É grande?
    @FXML
    void ehGrande(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            boolean resultado = mascarasAfricanas.ehGrande();
            if (resultado) {
                txtResultado.setText("A máscara é grande (mais de 40 cm)? Sim");
            } else {
                txtResultado.setText("A máscara é grande (mais de 40 cm)? Não");
            }
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Usar em cerimônia
    @FXML
    void usarEmCerimonia(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            String cerimonia = Util.obrigatorio(txtUsarEmCerimonia, "Cerimônia");
            String resultado = mascarasAfricanas.usarEmCerimonia(cerimonia);
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Esculpir máscara
    @FXML
    void esculpir(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            String materialUsado = Util.obrigatorio(txtEsculpir, "Material");
            String resultado = mascarasAfricanas.esculpir(materialUsado);
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão É mestre?
    @FXML
    void ehMestre(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            boolean resultado = mascarasAfricanas.ehMestre();
            if (resultado) {
                txtResultado.setText("O artesão é mestre (20 anos ou mais de ofício)? Sim");
            } else {
                txtResultado.setText("O artesão é mestre (20 anos ou mais de ofício)? Não");
            }
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Apresentar artesão
    @FXML
    void apresentar(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            String resultado = mascarasAfricanas.apresentar();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Adicionar máscaras
    @FXML
    void adicionarMascaras(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            int quantidade = Util.inteiro(txtAdicionarMascaras, "Quantidade de máscaras");
            int resultado = mascarasAfricanas.adicionarMascaras(quantidade);
            txtResultado.setText(String.format("Total de máscaras na exposição: %d", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Calcular receita
    @FXML
    void calcularReceita(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            int visitantes = Util.inteiro(txtCalcularReceita, "Número de visitantes");
            double resultado = mascarasAfricanas.calcularReceita(visitantes);
            txtResultado.setText(String.format("Receita com ingressos: R$ %.2f", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Descrever exposição
    @FXML
    void descreverExposicao(ActionEvent event) {
        try {
            MascarasAfricanas mascarasAfricanas = criarObjeto();
            String resultado = mascarasAfricanas.descreverExposicao();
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
