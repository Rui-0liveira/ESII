package org.example;

import org.example.interfaces.IParser;
import org.example.models.FatorEmissao;
import org.example.models.HO;
import org.example.models.TC;
import org.example.models.TO;
import org.example.services.Importer;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Testes da classe {@link Importer} para os cenários TC073 a TC084.
 */
public class ImporterTest {

    // Header e linhas reais do CSV
    private static final String HEADER_VALIDO = "TCId;TCNome;TCDescricao;idTCE;nomeTCE;tipoTCE;modoTransporte;distancia;carga;tipoVeiculo;tipoCombustivel;fatorCarga;fatorRetornoVazio;consumoEnergia;fatorProdutividade;fatorTipo;fatorValor";
    private static final String LINHA_TO_VALIDA = "001;Transporte Rodoviário Portugal-Espanha;Entrega internacional;001;Camiao Euro6;TO;RODOVIARIO;350;20000;CAMIAO_TIR;DIESEL;0.85;0.10;32;1.0;WTT;0.45";
    private static final String LINHA_TO_VALIDA2 = "001;Transporte Rodoviário Portugal-Espanha;Entrega internacional;001;Camiao Euro6;TO;RODOVIARIO;350;20000;CAMIAO_TIR;DIESEL;0.85;0.10;32;1.0;TTW;2.10";
    private static final String LINHA_HO_VALIDA = "001;Hub Logístico Madrid;Operações de carga/descarga;02;Hub Madrid;HO;NENHUM;0;0;NENHUM;ELETRICIDADE;1;0;150;0.6;ENERGIA;0.12";
    private static final String LINHA_TO_VALIDA3 = "001;Transporte Marítimo Porto→Roterdão;Contentores;003;Navio Porta-Contentores;TO;MARITIMO;1800;1000000;NAVIO;GASOLINA;0.95;0.05;210;1.8;TTW;3.5";
    private static final String EOF_LITERAL = "EOF";
    private static final String STUB_NAO_SUPORTADO = "Método não suportado no stub.";

    @Rule
    public TemporaryFolder temporaryFolder = new TemporaryFolder();

    private ParserStub parserStub;
    private Importer importer;

    /**
     * Configuração base dos testes.
     */
    @Before
    public void setUp() {
        parserStub = new ParserStub();
        importer = new Importer(parserStub);
    }

    /**
     * TC073: Path válida.
     * Resultado Esperado: Documento importado (parser invocado com sucesso).
     */
    @Test
    public void TC073_loadData_pathValida_documentoImportado() throws Exception {
        Path ficheiro = escreverCsv("cadeia.csv", HEADER_VALIDO, LINHA_TO_VALIDA, LINHA_TO_VALIDA2, LINHA_HO_VALIDA, LINHA_TO_VALIDA3);

        importer.loadData(ficheiro.toString());

        List<String> dados = parserStub.dadosRecebidos;
        boolean importacaoValida = parserStub.foiInvocado
            && dados != null
            && "cadeia".equals(parserStub.nomeRecebido)
            && dados.size() == 4;
        assertTrue("Parser deve ser invocado com os dados esperados", importacaoValida);
    }

