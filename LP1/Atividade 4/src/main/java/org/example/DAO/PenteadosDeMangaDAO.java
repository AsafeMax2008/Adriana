package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import org.example.model.PenteadosDeManga;

public class PenteadosDeMangaDAO {

    public void criarTabela(Connection conexao) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS penteados_manga (" +
                "nomePenteado TEXT PRIMARY KEY, " +
                "comprimentoCm REAL, " +
                "estilo TEXT, " +
                "nomePersonagem TEXT, " +
                "idade INTEGER, " +
                "penteado TEXT, " +
                "nomeDesenhista TEXT, " +
                "quantidadeDesenhos INTEGER, " +
                "minutosPorDesenho REAL)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.executeUpdate();
        }
    }

    public void inserir(Connection conexao, PenteadosDeManga penteado) throws SQLException {
        String sql = "INSERT INTO penteados_manga " +
                "(nomePenteado, comprimentoCm, estilo, nomePersonagem, idade, penteado, nomeDesenhista, quantidadeDesenhos, minutosPorDesenho) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, penteado.getNomePenteado());
            comando.setDouble(2, penteado.getComprimentoCm());
            comando.setString(3, penteado.getEstilo());
            comando.setString(4, penteado.getNomePersonagem());
            comando.setInt(5, penteado.getIdade());
            comando.setString(6, penteado.getPenteado());
            comando.setString(7, penteado.getNomeDesenhista());
            comando.setInt(8, penteado.getQuantidadeDesenhos());
            comando.setDouble(9, penteado.getMinutosPorDesenho());
            comando.executeUpdate();
        }
    }

    public ArrayList<PenteadosDeManga> listarTodos(Connection conexao) throws SQLException {
        ArrayList<PenteadosDeManga> penteados = new ArrayList<>();
        String sql = "SELECT * FROM penteados_manga ORDER BY nomePenteado";

        try (PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {
            while (resultado.next()) {
                PenteadosDeManga penteado = new PenteadosDeManga(
                        resultado.getString("nomePenteado"),
                        resultado.getDouble("comprimentoCm"),
                        resultado.getString("estilo"),
                        resultado.getString("nomePersonagem"),
                        resultado.getInt("idade"),
                        resultado.getString("penteado"),
                        resultado.getString("nomeDesenhista"),
                        resultado.getInt("quantidadeDesenhos"),
                        resultado.getDouble("minutosPorDesenho")
                );
                penteados.add(penteado);
            }
        }
        return penteados;
    }

    public PenteadosDeManga buscarPorNome(Connection conexao, String nomePenteado) throws SQLException {
        String sql = "SELECT * FROM penteados_manga WHERE nomePenteado = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, nomePenteado);
            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return new PenteadosDeManga(
                            resultado.getString("nomePenteado"),
                            resultado.getDouble("comprimentoCm"),
                            resultado.getString("estilo"),
                            resultado.getString("nomePersonagem"),
                            resultado.getInt("idade"),
                            resultado.getString("penteado"),
                            resultado.getString("nomeDesenhista"),
                            resultado.getInt("quantidadeDesenhos"),
                            resultado.getDouble("minutosPorDesenho")
                    );
                }
            }
        }
        return null;
    }

    public boolean atualizar(Connection conexao, String nomeOriginal, PenteadosDeManga penteado) throws SQLException {
        String sql = "UPDATE penteados_manga SET nomePenteado = ?, comprimentoCm = ?, estilo = ?, " +
                "nomePersonagem = ?, idade = ?, penteado = ?, nomeDesenhista = ?, quantidadeDesenhos = ?, " +
                "minutosPorDesenho = ? WHERE nomePenteado = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, penteado.getNomePenteado());
            comando.setDouble(2, penteado.getComprimentoCm());
            comando.setString(3, penteado.getEstilo());
            comando.setString(4, penteado.getNomePersonagem());
            comando.setInt(5, penteado.getIdade());
            comando.setString(6, penteado.getPenteado());
            comando.setString(7, penteado.getNomeDesenhista());
            comando.setInt(8, penteado.getQuantidadeDesenhos());
            comando.setDouble(9, penteado.getMinutosPorDesenho());
            comando.setString(10, nomeOriginal);
            return comando.executeUpdate() > 0;
        }
    }

    public boolean excluir(Connection conexao, String nomePenteado) throws SQLException {
        String sql = "DELETE FROM penteados_manga WHERE nomePenteado = ?";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, nomePenteado);
            return comando.executeUpdate() > 0;
        }
    }
}
