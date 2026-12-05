package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.Conexao;
import org.example.DAO.CiclismoNaTrilhaDAO;
import org.example.DAO.CompraDescontoDAO;
import org.example.DAO.LojaDeRoupaDAO;
import org.example.DAO.MascarasAfricanasDAO;
import org.example.DAO.PenteadosDeMangaDAO;
import org.example.DAO.TemperaturaDAO;
import org.example.model.CiclismoNaTrilha;
import org.example.model.CompraDesconto;
import org.example.model.LojaDeRoupas;
import org.example.model.MascarasAfricanas;
import org.example.model.PenteadosDeManga;
import org.example.model.Temperatura;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RegistrosController {

    @FXML private TextField txtBusca;
    @FXML private ListView<Object> listaRegistros;
    @FXML private TextArea txtDetalhes;
    @FXML private Button btnEditar;
    @FXML private Button btnExcluir;

    private final ObservableList<Object> todosOsRegistros = FXCollections.observableArrayList();
    private Object registroSelecionado;

    @FXML
    void initialize() {
        btnEditar.setDisable(true);
        btnExcluir.setDisable(true);
        listaRegistros.setCellFactory(lista -> new ListCell<Object>() {
            @Override
            protected void updateItem(Object registro, boolean vazio) {
                super.updateItem(registro, vazio);
                setText(vazio || registro == null ? null : resumo(registro));
            }
        });
        listaRegistros.getSelectionModel().selectedItemProperty().addListener((observavel, anterior, selecionado) -> {
            registroSelecionado = selecionado;
            boolean semSelecao = selecionado == null;
            btnEditar.setDisable(semSelecao);
            btnExcluir.setDisable(semSelecao);
            txtDetalhes.setText(semSelecao ? "" : detalhes(selecionado));
        });
        carregarRegistros();
    }

    @FXML
    void pesquisar(ActionEvent event) {
        String termo = txtBusca.getText() == null ? "" : txtBusca.getText().trim().toLowerCase(Locale.ROOT);
        if (termo.isEmpty()) {
            listaRegistros.setItems(FXCollections.observableArrayList(todosOsRegistros));
            return;
        }
        List<Object> encontrados = new ArrayList<>();
        for (Object registro : todosOsRegistros) {
            if (detalhes(registro).toLowerCase(Locale.ROOT).contains(termo)) {
                encontrados.add(registro);
            }
        }
        listaRegistros.setItems(FXCollections.observableArrayList(encontrados));
        if (encontrados.isEmpty()) {
            txtDetalhes.setText("Nenhum registro corresponde à busca.");
        }
    }

    @FXML
    void editar(ActionEvent event) {
        if (registroSelecionado == null) {
            return;
        }
        try {
            App.editarRegistro(registroSelecionado);
        } catch (Exception e) {
            Util.erro("Não foi possível abrir o registro para edição: " + e.getMessage());
        }
    }

    @FXML
    void excluir(ActionEvent event) {
        if (registroSelecionado == null) {
            return;
        }
        try (Connection conexao = Conexao.abrir()) {
            boolean excluido;
            if (registroSelecionado instanceof LojaDeRoupas) {
                excluido = new LojaDeRoupaDAO().excluir(conexao, ((LojaDeRoupas) registroSelecionado).getNome());
            } else if (registroSelecionado instanceof CiclismoNaTrilha) {
                excluido = new CiclismoNaTrilhaDAO().excluir(conexao, ((CiclismoNaTrilha) registroSelecionado).getNomeCiclista());
            } else if (registroSelecionado instanceof MascarasAfricanas) {
                excluido = new MascarasAfricanasDAO().excluir(conexao, ((MascarasAfricanas) registroSelecionado).getNome());
            } else if (registroSelecionado instanceof PenteadosDeManga) {
                excluido = new PenteadosDeMangaDAO().excluir(conexao, ((PenteadosDeManga) registroSelecionado).getNomePenteado());
            } else if (registroSelecionado instanceof Temperatura) {
                excluido = new TemperaturaDAO().excluir(conexao, ((Temperatura) registroSelecionado).getAno());
            } else if (registroSelecionado instanceof CompraDesconto) {
                excluido = new CompraDescontoDAO().excluir(conexao, ((CompraDesconto) registroSelecionado).getId());
            } else {
                throw new IllegalStateException("Tipo de registro desconhecido.");
            }
            if (!excluido) {
                Util.erro("O registro selecionado não foi encontrado no banco.");
                return;
            }
            carregarRegistros();
            txtDetalhes.setText("Registro excluído.");
        } catch (Exception e) {
            Util.erro("Não foi possível excluir o registro: " + e.getMessage());
        }
    }

    @FXML
    void novoCadastro(ActionEvent event) {
        try {
            App.voltarAoFormulario();
        } catch (Exception e) {
            Util.erro("Não foi possível abrir o formulário: " + e.getMessage());
        }
    }

    @FXML
    void voltarMenu(ActionEvent event) {
        Util.irPara("menu");
    }

    private void carregarRegistros() {
        try (Connection conexao = Conexao.abrir()) {
            String atividade = App.getAtividadeAtual();
            if ("lojaderoupas".equals(atividade)) {
                todosOsRegistros.setAll(new LojaDeRoupaDAO().listarTodos(conexao));
            } else if ("ciclismonatrilha".equals(atividade)) {
                todosOsRegistros.setAll(new CiclismoNaTrilhaDAO().listarTodos(conexao));
            } else if ("mascarasafricanas".equals(atividade)) {
                todosOsRegistros.setAll(new MascarasAfricanasDAO().listarTodos(conexao));
            } else if ("penteadosdemanga".equals(atividade)) {
                todosOsRegistros.setAll(new PenteadosDeMangaDAO().listarTodos(conexao));
            } else if ("temperatura".equals(atividade)) {
                todosOsRegistros.setAll(new TemperaturaDAO().listarTodos(conexao));
            } else if ("compra".equals(atividade)) {
                todosOsRegistros.setAll(new CompraDescontoDAO().listarTodos(conexao));
            } else {
                throw new IllegalStateException("Atividade não selecionada.");
            }
            listaRegistros.setItems(FXCollections.observableArrayList(todosOsRegistros));
            if (todosOsRegistros.isEmpty()) {
                txtDetalhes.setText("Ainda não há registros salvos nesta atividade.");
            }
        } catch (Exception e) {
            Util.erro("Não foi possível carregar os registros: " + e.getMessage());
        }
    }

    private String resumo(Object registro) {
        if (registro instanceof LojaDeRoupas) {
            LojaDeRoupas loja = (LojaDeRoupas) registro;
            return loja.getNome() + " - " + loja.getCidade();
        }
        if (registro instanceof CiclismoNaTrilha) {
            CiclismoNaTrilha ciclismo = (CiclismoNaTrilha) registro;
            return ciclismo.getNomeCiclista() + " - " + ciclismo.getNomeTrilha();
        }
        if (registro instanceof MascarasAfricanas) {
            MascarasAfricanas mascara = (MascarasAfricanas) registro;
            return mascara.getNome() + " - " + mascara.getOrigem();
        }
        if (registro instanceof PenteadosDeManga) {
            PenteadosDeManga penteado = (PenteadosDeManga) registro;
            return penteado.getNomePenteado() + " - " + penteado.getNomePersonagem();
        }
        if (registro instanceof Temperatura) {
            Temperatura temperatura = (Temperatura) registro;
            return temperatura.getAno() + " - média " + String.format("%.1f °C", temperatura.getMedia());
        }
        if (registro instanceof CompraDesconto) {
            CompraDesconto compra = (CompraDesconto) registro;
            return "Compra #" + compra.getId() + " - Total R$ " + String.format("%.2f", compra.getTotal());
        }
        return registro.toString();
    }

    private String detalhes(Object registro) {
        if (registro instanceof LojaDeRoupas) {
            LojaDeRoupas loja = (LojaDeRoupas) registro;
            return "Loja: " + loja.getNome() + "\nCidade: " + loja.getCidade()
                    + "\nFuncionários: " + loja.getFuncionarios() + "\nTerno: " + loja.getCorTerno()
                    + ", tamanho " + loja.getTamanho() + ", R$ " + loja.getPreco()
                    + "\nManequim: " + loja.getAlturaCm() + " cm, " + loja.getCorManequim()
                    + ", roupa: " + loja.getRoupa();
        }
        if (registro instanceof CiclismoNaTrilha) {
            CiclismoNaTrilha ciclismo = (CiclismoNaTrilha) registro;
            return "Ciclista: " + ciclismo.getNomeCiclista() + "\nIdade: " + ciclismo.getIdade()
                    + "\nVelocidade média: " + ciclismo.getVelocidadeMedia() + " km/h\nBicicleta: "
                    + ciclismo.getMarca() + ", " + ciclismo.getNumeroMarchas() + " marchas\nTrilha: "
                    + ciclismo.getNomeTrilha() + ", " + ciclismo.getComprimentoKm() + " km, "
                    + ciclismo.getDificuldade();
        }
        if (registro instanceof MascarasAfricanas) {
            MascarasAfricanas mascara = (MascarasAfricanas) registro;
            return "Artesão: " + mascara.getNome() + "\nOrigem: " + mascara.getOrigem()
                    + "\nMaterial: " + mascara.getMaterial() + "\nAltura: " + mascara.getAlturaCm()
                    + " cm\nAldeia: " + mascara.getAldeia() + "\nAnos de ofício: "
                    + mascara.getAnosDeOficio() + "\nExposição: " + mascara.getTitulo()
                    + "\nMáscaras: " + mascara.getNumeroMascaras() + "\nIngresso: R$ " + mascara.getPrecoIngresso();
        }
        if (registro instanceof PenteadosDeManga) {
            PenteadosDeManga penteado = (PenteadosDeManga) registro;
            return "Penteado: " + penteado.getNomePenteado() + "\nComprimento: "
                    + penteado.getComprimentoCm() + " cm\nEstilo: " + penteado.getEstilo()
                    + "\nPersonagem: " + penteado.getNomePersonagem() + ", " + penteado.getIdade()
                    + " anos\nPenteado do personagem: " + penteado.getPenteado()
                    + "\nDesenhista: " + penteado.getNomeDesenhista() + "\nDesenhos: "
                    + penteado.getQuantidadeDesenhos() + "\nMinutos por desenho: " + penteado.getMinutosPorDesenho();
        }
        if (registro instanceof Temperatura) {
            Temperatura temperatura = (Temperatura) registro;
            StringBuilder texto = new StringBuilder("Ano: ").append(temperatura.getAno()).append('\n');
            String[] meses = temperatura.getMeses();
            for (int i = 0; i < meses.length; i++) {
                texto.append(meses[i]).append(": ").append(temperatura.getTemperatura(i)).append(" °C\n");
            }
            return texto.append("Média anual: ").append(String.format("%.1f °C", temperatura.getMedia())).toString();
        }
        if (registro instanceof CompraDesconto) {
            CompraDesconto compra = (CompraDesconto) registro;
            StringBuilder texto = new StringBuilder("Compra #").append(compra.getId()).append('\n');
            String[] itens = compra.getItens();
            for (int i = 0; i < itens.length; i++) {
                texto.append(itens[i]).append(": R$ ").append(String.format("%.2f", compra.getPreco(i))).append('\n');
            }
            return texto.append("Subtotal: R$ ").append(String.format("%.2f", compra.getSubtotal()))
                    .append("\nDesconto: R$ ").append(String.format("%.2f", compra.getDesconto()))
                    .append("\nTotal: R$ ").append(String.format("%.2f", compra.getTotal())).toString();
        }
        return String.valueOf(registro);
    }
}
