package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import org.example.model.CompraDesconto;

public class CompraDescontoDAO {

    public void criarTabela(Connection conexao) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS compra_desconto (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "arroz REAL, feijao REAL, oleo REAL, acucar REAL, cafe REAL, " +
                "macarrao REAL, farinha REAL, fuba REAL, molho REAL, sal REAL)";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.executeUpdate();
        }
    }

    public void inserir(Connection conexao, CompraDesconto compra) throws SQLException {
        String sql = "INSERT INTO compra_desconto " +
                "(arroz, feijao, oleo, acucar, cafe, macarrao, farinha, fuba, molho, sal) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            comando.setDouble(1, compra.getPreco(0));
            comando.setDouble(2, compra.getPreco(1));
            comando.setDouble(3, compra.getPreco(2));
            comando.setDouble(4, compra.getPreco(3));
            comando.setDouble(5, compra.getPreco(4));
            comando.setDouble(6, compra.getPreco(5));
            comando.setDouble(7, compra.getPreco(6));
            comando.setDouble(8, compra.getPreco(7));
            comando.setDouble(9, compra.getPreco(8));
            comando.setDouble(10, compra.getPreco(9));
            comando.executeUpdate();
            try (ResultSet chaves = comando.getGeneratedKeys()) {
                if (chaves.next()) {
                    compra.setId(chaves.getInt(1));
                }
            }
        }
    }

    public ArrayList<CompraDesconto> listarTodos(Connection conexao) throws SQLException {
        ArrayList<CompraDesconto> compras = new ArrayList<>();
        String sql = "SELECT * FROM compra_desconto ORDER BY id";

        try (PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {
            while (resultado.next()) {
                CompraDesconto compra = new CompraDesconto();
                compra.setId(resultado.getInt("id"));
                compra.setPreco(0, resultado.getDouble("arroz"));
                compra.setPreco(1, resultado.getDouble("feijao"));
                compra.setPreco(2, resultado.getDouble("oleo"));
                compra.setPreco(3, resultado.getDouble("acucar"));
                compra.setPreco(4, resultado.getDouble("cafe"));
                compra.setPreco(5, resultado.getDouble("macarrao"));
                compra.setPreco(6, resultado.getDouble("farinha"));
                compra.setPreco(7, resultado.getDouble("fuba"));
                compra.setPreco(8, resultado.getDouble("molho"));
                compra.setPreco(9, resultado.getDouble("sal"));
                compras.add(compra);
            }
        }
        return compras;
    }

    public CompraDesconto buscarPorId(Connection conexao, int id) throws SQLException {
        String sql = "SELECT * FROM compra_desconto WHERE id = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, id);
            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    CompraDesconto compra = new CompraDesconto();
                    compra.setId(resultado.getInt("id"));
                    compra.setPreco(0, resultado.getDouble("arroz"));
                    compra.setPreco(1, resultado.getDouble("feijao"));
                    compra.setPreco(2, resultado.getDouble("oleo"));
                    compra.setPreco(3, resultado.getDouble("acucar"));
                    compra.setPreco(4, resultado.getDouble("cafe"));
                    compra.setPreco(5, resultado.getDouble("macarrao"));
                    compra.setPreco(6, resultado.getDouble("farinha"));
                    compra.setPreco(7, resultado.getDouble("fuba"));
                    compra.setPreco(8, resultado.getDouble("molho"));
                    compra.setPreco(9, resultado.getDouble("sal"));
                    return compra;
                }
            }
        }
        return null;
    }

    public boolean atualizar(Connection conexao, int id, CompraDesconto compra) throws SQLException {
        String sql = "UPDATE compra_desconto SET arroz = ?, feijao = ?, oleo = ?, acucar = ?, cafe = ?, " +
                "macarrao = ?, farinha = ?, fuba = ?, molho = ?, sal = ? WHERE id = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setDouble(1, compra.getPreco(0));
            comando.setDouble(2, compra.getPreco(1));
            comando.setDouble(3, compra.getPreco(2));
            comando.setDouble(4, compra.getPreco(3));
            comando.setDouble(5, compra.getPreco(4));
            comando.setDouble(6, compra.getPreco(5));
            comando.setDouble(7, compra.getPreco(6));
            comando.setDouble(8, compra.getPreco(7));
            comando.setDouble(9, compra.getPreco(8));
            comando.setDouble(10, compra.getPreco(9));
            comando.setInt(11, id);
            return comando.executeUpdate() > 0;
        }
    }

    public boolean excluir(Connection conexao, int id) throws SQLException {
        String sql = "DELETE FROM compra_desconto WHERE id = ?";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, id);
            return comando.executeUpdate() > 0;
        }
    }
}