    /**
     * TC074: Path válida, estrutura inválida.
     * Resultado Esperado: Lança exceção.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC074_loadData_pathValidaEstruturaInvalida_lancaExcecao() throws Exception {
        Path ficheiro = escreverCsv("estrutura_invalida.csv", HEADER_VALIDO, "linha-sem-delimitadores");
        importer.loadData(ficheiro.toString());
    }

    /**
     * TC075: Path válida, 5 headers, 1 linha.
     * Resultado Esperado: Lança exceção por linhas insuficientes.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC075_loadData_pathValidaSemLinhasDeDados_lancaExcecao() throws Exception {
        Path ficheiro = escreverCsv("sem_dados.csv", HEADER_VALIDO);
        importer.loadData(ficheiro.toString());
    }

    /**
     * TC076: Path nula.
     * Resultado Esperado: Lança NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void TC076_loadData_pathNula_lancaExcecao() {
        importer.loadData(null);
    }

    /**
     * TC077: Path vazia.
     * Resultado Esperado: Lança IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC077_loadData_pathVazia_lancaExcecao() {
        importer.loadData("   ");
    }

    /**
     * TC078: Path inválida.
     * Resultado Esperado: Lança IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC078_loadData_pathInvalida_lancaExcecao() {
        Path inexistente = temporaryFolder.getRoot().toPath().resolve("inexistente.csv");
        importer.loadData(inexistente.toString());
    }

    /**
     * TC079: Path válida, sem headers.
     * Resultado Esperado: Lança exceção.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC079_loadData_pathValidaSemHeaders_lancaExcecao() throws Exception {
        Path ficheiro = escreverCsv("sem_header.csv", LINHA_TO_VALIDA, LINHA_HO_VALIDA);
        importer.loadData(ficheiro.toString());
    }

    /**
     * TC080: Path válida, menos de 5 headers.
     * Resultado Esperado: Lança exceção.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC080_loadData_pathValidaHeadersInsuficientes_lancaExcecao() throws Exception {
        Path ficheiro = escreverCsv("headers_insuficientes.csv", "tipo;id;nome;descricao", LINHA_TO_VALIDA);
        importer.loadData(ficheiro.toString());
    }

    /**
     * TC081: Path válida com extensão diferente de .csv.
     * Resultado Esperado: Lança exceção.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC081_loadData_pathExtensaoErrada_lancaExcecao() throws Exception {
        Path ficheiro = escreverCsv("ficheiro.txt", HEADER_VALIDO, LINHA_TO_VALIDA);
        importer.loadData(ficheiro.toString());
    }

    /**
     * TC082: Ficheiro com tamanho superior a 10 MB.
     * Resultado Esperado: Lança exceção.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC082_loadData_ficheiroMaiorQueLimite_lancaExcecao() throws Exception {
        File ficheiro = temporaryFolder.newFile("ficheiro_grande.csv");
        byte[] conteudo = new byte[(int) (10 * 1024 * 1024 + 1)];
        Arrays.fill(conteudo, (byte) 'A');
        Files.write(ficheiro.toPath(), conteudo);

        importer.loadData(ficheiro.toString());
    }

    /**
     * TC083: Documento termina com EOF.
     * Resultado Esperado: Importação completa com sucesso.
     */
    @Test
    public void TC083_loadData_documentoTerminaEmEOF_importacaoCompleta() throws Exception {
        Path ficheiro = escreverCsv("cadeia_eof.csv", HEADER_VALIDO, LINHA_TO_VALIDA, LINHA_TO_VALIDA2, LINHA_HO_VALIDA, LINHA_TO_VALIDA3, EOF_LITERAL);

        importer.loadData(ficheiro.toString());

        List<String> linhasImportadas = parserStub.dadosRecebidos;
        boolean importacaoCompleta = parserStub.foiInvocado
            && linhasImportadas != null
            && linhasImportadas.size() == 4
            && linhasImportadas.stream().noneMatch(l -> EOF_LITERAL.equalsIgnoreCase(l));
        assertTrue("Documento com EOF deve importar e descartar o marcador", importacaoCompleta);
    }

    /**
     * TC084: Documento com EOF corrompido.
     * Resultado Esperado: Lança exceção.
     */
    @Test(expected = IllegalArgumentException.class)
    public void TC084_loadData_documentoComEOFCorrompido_lancaExcecao() throws Exception {
        Path ficheiro = escreverCsv("cadeia_eof_corrompido.csv", HEADER_VALIDO, LINHA_TO_VALIDA, EOF_LITERAL, LINHA_HO_VALIDA);
        importer.loadData(ficheiro.toString());
    }

    private Path escreverCsv(String nome, String... linhas) throws IOException {
        File file = temporaryFolder.newFile(nome);
        List<String> conteudo = Arrays.asList(linhas);
        Files.write(file.toPath(), conteudo, StandardCharsets.UTF_8);
        return file.toPath();
    }

    private static class ParserStub implements IParser {
        private boolean foiInvocado;
        private List<String> dadosRecebidos;
        private String nomeRecebido;

        @Override
        public void parse(List<String> data, String nome) {
            foiInvocado = true;
            dadosRecebidos = data;
            nomeRecebido = nome;
        }

        @Override
        public TC parseCadeia(List<String> data, String nome) {
            throw new UnsupportedOperationException(STUB_NAO_SUPORTADO);
        }

        @Override
        public TO parseTO(String[] campos) {
            throw new UnsupportedOperationException(STUB_NAO_SUPORTADO);
        }

        @Override
        public HO parseHO(String[] campos) {
            throw new UnsupportedOperationException(STUB_NAO_SUPORTADO);
        }

        @Override
        public FatorEmissao parseFator(String[] campos) {
            throw new UnsupportedOperationException(STUB_NAO_SUPORTADO);
        }
    }
}
