package org.example.DAO;

import org.example.model.CiclismoNaTrilha;
import org.example.model.CompraDesconto;
import org.example.model.LojaDeRoupas;
import org.example.model.MascarasAfricanas;
import org.example.model.PenteadosDeManga;
import org.example.model.Temperatura;
import org.example.controller.Util;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static org.junit.Assert.*;

public class DAOCrudTest {

    private Path arquivoBanco;
    private Connection conexao;

    @Before
    public void abrirBancoTemporario() throws Exception {
        arquivoBanco = Files.createTempFile("atividade4-", ".db");
        conexao = DriverManager.getConnection("jdbc:sqlite:" + arquivoBanco.toAbsolutePath());
    }

    @After
    public void fecharBancoTemporario() throws Exception {
        if (conexao != null && !conexao.isClosed()) {
            conexao.close();
        }
        if (arquivoBanco != null) {
            Files.deleteIfExists(arquivoBanco);
        }
    }

    @Test
    public void lojaExecutaCrud() throws Exception {
        LojaDeRoupaDAO dao = new LojaDeRoupaDAO();
        dao.criarTabela(conexao);
        LojaDeRoupas original = loja("Loja A", "Sao Jose");
        dao.inserir(conexao, original);

        assertEquals(1, dao.listarTodos(conexao).size());
        LojaDeRoupas encontrada = dao.buscarPorNome(conexao, "Loja A");
        assertEquals("Sao Jose", encontrada.getCidade());
        assertEquals(5, encontrada.getFuncionarios());
        assertEquals("Azul", encontrada.getCorTerno());
        assertEquals("M", encontrada.getTamanho());
        assertEquals(100.0, encontrada.getPreco(), 0.001);
        assertEquals(180.0, encontrada.getAlturaCm(), 0.001);
        assertEquals("Preto", encontrada.getCorManequim());
        assertEquals("Camisa", encontrada.getRoupa());
        assertTrue(dao.atualizar(conexao, "Loja A", loja("Loja B", "Taubate")));
        assertNull(dao.buscarPorNome(conexao, "Loja A"));
        assertEquals("Taubate", dao.buscarPorNome(conexao, "Loja B").getCidade());
        assertTrue(dao.excluir(conexao, "Loja B"));
        assertNull(dao.buscarPorNome(conexao, "Loja B"));
    }

    @Test
    public void temperaturaExecutaCrud() throws Exception {
        TemperaturaDAO dao = new TemperaturaDAO();
        dao.criarTabela(conexao);
        Temperatura original = temperatura(2024, 20.0);
        dao.inserir(conexao, original);

        assertEquals(1, dao.listarTodos(conexao).size());
        Temperatura encontrada = dao.BuscarPorAno(conexao, 2024);
        for (int i = 0; i < 12; i++) {
            assertEquals(20.0, encontrada.getTemperatura(i), 0.001);
        }
        assertTrue(dao.atualizar(conexao, 2024, temperatura(2025, 23.0)));
        assertNull(dao.BuscarPorAno(conexao, 2024));
        assertEquals(23.0, dao.BuscarPorAno(conexao, 2025).getTemperatura(0), 0.001);
        assertTrue(dao.excluir(conexao, 2025));
        assertNull(dao.BuscarPorAno(conexao, 2025));
    }

    @Test
    public void ciclismoExecutaCrud() throws Exception {
        CiclismoNaTrilhaDAO dao = new CiclismoNaTrilhaDAO();
        dao.criarTabela(conexao);
        dao.inserir(conexao, ciclismo("Ana", "Trilha A"));

        assertEquals(1, dao.listarTodos(conexao).size());
        CiclismoNaTrilha encontrado = dao.buscarPorNome(conexao, "Ana");
        assertEquals(25, encontrado.getIdade());
        assertEquals(20.0, encontrado.getVelocidadeMedia(), 0.001);
        assertEquals("Caloi", encontrado.getMarca());
        assertEquals(21, encontrado.getNumeroMarchas());
        assertEquals(3, encontrado.getMarchaAtual());
        assertEquals("Trilha A", encontrado.getNomeTrilha());
        assertEquals(12.0, encontrado.getComprimentoKm(), 0.001);
        assertEquals("Media", encontrado.getDificuldade());
        assertTrue(dao.atualizar(conexao, "Ana", ciclismo("Bea", "Trilha B")));
        assertNull(dao.buscarPorNome(conexao, "Ana"));
        assertEquals("Trilha B", dao.buscarPorNome(conexao, "Bea").getNomeTrilha());
        assertTrue(dao.excluir(conexao, "Bea"));
        assertNull(dao.buscarPorNome(conexao, "Bea"));
    }

