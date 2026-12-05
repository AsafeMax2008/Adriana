package org.example;

import javafx.event.ActionEvent;
import org.example.model.CiclismoNaTrilha;
import org.example.model.CompraDesconto;
import org.example.model.LojaDeRoupas;
import org.example.model.MascarasAfricanas;
import org.example.model.PenteadosDeManga;
import org.example.model.Temperatura;
import org.junit.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class ApplicationContractTest {

    private static final String FXML_NAMESPACE = "http://javafx.com/fxml/1";

    @Test
    public void fxmlIdsEHandlersCorrespondemAosControllers() throws Exception {
        List<String> telas = Arrays.asList(
                "menu.fxml", "lojaderoupas.fxml", "ciclismonatrilha.fxml", "compra.fxml",
                "temperatura.fxml", "mascarasafricanas.fxml", "penteadosdemanga.fxml", "registros.fxml");

        for (String tela : telas) {
            try (InputStream recurso = getClass().getResourceAsStream("/org/example/view/" + tela)) {
                assertNotNull("FXML ausente: " + tela, recurso);
                DocumentBuilderFactory fabrica = DocumentBuilderFactory.newInstance();
                fabrica.setNamespaceAware(true);
                Document documento = fabrica.newDocumentBuilder().parse(
                        new InputSource(new InputStreamReader(recurso, StandardCharsets.UTF_8)));
                Element raiz = documento.getDocumentElement();
                Class<?> controller = Class.forName(raiz.getAttributeNS(FXML_NAMESPACE, "controller"));

                NodeList elementos = documento.getElementsByTagName("*");
                for (int i = 0; i < elementos.getLength(); i++) {
                    Element elemento = (Element) elementos.item(i);
                    String id = elemento.getAttributeNS(FXML_NAMESPACE, "id");
                    if (!id.isEmpty()) {
                        assertNotNull(tela + " aponta para fx:id inexistente: " + id,
                                controller.getDeclaredField(id));
                    }

                    String acao = elemento.getAttribute("onAction");
                    if (!acao.isEmpty()) {
                        assertTrue("Handler inválido em " + tela + ": " + acao,
                                acao.startsWith("#"));
                        controller.getDeclaredMethod(acao.substring(1), ActionEvent.class);
                    }
                }
            }
        }
    }

    @Test
    public void bancoConfiguradoContemTodasAsTabelasEColunasEsperadas() throws Exception {
        assertTrue("Banco não encontrado: " + Conexao.getCaminhoBanco(),
                java.nio.file.Files.exists(java.nio.file.Paths.get(Conexao.getCaminhoBanco())));

        Map<String, List<String>> colunasEsperadas = new LinkedHashMap<>();
        colunasEsperadas.put("loja_roupas", Arrays.asList("nome", "cidade", "funcionarios", "corTerno",
                "tamanho", "preco", "alturaCm", "corManequim", "roupa"));
        colunasEsperadas.put("temperatura", Arrays.asList("id", "ano", "janeiro", "fevereiro", "marco",
                "abril", "maio", "junho", "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"));
        colunasEsperadas.put("ciclismo_trilha", Arrays.asList("nomeCiclista", "idade", "velocidadeMedia",
                "marca", "numeroMarchas", "marchaAtual", "nomeTrilha", "comprimentoKm", "dificuldade"));
        colunasEsperadas.put("compra_desconto", Arrays.asList("id", "arroz", "feijao", "oleo", "acucar",
                "cafe", "macarrao", "farinha", "fuba", "molho", "sal"));
        colunasEsperadas.put("mascaras_africanas", Arrays.asList("nome", "origem", "material", "alturaCm",
                "aldeia", "anosDeOficio", "titulo", "numeroMascaras", "precoIngresso"));
        colunasEsperadas.put("penteados_manga", Arrays.asList("nomePenteado", "comprimentoCm", "estilo",
                "nomePersonagem", "idade", "penteado", "nomeDesenhista", "quantidadeDesenhos", "minutosPorDesenho"));

        try (Connection conexao = Conexao.abrir()) {
            for (Map.Entry<String, List<String>> tabela : colunasEsperadas.entrySet()) {
                List<String> colunasEncontradas = new ArrayList<>();
                try (Statement comando = conexao.createStatement();
                     ResultSet resultado = comando.executeQuery("PRAGMA table_info('" + tabela.getKey() + "')")) {
                    while (resultado.next()) {
                        colunasEncontradas.add(resultado.getString("name"));
                    }
                }
                assertEquals("Colunas incorretas na tabela " + tabela.getKey(),
                        tabela.getValue(), colunasEncontradas);
            }
        }
    }

    @Test
    public void calculosOriginaisContinuamCorretos() {
        LojaDeRoupas loja = new LojaDeRoupas("Loja", "Cidade", 5, "Azul", "M",
                120.0, 180.0, "Preto", "Camisa");
        assertEquals(2500.0, loja.calcularFolha(500.0), 0.001);
        assertEquals(108.0, loja.aplicarDesconto(10.0), 0.001);
        assertEquals(40.0, loja.calcularParcela(3), 0.001);

        CiclismoNaTrilha ciclismo = new CiclismoNaTrilha("Ana", 25, 20.0, "Caloi",
                21, 3, "Trilha", 12.0, "Média");
        assertEquals(40.0, ciclismo.pedalar(2.0), 0.001);
        assertEquals(0.5, ciclismo.calcularTempo(10.0), 0.001);
        assertEquals(0.6, ciclismo.calcularTempoEstimado(20.0), 0.001);
        assertTrue(ciclismo.ehLonga());

        MascarasAfricanas mascara = new MascarasAfricanas("Gana", "Madeira", 45.0,
                "Ama", "Aldeia", 20, "Exposição", 10, 5.0);
        assertTrue(mascara.ehGrande());
        assertEquals(13, mascara.adicionarMascaras(3));
        assertEquals(50.0, mascara.calcularReceita(10), 0.001);

        PenteadosDeManga penteado = new PenteadosDeManga("Franja", 12.0, "Repicado",
                "Kenji", 17, "Repicado", "Mika", 10, 30.0);
        assertTrue(penteado.ehCurto());
        assertEquals(8.0, penteado.cortar(4.0), 0.001);
        assertEquals(5.0, penteado.calcularTempoTotal(), 0.001);

        Temperatura temperatura = new Temperatura();
        for (int mes = 0; mes < 12; mes++) {
            temperatura.setTemperatura(mes, 20.0);
        }
        assertEquals(20.0, temperatura.getMedia(), 0.001);
        assertEquals("Temperatura agradável", temperatura.classificarMes(0));

        CompraDesconto compra = new CompraDesconto();
        for (int item = 0; item < 10; item++) {
            compra.setPreco(item, 15.0);
        }
        assertEquals(150.0, compra.getSubtotal(), 0.001);
        assertEquals(15.0, compra.getDesconto(), 0.001);
        assertEquals(135.0, compra.getTotal(), 0.001);
    }
}
