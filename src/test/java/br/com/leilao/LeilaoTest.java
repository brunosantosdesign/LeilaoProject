package br.com.leilao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LeilaoTest {

    // --- VARIÁVEIS DE CLASSE ---
    // Declaradas aqui, elas ficam acessíveis para todos os métodos da classe.
    private Leilao leilao;
    private Usuario ana;
    private Usuario bruno;
    private Usuario joao;
    private Usuario maria;


    // --- MÉTODO SETUP ---
    // A anotação @BeforeEach faz com que este método rode ANTES de CADA teste.
    @BeforeEach
    void setUp() {
        // Inicializamos as variáveis aqui para garantir que cada teste comece "do zero".
        this.leilao = new Leilao("Console");
        this.ana = new Usuario("Ana");
        this.bruno = new Usuario("Bruno");
        this.joao = new Usuario("João");
        this.maria = new Usuario("Maria");
    }

    @Test
    void deveAceitarUmUnicoLance() {
        leilao.propoe(new Lance(joao, 2000.0));
        List<Lance> lances = leilao.getLances();
        assertEquals(1, lances.size());
        assertEquals(2000.0, lances.get(0).getValor());
        assertEquals("João", lances.get(0).getUsuario().getNome());
    }

    @Test
    void naoDeveAceitarDoisLancesSeguidosDoMesmoUsuario() {
        leilao.propoe(new Lance(maria, 1000.0));
        leilao.propoe(new Lance(maria, 1100.0)); // deve ser ignorado
        List<Lance> lances = leilao.getLances();
        assertEquals(1, lances.size());
        assertEquals(1000.0, lances.get(0).getValor());
    }

    @Test
    void deveAceitarDoisLancesDeUsuariosDiferentes() {
        leilao.propoe(new Lance(ana, 500.0));
        leilao.propoe(new Lance(bruno, 550.0));
        List<Lance> lances = leilao.getLances();
        assertEquals(2, lances.size());
    }

    // --- TESTE DA ATIVIDADE EXTRA ---

    @Test
    void naoDeveAceitarMaisDeCincoLancesDoMesmoUsuario() {
        // Agora o 'leilao' já existe, pois foi criado no método setUp()
        leilao.propoe(new Lance(ana, 100.0));
        leilao.propoe(new Lance(bruno, 200.0));
        leilao.propoe(new Lance(ana, 300.0));
        leilao.propoe(new Lance(bruno, 400.0));
        leilao.propoe(new Lance(ana, 500.0));
        leilao.propoe(new Lance(bruno, 600.0));
        leilao.propoe(new Lance(ana, 700.0));
        leilao.propoe(new Lance(bruno, 800.0));
        leilao.propoe(new Lance(ana, 900.0)); // 5º lance da Ana
        leilao.propoe(new Lance(bruno, 1000.0));

        // 6º lance da Ana, deve ser ignorado
        leilao.propoe(new Lance(ana, 1100.0));

        List<Lance> lances = leilao.getLances();
        assertEquals(10, lances.size());
        assertEquals(1000.0, lances.get(lances.size() - 1).getValor());
    }

    @Test
    void naoDeveAceitarLanceComValorMenorQueOAnterior() {
        leilao.propoe(new Lance(joao, 500.0));
        leilao.propoe(new Lance(maria, 400.0)); // Valor decrescente, deve ser rejeitado

        assertEquals(1, leilao.getLances().size());
        assertEquals(500.0, leilao.getLances().get(0).getValor());
    }

    @Test
    void naoDeveAceitarLanceComValorIgualAoAnterior() {
        leilao.propoe(new Lance(joao, 500.0));
        leilao.propoe(new Lance(maria, 500.0)); // Valor igual, deve ser rejeitado

        assertEquals(1, leilao.getLances().size());
    }

    @Test
    void deveIgnorarPropostaDeLanceNulo() {
        leilao.propoe(null);
        assertTrue(leilao.getLances().isEmpty());
    }

    @Test
    void getLancesDeveRetornarListaVaziaQuandoNaoHouverLances() {
        assertTrue(leilao.getLances().isEmpty());
    }
}