    @Test
    public void compraExecutaCrudERecuperaIdGerado() throws Exception {
        CompraDescontoDAO dao = new CompraDescontoDAO();
        dao.criarTabela(conexao);
        CompraDesconto original = compra(10.0);
        dao.inserir(conexao, original);

        assertTrue(original.getId() > 0);
        assertEquals(1, dao.listarTodos(conexao).size());
        CompraDesconto encontrada = dao.buscarPorId(conexao, original.getId());
        assertEquals(original.getId(), encontrada.getId());
        for (int i = 0; i < 10; i++) {
            assertEquals(10.0, encontrada.getPreco(i), 0.001);
        }
        assertTrue(dao.atualizar(conexao, original.getId(), compra(20.0)));
        assertEquals(20.0, dao.buscarPorId(conexao, original.getId()).getPreco(0), 0.001);
        assertTrue(dao.excluir(conexao, original.getId()));
        assertNull(dao.buscarPorId(conexao, original.getId()));
    }

    @Test
    public void mascarasExecutaCrud() throws Exception {
        MascarasAfricanasDAO dao = new MascarasAfricanasDAO();
        dao.criarTabela(conexao);
        dao.inserir(conexao, mascara("Kwame", "Madeira"));

        assertEquals(1, dao.listarTodos(conexao).size());
        MascarasAfricanas encontrada = dao.buscarPorNome(conexao, "Kwame");
        assertEquals("Gana", encontrada.getOrigem());
        assertEquals("Madeira", encontrada.getMaterial());
        assertEquals(45.0, encontrada.getAlturaCm(), 0.001);
        assertEquals("Aldeia", encontrada.getAldeia());
        assertEquals(20, encontrada.getAnosDeOficio());
        assertEquals("Exposicao", encontrada.getTitulo());
        assertEquals(10, encontrada.getNumeroMascaras());
        assertEquals(5.0, encontrada.getPrecoIngresso(), 0.001);
        assertTrue(dao.atualizar(conexao, "Kwame", mascara("Ama", "Bronze")));
        assertNull(dao.buscarPorNome(conexao, "Kwame"));
        assertEquals("Bronze", dao.buscarPorNome(conexao, "Ama").getMaterial());
        assertTrue(dao.excluir(conexao, "Ama"));
        assertNull(dao.buscarPorNome(conexao, "Ama"));
    }

    @Test
    public void penteadosExecutaCrud() throws Exception {
        PenteadosDeMangaDAO dao = new PenteadosDeMangaDAO();
        dao.criarTabela(conexao);
        dao.inserir(conexao, penteado("Franja A", "Repicado"));

        assertEquals(1, dao.listarTodos(conexao).size());
        PenteadosDeManga encontrado = dao.buscarPorNome(conexao, "Franja A");
        assertEquals(12.0, encontrado.getComprimentoCm(), 0.001);
        assertEquals("Repicado", encontrado.getEstilo());
        assertEquals("Personagem", encontrado.getNomePersonagem());
        assertEquals(18, encontrado.getIdade());
        assertEquals("Repicado", encontrado.getPenteado());
        assertEquals("Desenhista", encontrado.getNomeDesenhista());
        assertEquals(10, encontrado.getQuantidadeDesenhos());
        assertEquals(30.0, encontrado.getMinutosPorDesenho(), 0.001);
        assertTrue(dao.atualizar(conexao, "Franja A", penteado("Franja B", "Ondulado")));
        assertNull(dao.buscarPorNome(conexao, "Franja A"));
        assertEquals("Ondulado", dao.buscarPorNome(conexao, "Franja B").getEstilo());
        assertTrue(dao.excluir(conexao, "Franja B"));
        assertNull(dao.buscarPorNome(conexao, "Franja B"));
    }

