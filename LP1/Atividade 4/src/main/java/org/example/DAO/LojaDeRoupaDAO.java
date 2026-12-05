
package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.example.model.LojaDeRoupas;

public class LojaDeRoupaDAO {

    // 1. Criar tabela
    public void criarTabela(Connection conexao) throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS loja_roupas (" +
                "nome TEXT PRIMARY KEY, " +
                "cidade TEXT, " +
                "funcionarios INTEGER, " +
                "corTerno TEXT, " +
                "tamanho TEXT, " +
                "preco REAL, " +
                "alturaCm REAL, " +
                "corManequim TEXT, " +
                "roupa TEXT)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.executeUpdate();
        }
    }

    // 2. Inserir loja
    public void inserir(Connection conexao, LojaDeRoupas loja) throws SQLException {

        String sql = "INSERT INTO loja_roupas " +
                "(nome, cidade, funcionarios, corTerno, tamanho, preco, alturaCm, corManequim, roupa) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, loja.getNome());
            comando.setString(2, loja.getCidade());
            comando.setInt(3, loja.getFuncionarios());
            comando.setString(4, loja.getCorTerno());
            comando.setString(5, loja.getTamanho());
            comando.setDouble(6, loja.getPreco());
            comando.setDouble(7, loja.getAlturaCm());
            comando.setString(8, loja.getCorManequim());
            comando.setString(9, loja.getRoupa());

            comando.executeUpdate();
        }
    }

    // 3. Listar todas as lojas
    public ArrayList<LojaDeRoupas> listarTodos(Connection conexao) throws SQLException {

        ArrayList<LojaDeRoupas> lojas = new ArrayList<>();

        String sql = "SELECT * FROM loja_roupas";

        try (PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                String nome = resultado.getString("nome");
                String cidade = resultado.getString("cidade");
                int funcionarios = resultado.getInt("funcionarios");
                String corTerno = resultado.getString("corTerno");
                String tamanho = resultado.getString("tamanho");
                double preco = resultado.getDouble("preco");
                double alturaCm = resultado.getDouble("alturaCm");
                String corManequim = resultado.getString("corManequim");
                String roupa = resultado.getString("roupa");

                LojaDeRoupas loja = new LojaDeRoupas(
                        nome, cidade, funcionarios, corTerno,
                        tamanho, preco, alturaCm, corManequim, roupa
                );

                lojas.add(loja);
            }
        }

        return lojas;
    }

    // 4. Buscar loja pelo nome
    public LojaDeRoupas buscarPorNome(Connection conexao, String nomeBusca) throws SQLException {

        String sql = "SELECT * FROM loja_roupas WHERE nome = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, nomeBusca);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    String nome = resultado.getString("nome");
                    String cidade = resultado.getString("cidade");
                    int funcionarios = resultado.getInt("funcionarios");
                    String corTerno = resultado.getString("corTerno");
                    String tamanho = resultado.getString("tamanho");
                    double preco = resultado.getDouble("preco");
                    double alturaCm = resultado.getDouble("alturaCm");
                    String corManequim = resultado.getString("corManequim");
                    String roupa = resultado.getString("roupa");

                    return new LojaDeRoupas(
                            nome, cidade, funcionarios, corTerno,
                            tamanho, preco, alturaCm, corManequim, roupa
                    );
                }
            }
        }

        return null;
    }

    // 5. Atualizar loja
    public boolean atualizar(Connection conexao, String nomeOriginal, LojaDeRoupas loja)
            throws SQLException {

        String sql = "UPDATE loja_roupas SET " +
                "nome = ?, cidade = ?, funcionarios = ?, corTerno = ?, " +
                "tamanho = ?, preco = ?, alturaCm = ?, corManequim = ?, roupa = ? " +
                "WHERE nome = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, loja.getNome());
            comando.setString(2, loja.getCidade());
            comando.setInt(3, loja.getFuncionarios());
            comando.setString(4, loja.getCorTerno());
            comando.setString(5, loja.getTamanho());
            comando.setDouble(6, loja.getPreco());
            comando.setDouble(7, loja.getAlturaCm());
            comando.setString(8, loja.getCorManequim());
            comando.setString(9, loja.getRoupa());
            comando.setString(10, nomeOriginal);

            return comando.executeUpdate() > 0;
        }
    }

    // 6. Excluir loja
    public boolean excluir(Connection conexao, String nome) throws SQLException {

        String sql = "DELETE FROM loja_roupas WHERE nome = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, nome);

            return comando.executeUpdate() > 0;
        }
    }
}
