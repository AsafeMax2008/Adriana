package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import org.example.model.MascarasAfricanas;

public class MascarasAfricanasDAO {

    public void criarTabela(Connection conexao) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS mascaras_africanas (" +
                "nome TEXT PRIMARY KEY, " +
                "origem TEXT, " +
                "material TEXT, " +
                "alturaCm REAL, " +
                "aldeia TEXT, " +
                "anosDeOficio INTEGER, " +
                "titulo TEXT, " +
                "numeroMascaras INTEGER, " +
                "precoIngresso REAL)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.executeUpdate();
        }
    }

    public void inserir(Connection conexao, MascarasAfricanas mascara) throws SQLException {
        String sql = "INSERT INTO mascaras_africanas " +
                "(nome, origem, material, alturaCm, aldeia, anosDeOficio, titulo, numeroMascaras, precoIngresso) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, mascara.getNome());
            comando.setString(2, mascara.getOrigem());
            comando.setString(3, mascara.getMaterial());
            comando.setDouble(4, mascara.getAlturaCm());
            comando.setString(5, mascara.getAldeia());
            comando.setInt(6, mascara.getAnosDeOficio());
            comando.setString(7, mascara.getTitulo());
            comando.setInt(8, mascara.getNumeroMascaras());
            comando.setDouble(9, mascara.getPrecoIngresso());
            comando.executeUpdate();
        }
    }

    public ArrayList<MascarasAfricanas> listarTodos(Connection conexao) throws SQLException {
        ArrayList<MascarasAfricanas> mascaras = new ArrayList<>();
        String sql = "SELECT * FROM mascaras_africanas ORDER BY nome";

        try (PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {
            while (resultado.next()) {
                MascarasAfricanas mascara = new MascarasAfricanas(
                        resultado.getString("origem"),
                        resultado.getString("material"),
                        resultado.getDouble("alturaCm"),
                        resultado.getString("nome"),
                        resultado.getString("aldeia"),
                        resultado.getInt("anosDeOficio"),
                        resultado.getString("titulo"),
                        resultado.getInt("numeroMascaras"),
                        resultado.getDouble("precoIngresso")
                );
                mascaras.add(mascara);
            }
        }
        return mascaras;
    }

    public MascarasAfricanas buscarPorNome(Connection conexao, String nome) throws SQLException {
        String sql = "SELECT * FROM mascaras_africanas WHERE nome = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, nome);
            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return new MascarasAfricanas(
                            resultado.getString("origem"),
                            resultado.getString("material"),
                            resultado.getDouble("alturaCm"),
                            resultado.getString("nome"),
                            resultado.getString("aldeia"),
                            resultado.getInt("anosDeOficio"),
                            resultado.getString("titulo"),
                            resultado.getInt("numeroMascaras"),
                            resultado.getDouble("precoIngresso")
                    );
                }
            }
        }
        return null;
    }

    public boolean atualizar(Connection conexao, String nomeOriginal, MascarasAfricanas mascara) throws SQLException {
        String sql = "UPDATE mascaras_africanas SET nome = ?, origem = ?, material = ?, alturaCm = ?, " +
                "aldeia = ?, anosDeOficio = ?, titulo = ?, numeroMascaras = ?, precoIngresso = ? WHERE nome = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, mascara.getNome());
            comando.setString(2, mascara.getOrigem());
            comando.setString(3, mascara.getMaterial());
            comando.setDouble(4, mascara.getAlturaCm());
            comando.setString(5, mascara.getAldeia());
            comando.setInt(6, mascara.getAnosDeOficio());
            comando.setString(7, mascara.getTitulo());
            comando.setInt(8, mascara.getNumeroMascaras());
            comando.setDouble(9, mascara.getPrecoIngresso());
            comando.setString(10, nomeOriginal);
            return comando.executeUpdate() > 0;
        }
    }

    public boolean excluir(Connection conexao, String nome) throws SQLException {
        String sql = "DELETE FROM mascaras_africanas WHERE nome = ?";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, nome);
            return comando.executeUpdate() > 0;
        }
    }
}