    @Test
    public void compraContinuaDisponivelAposReabrirBanco() throws Exception {
        CompraDescontoDAO dao = new CompraDescontoDAO();
        dao.criarTabela(conexao);
        CompraDesconto compra = compra(15.0);
        dao.inserir(conexao, compra);
        conexao.close();

        try (Connection conexaoReaberta = DriverManager.getConnection("jdbc:sqlite:" + arquivoBanco.toAbsolutePath())) {
            CompraDesconto recuperada = dao.buscarPorId(conexaoReaberta, compra.getId());
            assertNotNull(recuperada);
            assertEquals(15.0, recuperada.getPreco(0), 0.001);
        }
    }

    @Test
    public void todosOsRegistrosContinuamDisponiveisAposReabrirBanco() throws Exception {
        LojaDeRoupaDAO lojaDao = new LojaDeRoupaDAO();
        TemperaturaDAO temperaturaDao = new TemperaturaDAO();
        CiclismoNaTrilhaDAO ciclismoDao = new CiclismoNaTrilhaDAO();
        CompraDescontoDAO compraDao = new CompraDescontoDAO();
        MascarasAfricanasDAO mascaraDao = new MascarasAfricanasDAO();
        PenteadosDeMangaDAO penteadoDao = new PenteadosDeMangaDAO();

        lojaDao.criarTabela(conexao);
        temperaturaDao.criarTabela(conexao);
        ciclismoDao.criarTabela(conexao);
        compraDao.criarTabela(conexao);
        mascaraDao.criarTabela(conexao);
        penteadoDao.criarTabela(conexao);

        LojaDeRoupas loja = loja("Loja persistida", "Cidade");
        Temperatura temperatura = temperatura(2040, 19.0);
        CiclismoNaTrilha ciclismo = ciclismo("Ciclista persistido", "Trilha");
        CompraDesconto compra = compra(8.0);
        MascarasAfricanas mascara = mascara("Artesã persistida", "Madeira");
        PenteadosDeManga penteado = penteado("Penteado persistido", "Ondulado");

        lojaDao.inserir(conexao, loja);
        temperaturaDao.inserir(conexao, temperatura);
        ciclismoDao.inserir(conexao, ciclismo);
        compraDao.inserir(conexao, compra);
        mascaraDao.inserir(conexao, mascara);
        penteadoDao.inserir(conexao, penteado);

        conexao.close();
        try (Connection conexaoReaberta = DriverManager.getConnection("jdbc:sqlite:" + arquivoBanco.toAbsolutePath())) {
            assertNotNull(lojaDao.buscarPorNome(conexaoReaberta, loja.getNome()));
            assertNotNull(temperaturaDao.BuscarPorAno(conexaoReaberta, temperatura.getAno()));
            assertNotNull(ciclismoDao.buscarPorNome(conexaoReaberta, ciclismo.getNomeCiclista()));
            assertNotNull(compraDao.buscarPorId(conexaoReaberta, compra.getId()));
            assertNotNull(mascaraDao.buscarPorNome(conexaoReaberta, mascara.getNome()));
            assertNotNull(penteadoDao.buscarPorNome(conexaoReaberta, penteado.getNomePenteado()));
        }
    }

    @Test
    public void todosOsDaosCriamSuasTabelas() throws Exception {
        new LojaDeRoupaDAO().criarTabela(conexao);
        new TemperaturaDAO().criarTabela(conexao);
        new CiclismoNaTrilhaDAO().criarTabela(conexao);
        new CompraDescontoDAO().criarTabela(conexao);
        new MascarasAfricanasDAO().criarTabela(conexao);
        new PenteadosDeMangaDAO().criarTabela(conexao);

        try (java.sql.PreparedStatement comando = conexao.prepareStatement(
                "SELECT COUNT(*) FROM sqlite_master WHERE type = 'table' AND name IN " +
                        "('loja_roupas', 'temperatura', 'ciclismo_trilha', 'compra_desconto', " +
                        "'mascaras_africanas', 'penteados_manga')");
             java.sql.ResultSet resultado = comando.executeQuery()) {
            assertTrue(resultado.next());
            assertEquals(6, resultado.getInt(1));
        }
    }

