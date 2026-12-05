package org.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static Path localizarBanco() {
        Path atual = Paths.get(System.getProperty("user.dir"), "atividade.db").toAbsolutePath();
        if (Files.exists(atual)) {
            return atual;
        }

        Path projeto = Paths.get(System.getProperty("user.dir"), "Atividade 4", "atividade.db").toAbsolutePath();
        if (Files.exists(projeto)) {
            return projeto;
        }

        return atual;
    }

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:" + localizarBanco());
    }

    public static String getCaminhoBanco() {
        return localizarBanco().toString();
    }
}
