package org.example.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.PenteadosDeManga;
import org.example.Conexao;
import org.example.DAO.PenteadosDeMangaDAO;
import java.sql.Connection;

public class PenteadosDeMangaController {

    // campos da tela
    @FXML private TextField txtNomePenteado;
    @FXML private TextField txtComprimentoCm;
    @FXML private TextField txtEstilo;
    @FXML private TextField txtCortar;
    @FXML private TextField txtNomePersonagem;
    @FXML private TextField txtIdade;
    @FXML private TextField txtPenteado;
    @FXML private TextField txtMudarPenteado;
    @FXML private TextField txtEnvelhecer;
    @FXML private TextField txtNomeDesenhista;
    @FXML private TextField txtQuantidadeDesenhos;
    @FXML private TextField txtMinutosPorDesenho;
    @FXML private TextField txtDesenhar;
    @FXML private TextArea txtResultado;
    private final PenteadosDeMangaDAO dao = new PenteadosDeMangaDAO();
    private String nomeOriginal;

    @FXML void initialize() {
        Object registro = App.consumirRegistroParaEditar();
        if (registro instanceof PenteadosDeManga) {
            PenteadosDeManga penteado = (PenteadosDeManga) registro;
            preencher(penteado);
            nomeOriginal = penteado.getNomePenteado();
        }
    }

    @FXML void salvar(ActionEvent event) {
        try (Connection conexao = Conexao.abrir()) {
            PenteadosDeManga p = criarObjeto(); dao.inserir(conexao, p); nomeOriginal = p.getNomePenteado();
            Util.mostrarRegistros("penteadosdemanga");
        } catch (Exception e) { Util.erro("Erro ao cadastrar penteado: " + e.getMessage()); }
    }
    @FXML void atualizar(ActionEvent event) {
        if (nomeOriginal == null) nomeOriginal = txtNomePenteado.getText().trim();
        try (Connection conexao = Conexao.abrir()) {
            if (dao.atualizar(conexao, nomeOriginal, criarObjeto())) {
                Util.mostrarRegistros("penteadosdemanga");
            } else Util.erro("Penteado não encontrado para atualização.");
        } catch (Exception e) { Util.erro("Erro ao atualizar penteado: " + e.getMessage()); }
    }

    @FXML void verRegistros(ActionEvent event) {
        Util.mostrarRegistros("penteadosdemanga");
    }
    private void preencher(PenteadosDeManga p) {
        txtNomePenteado.setText(p.getNomePenteado()); txtComprimentoCm.setText(String.valueOf(p.getComprimentoCm()));
        txtEstilo.setText(p.getEstilo()); txtNomePersonagem.setText(p.getNomePersonagem()); txtIdade.setText(String.valueOf(p.getIdade()));
        txtPenteado.setText(p.getPenteado()); txtNomeDesenhista.setText(p.getNomeDesenhista());
        txtQuantidadeDesenhos.setText(String.valueOf(p.getQuantidadeDesenhos())); txtMinutosPorDesenho.setText(String.valueOf(p.getMinutosPorDesenho()));
    }

    // pega o que foi digitado na tela e cria o objeto
    private PenteadosDeManga criarObjeto() {
        String nomePenteado = Util.obrigatorio(txtNomePenteado, "Nome do penteado");
        double comprimentoCm = Util.decimal(txtComprimentoCm, "Comprimento do penteado");
        String estilo = Util.obrigatorio(txtEstilo, "Estilo");
        String nomePersonagem = Util.obrigatorio(txtNomePersonagem, "Nome do personagem");
        int idade = Util.inteiro(txtIdade, "Idade");
        String penteado = Util.obrigatorio(txtPenteado, "Penteado do personagem");
        String nomeDesenhista = Util.obrigatorio(txtNomeDesenhista, "Nome do desenhista");
        int quantidadeDesenhos = Util.inteiro(txtQuantidadeDesenhos, "Quantidade de desenhos");
        double minutosPorDesenho = Util.decimal(txtMinutosPorDesenho, "Minutos por desenho");
        return new PenteadosDeManga(nomePenteado, comprimentoCm, estilo, nomePersonagem,
                idade, penteado, nomeDesenhista, quantidadeDesenhos, minutosPorDesenho);
    }

    // botão Cortar
    @FXML
    void cortar(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            double cm = Util.decimal(txtCortar, "Comprimento a cortar");
            double resultado = penteadosDeManga.cortar(cm);
            txtResultado.setText(String.format("Novo comprimento: %.1f cm", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão É curto?
    @FXML
    void ehCurto(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            boolean resultado = penteadosDeManga.ehCurto();
            if (resultado) {
                txtResultado.setText("O penteado é curto (menos de 15 cm)? Sim");
            } else {
                txtResultado.setText("O penteado é curto (menos de 15 cm)? Não");
            }
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Descrever penteado
    @FXML
    void descreverPenteado(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            String resultado = penteadosDeManga.descreverPenteado();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Apresentar personagem
    @FXML
    void apresentarPersonagem(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            String resultado = penteadosDeManga.apresentarPersonagem();
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Mudar penteado
    @FXML
    void mudarPenteado(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            String novoPenteado = Util.obrigatorio(txtMudarPenteado, "Novo penteado");
            String resultado = penteadosDeManga.mudarPenteado(novoPenteado);
            txtResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Envelhecer
    @FXML
    void envelhecer(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            int anos = Util.inteiro(txtEnvelhecer, "Anos");
            int resultado = penteadosDeManga.envelhecer(anos);
            txtResultado.setText(String.format("Nova idade: %d anos", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Desenhar
    @FXML
    void desenhar(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            int quantidade = Util.inteiro(txtDesenhar, "Quantidade de desenhos");
            int resultado = penteadosDeManga.desenhar(quantidade);
            txtResultado.setText(String.format("Total de desenhos: %d", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Calcular tempo total
    @FXML
    void calcularTempoTotal(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            double resultado = penteadosDeManga.calcularTempoTotal();
            txtResultado.setText(String.format("Tempo total: %.2f h", resultado));
        } catch (NumberFormatException e) {
            Util.erro("Digite números válidos!");
        } catch (Exception e) {
            Util.erro(e.getMessage());
        }
    }

    // botão Apresentar desenhista
    @FXML
    void apresentarDesenhista(ActionEvent event) {
        try {
            PenteadosDeManga penteadosDeManga = criarObjeto();
            String resultado = penteadosDeManga.apresentarDesenhista();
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