    @Test
    public void identificadoresNaturaisImpedemRegistrosDuplicados() throws Exception {
        LojaDeRoupaDAO lojaDao = new LojaDeRoupaDAO();
        lojaDao.criarTabela(conexao);
        lojaDao.inserir(conexao, loja("Unica", "Sao Jose"));
        assertThrows(SQLException.class, () -> lojaDao.inserir(conexao, loja("Unica", "Taubate")));

        TemperaturaDAO temperaturaDao = new TemperaturaDAO();
        temperaturaDao.criarTabela(conexao);
        temperaturaDao.inserir(conexao, temperatura(2026, 20.0));
        assertThrows(SQLException.class, () -> temperaturaDao.inserir(conexao, temperatura(2026, 21.0)));

        CiclismoNaTrilhaDAO ciclismoDao = new CiclismoNaTrilhaDAO();
        ciclismoDao.criarTabela(conexao);
        ciclismoDao.inserir(conexao, ciclismo("Ana", "Trilha A"));
        assertThrows(SQLException.class, () -> ciclismoDao.inserir(conexao, ciclismo("Ana", "Trilha B")));

        MascarasAfricanasDAO mascaraDao = new MascarasAfricanasDAO();
        mascaraDao.criarTabela(conexao);
        mascaraDao.inserir(conexao, mascara("Kwame", "Madeira"));
        assertThrows(SQLException.class, () -> mascaraDao.inserir(conexao, mascara("Kwame", "Bronze")));

        PenteadosDeMangaDAO penteadoDao = new PenteadosDeMangaDAO();
        penteadoDao.criarTabela(conexao);
        penteadoDao.inserir(conexao, penteado("Franja", "Repicado"));
        assertThrows(SQLException.class, () -> penteadoDao.inserir(conexao, penteado("Franja", "Ondulado")));
    }

    @Test
    public void validacaoRejeitaCamposVaziosENumerosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> Util.obrigatorio("  ", "Nome"));
        assertThrows(IllegalArgumentException.class, () -> Util.inteiro("abc", "Ano"));
        assertThrows(IllegalArgumentException.class, () -> Util.decimal("NaN", "Temperatura"));
        assertThrows(IllegalArgumentException.class, () -> Util.decimal("Infinity", "Temperatura"));
        assertEquals(2026, Util.inteiro(" 2026 ", "Ano"));
        assertEquals(12.5, Util.decimal("12.5", "Temperatura"), 0.001);
    }

    private LojaDeRoupas loja(String nome, String cidade) {
        return new LojaDeRoupas(nome, cidade, 5, "Azul", "M", 100.0, 180.0, "Preto", "Camisa");
    }

    private Temperatura temperatura(int ano, double valor) {
        Temperatura temperatura = new Temperatura();
        temperatura.setAno(ano);
        for (int i = 0; i < 12; i++) {
            temperatura.setTemperatura(i, valor);
        }
        return temperatura;
    }

    private CiclismoNaTrilha ciclismo(String nome, String trilha) {
        return new CiclismoNaTrilha(nome, 25, 20.0, "Caloi", 21, 3, trilha, 12.0, "Media");
    }

    private CompraDesconto compra(double preco) {
        CompraDesconto compra = new CompraDesconto();
        for (int i = 0; i < 10; i++) {
            compra.setPreco(i, preco);
        }
        return compra;
    }

    private MascarasAfricanas mascara(String nome, String material) {
        return new MascarasAfricanas("Gana", material, 45.0, nome, "Aldeia", 20,
                "Exposicao", 10, 5.0);
    }

    private PenteadosDeManga penteado(String nome, String estilo) {
        return new PenteadosDeManga(nome, 12.0, estilo, "Personagem", 18,
                estilo, "Desenhista", 10, 30.0);
    }
}
