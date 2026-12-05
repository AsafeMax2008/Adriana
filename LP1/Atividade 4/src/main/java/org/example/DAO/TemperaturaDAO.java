
package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import org.example.model.Temperatura;

public class TemperaturaDAO {

    public void criarTabela(Connection conexao) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS temperatura (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "ano INTEGER UNIQUE, " +
                "janeiro REAL, " +
                "fevereiro REAL, " +
                "marco REAL, " +
                "abril REAL, " +
                "maio REAL, " +
                "junho REAL, " +
                "julho REAL, " +
                "agosto REAL, " +
                "setembro REAL, " +
                "outubro REAL, " +
                "novembro REAL, " +
                "dezembro REAL)";

        try(PreparedStatement comando = conexao.prepareStatement(sql)){
            comando.executeUpdate();
        }

    }

    public void inserir(Connection conexao, Temperatura temperatura) throws SQLException {

        String sql = "INSERT INTO temperatura " +
                "(ano, janeiro, fevereiro, marco, abril, maio, junho, julho, agosto, setembro, outubro, " +
                "novembro, dezembro) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, temperatura.getAno());

            comando.setDouble(2, temperatura.getTemperatura(0));
            comando.setDouble(3, temperatura.getTemperatura(1));
            comando.setDouble(4, temperatura.getTemperatura(2));
            comando.setDouble(5, temperatura.getTemperatura(3));
            comando.setDouble(6, temperatura.getTemperatura(4));
            comando.setDouble(7, temperatura.getTemperatura(5));
            comando.setDouble(8, temperatura.getTemperatura(6));
            comando.setDouble(9, temperatura.getTemperatura(7));
            comando.setDouble(10, temperatura.getTemperatura(8));
            comando.setDouble(11, temperatura.getTemperatura(9));
            comando.setDouble(12, temperatura.getTemperatura(10));
            comando.setDouble(13, temperatura.getTemperatura(11));

            comando.executeUpdate();
        }
    }

    public ArrayList<Temperatura> listarTodos(Connection conexao) throws SQLException {

        ArrayList<Temperatura> temperatura = new ArrayList<>();
        String sql = "SELECT * FROM temperatura ORDER BY ano";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            ResultSet resultado = comando.executeQuery();
            while (resultado.next()) {
                Temperatura t = new Temperatura();
                t.setAno(resultado.getInt("ano"));

                t.setTemperatura(0, resultado.getDouble("janeiro"));
                t.setTemperatura(1, resultado.getDouble("fevereiro"));
                t.setTemperatura(2, resultado.getDouble("marco"));
                t.setTemperatura(3, resultado.getDouble("abril"));
                t.setTemperatura(4, resultado.getDouble("maio"));
                t.setTemperatura(5, resultado.getDouble("junho"));
                t.setTemperatura(6, resultado.getDouble("julho"));
                t.setTemperatura(7, resultado.getDouble("agosto"));
                t.setTemperatura(8, resultado.getDouble("setembro"));
                t.setTemperatura(9, resultado.getDouble("outubro"));
                t.setTemperatura(10, resultado.getDouble("novembro"));
                t.setTemperatura(11, resultado.getDouble("dezembro"));
                temperatura.add(t);
            }
        }
        return temperatura;
    }

    public Temperatura BuscarPorAno(Connection conexao, int ano) throws SQLException {
        String sql = "SELECT * FROM temperatura WHERE ano = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, ano);
            try (ResultSet resultado = comando.executeQuery()) {
                if  (resultado.next()) {
                    Temperatura t = new Temperatura();

                    t.setAno(resultado.getInt("ano"));

                    t.setTemperatura(0, resultado.getDouble("janeiro"));
                    t.setTemperatura(1, resultado.getDouble("fevereiro"));
                    t.setTemperatura(2, resultado.getDouble("marco"));
                    t.setTemperatura(3, resultado.getDouble("abril"));
                    t.setTemperatura(4, resultado.getDouble("maio"));
                    t.setTemperatura(5, resultado.getDouble("junho"));
                    t.setTemperatura(6, resultado.getDouble("julho"));
                    t.setTemperatura(7, resultado.getDouble("agosto"));
                    t.setTemperatura(8, resultado.getDouble("setembro"));
                    t.setTemperatura(9, resultado.getDouble("outubro"));
                    t.setTemperatura(10, resultado.getDouble("novembro"));
                    t.setTemperatura(11, resultado.getDouble("dezembro"));

                    return t;
                }
            }
        }
        return null;
    }
    
    public boolean atualizar(Connection conexao, int anoOriginal, Temperatura temperatura) throws SQLException {
        String sql = "UPDATE temperatura SET ano = ?, janeiro = ?, fevereiro = ?, marco = ?, abril = ?, maio = ?, " +
                "junho = ?, julho = ?, agosto = ?, setembro = ?, outubro = ?, novembro = ?, dezembro = ? " +
                "WHERE ano = ?";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, temperatura.getAno());
            for (int i = 0; i < 12; i++) {
                comando.setDouble(i + 2, temperatura.getTemperatura(i));
            }
            comando.setInt(14, anoOriginal);
            return comando.executeUpdate() > 0;
        }
    }

    public boolean excluir(Connection conexao, int ano) throws SQLException {
        String sql = "DELETE FROM temperatura WHERE ano = ?";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, ano);
            return comando.executeUpdate() > 0;
        }
    }
}
