package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.DAO.*;

import java.io.IOException;
import java.sql.Connection;

public class App extends Application {

    private static Scene scene;
    private static String atividadeAtual;
    private static Object registroParaEditar;

    @Override
    public void start(Stage stage) throws IOException {
        inicializarBanco();
        scene = new Scene(loadFXML("menu"), 1050, 800);
        stage.setTitle("Atividades Java");
        stage.setMinWidth(900);
        stage.setMinHeight(680);
        stage.setResizable(true);
        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    public static void abrirAtividade(String fxml) throws IOException {
        atividadeAtual = fxml;
        registroParaEditar = null;
        setRoot(fxml);
    }

    public static void mostrarRegistros(String fxml) throws IOException {
        atividadeAtual = fxml;
        registroParaEditar = null;
        setRoot("registros");
    }

    public static void voltarAoFormulario() throws IOException {
        registroParaEditar = null;
        setRoot(atividadeAtual);
    }

    public static void editarRegistro(Object registro) throws IOException {
        registroParaEditar = registro;
        setRoot(atividadeAtual);
    }

    public static String getAtividadeAtual() {
        return atividadeAtual;
    }

    public static Object consumirRegistroParaEditar() {
        Object registro = registroParaEditar;
        registroParaEditar = null;
        return registro;
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("view/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

    private void inicializarBanco() {
        try (Connection conexao = Conexao.abrir()) {
            new LojaDeRoupaDAO().criarTabela(conexao);
            new TemperaturaDAO().criarTabela(conexao);
            new CiclismoNaTrilhaDAO().criarTabela(conexao);
            new CompraDescontoDAO().criarTabela(conexao);
            new MascarasAfricanasDAO().criarTabela(conexao);
            new PenteadosDeMangaDAO().criarTabela(conexao);
        } catch (Exception e) {
            throw new RuntimeException("Não foi possível inicializar o banco em " + Conexao.getCaminhoBanco(), e);
        }
    }
}
