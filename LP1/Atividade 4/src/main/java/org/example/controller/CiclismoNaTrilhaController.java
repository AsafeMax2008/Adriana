package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.CiclismoNaTrilha;
import org.example.Conexao;
import org.example.DAO.CiclismoNaTrilhaDAO;
import java.sql.Connection;

public class CiclismoNaTrilhaController {

    // campos da tela
    @FXML private TextField txtNomeCiclista;
    @FXML private TextField txtIdade;
    @FXML private TextField txtVelocidadeMedia;
    @FXML private TextField txtPedalar;
    @FXML private TextField txtCalcularTempo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtNumeroMarchas;
    @FXML private TextField txtMarchaAtual;
    @FXML private TextField txtTrocarMarcha;
    @FXML private TextField txtNomeTrilha;
    @FXML private TextField txtComprimentoKm;
    @FXML private TextField txtDificuldade;
    @FXML private TextField txtCalcularTempoEstimado;
    @FXML private TextArea txtResultado;
    private final CiclismoNaTrilhaDAO dao = new CiclismoNaTrilhaDAO();
    private String nomeOriginal;

    @FXML void initialize() {
        Object registro = App.consumirRegistroParaEditar();
        if (registro instanceof CiclismoNaTrilha) {
            CiclismoNaTrilha ciclismo = (CiclismoNaTrilha) registro;
            preencher(ciclismo);
            nomeOriginal = ciclismo.getNomeCiclista();
        }
    }

    @FXML void salvar(ActionEvent event) {
        try (Connection conexao = Conexao.abrir()) {
            CiclismoNaTrilha ciclismo = criarObjeto();
            dao.inserir(conexao, ciclismo);
            nomeOriginal = ciclismo.getNomeCiclista();
            Util.mostrarRegistros("ciclismonatrilha");
        } catch (Exception e) { Util.erro("Erro ao cadastrar ciclista: " + e.getMessage()); }
    }
    @FXML void atualizar(ActionEvent event) {
        if (nomeOriginal == null) nomeOriginal = txtNomeCiclista.getText().trim();
        try (Connection conexao = Conexao.abrir()) {
            if (dao.atualizar(conexao, nomeOriginal, criarObjeto())) {
                Util.mostrarRegistros("ciclismonatrilha");
            } else Util.erro("Ciclista não encontrado para atualização.");
        } catch (Exception e) { Util.erro("Erro ao atualizar ciclista: " + e.getMessage()); }
    }

    @FXML void verRegistros(ActionEvent event) {
        Util.mostrarRegistros("ciclismonatrilha");
    }
    private void preencher(CiclismoNaTrilha c) {
        txtNomeCiclista.setText(c.getNomeCiclista()); txtIdade.setText(String.valueOf(c.getIdade()));
        txtVelocidadeMedia.setText(String.valueOf(c.getVelocidadeMedia())); txtMarca.setText(c.getMarca());
        txtNumeroMarchas.setText(String.valueOf(c.getNumeroMarchas())); txtMarchaAtual.setText(String.valueOf(c.getMarchaAtual()));
        txtNomeTrilha.setText(c.getNomeTrilha()); txtComprimentoKm.setText(String.valueOf(c.getComprimentoKm()));
        txtDificuldade.setText(c.getDificuldade());
    }

    // pega o que foi digitado na tela e cria o objeto
    private CiclismoNaTrilha criarObjeto() {
        String nomeCiclista = Util.obrigatorio(txtNomeCiclista, "Nome do ciclista");
        int idade = Util.inteiro(txtIdade, "Idade");
        double velocidadeMedia = Util.decimal(txtVelocidadeMedia, "Velocidade média");
        String marca = Util.obrigatorio(txtMarca, "Marca da bicicleta");
        int numeroMarchas = Util.inteiro(txtNumeroMarchas, "Número de marchas");
        int marchaAtual = Util.inteiro(txtMarchaAtual, "Marcha atual");
        String nomeTrilha = Util.obrigatorio(txtNomeTrilha, "Nome da trilha");
        double comprimentoKm = Util.decimal(txtComprimentoKm, "Comprimento da trilha");
        String dificuldade = Util.obrigatorio(txtDificuldade, "Dificuldade");
        return new CiclismoNaTrilha(nomeCiclista, idade, velocidadeMedia, marca,
                numeroMarchas, marchaAtual, nomeTrilha, comprimentoKm, dificuldade);
    }

    // botão Pedalar
    @FXML
    void pedalar(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            double horas = Util.decimal(txtPedalar, "Horas pedalando");
            double resultado = ciclismoNaTrilha.pedalar(horas);
            txtResultado.setText(String.format("Distância percorrida: %.2f km", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Calcular tempo
    @FXML
    void calcularTempo(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            double distanciaKm = Util.decimal(txtCalcularTempo, "Distância");
            double resultado = ciclismoNaTrilha.calcularTempo(distanciaKm);
            txtResultado.setText(String.format("Tempo necessário: %.2f h", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Apresentar
    @FXML
    void apresentar(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            String resultado = ciclismoNaTrilha.apresentar();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Trocar marcha
    @FXML
    void trocarMarcha(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            int novaMarcha = Util.inteiro(txtTrocarMarcha, "Nova marcha");
            String resultado = ciclismoNaTrilha.trocarMarcha(novaMarcha);
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Frear
    @FXML
    void frear(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            String resultado = ciclismoNaTrilha.frear();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Descrever bicicleta
    @FXML
    void descreverBicicleta(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            String resultado = ciclismoNaTrilha.descreverBicicleta();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Calcular tempo estimado
    @FXML
    void calcularTempoEstimado(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            double velocidade = Util.decimal(txtCalcularTempoEstimado, "Velocidade média");
            double resultado = ciclismoNaTrilha.calcularTempoEstimado(velocidade);
            txtResultado.setText(String.format("Tempo estimado: %.2f h", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão É longa?
    @FXML
    void ehLonga(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            boolean resultado = ciclismoNaTrilha.ehLonga();
            if (resultado) {
                txtResultado.setText("A trilha é longa (mais de 10 km)? Sim");
            } else {
                txtResultado.setText("A trilha é longa (mais de 10 km)? Não");
            }
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Descrever trilha
    @FXML
    void descreverTrilha(ActionEvent event) {
        try {
            CiclismoNaTrilha ciclismoNaTrilha = criarObjeto();
            String resultado = ciclismoNaTrilha.descreverTrilha();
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
