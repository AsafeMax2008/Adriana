package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import org.example.model.CiclismoNaTrilha;

public class CiclismoNaTrilhaDAO {

    public void criarTabela(Connection conexao) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS ciclismo_trilha (" +
                "nomeCiclista TEXT PRIMARY KEY, " +
                "idade INTEGER, " +
                "velocidadeMedia REAL, " +
                "marca TEXT, " +
                "numeroMarchas INTEGER, " +
                "marchaAtual INTEGER, " +
                "nomeTrilha TEXT, " +
                "comprimentoKm REAL, " +
                "dificuldade TEXT)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.executeUpdate();
        }
    }

    public void inserir(Connection conexao, CiclismoNaTrilha ciclismo) throws SQLException {
        String sql = "INSERT INTO ciclismo_trilha " +
                "(nomeCiclista, idade, velocidadeMedia, marca, numeroMarchas, marchaAtual, nomeTrilha, comprimentoKm, dificuldade) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, ciclismo.getNomeCiclista());
            comando.setInt(2, ciclismo.getIdade());
            comando.setDouble(3, ciclismo.getVelocidadeMedia());
            comando.setString(4, ciclismo.getMarca());
            comando.setInt(5, ciclismo.getNumeroMarchas());
            comando.setInt(6, ciclismo.getMarchaAtual());
            comando.setString(7, ciclismo.getNomeTrilha());
            comando.setDouble(8, ciclismo.getComprimentoKm());
            comando.setString(9, ciclismo.getDificuldade());
            comando.executeUpdate();
        }
    }

    public ArrayList<CiclismoNaTrilha> listarTodos(Connection conexao) throws SQLException {
        ArrayList<CiclismoNaTrilha> ciclistas = new ArrayList<>();
        String sql = "SELECT * FROM ciclismo_trilha ORDER BY nomeCiclista";

        try (PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {
            while (resultado.next()) {
                CiclismoNaTrilha ciclismo = new CiclismoNaTrilha(
                        resultado.getString("nomeCiclista"),
                        resultado.getInt("idade"),
                        resultado.getDouble("velocidadeMedia"),
                        resultado.getString("marca"),
                        resultado.getInt("numeroMarchas"),
                        resultado.getInt("marchaAtual"),
                        resultado.getString("nomeTrilha"),
                        resultado.getDouble("comprimentoKm"),
                        resultado.getString("dificuldade")
                );
                ciclistas.add(ciclismo);
            }
        }
        return ciclistas;
    }

    public CiclismoNaTrilha buscarPorNome(Connection conexao, String nomeCiclista) throws SQLException {
        String sql = "SELECT * FROM ciclismo_trilha WHERE nomeCiclista = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, nomeCiclista);
            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return new CiclismoNaTrilha(
                            resultado.getString("nomeCiclista"),
                            resultado.getInt("idade"),
                            resultado.getDouble("velocidadeMedia"),
                            resultado.getString("marca"),
                            resultado.getInt("numeroMarchas"),
                            resultado.getInt("marchaAtual"),
                            resultado.getString("nomeTrilha"),
                            resultado.getDouble("comprimentoKm"),
                            resultado.getString("dificuldade")
                    );
                }
            }
        }
        return null;
    }

    public boolean atualizar(Connection conexao, String nomeOriginal, CiclismoNaTrilha ciclismo) throws SQLException {
        String sql = "UPDATE ciclismo_trilha SET nomeCiclista = ?, idade = ?, velocidadeMedia = ?, marca = ?, " +
                "numeroMarchas = ?, marchaAtual = ?, nomeTrilha = ?, comprimentoKm = ?, dificuldade = ? " +
                "WHERE nomeCiclista = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, ciclismo.getNomeCiclista());
            comando.setInt(2, ciclismo.getIdade());
            comando.setDouble(3, ciclismo.getVelocidadeMedia());
            comando.setString(4, ciclismo.getMarca());
            comando.setInt(5, ciclismo.getNumeroMarchas());
            comando.setInt(6, ciclismo.getMarchaAtual());
            comando.setString(7, ciclismo.getNomeTrilha());
            comando.setDouble(8, ciclismo.getComprimentoKm());
            comando.setString(9, ciclismo.getDificuldade());
            comando.setString(10, nomeOriginal);
            return comando.executeUpdate() > 0;
        }
    }

    public boolean excluir(Connection conexao, String nomeCiclista) throws SQLException {
        String sql = "DELETE FROM ciclismo_trilha WHERE nomeCiclista = ?";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, nomeCiclista);
            return comando.executeUpdate() > 0;
        }
    }
}
