package org.example;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class TesteConexao {
    public static void main(String[] args) {

        try (Connection conexao = Conexao.abrir()) {
            try (PreparedStatement comando = conexao.prepareStatement("SELECT 1")) {
                comando.executeQuery();
            }
            System.out.println("Conectado com sucesso em " + Conexao.getCaminhoBanco());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}