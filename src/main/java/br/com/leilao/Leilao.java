package br.com.leilao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Leilao {
    private String descricao;
    private List<Lance> lances = new ArrayList<>();
    private static final int MAXIMO_LANCES_POR_USUARIO = 5;

    public Leilao(String descricao) {
        this.descricao = descricao;
    }

    public void propoe(Lance lance) {
        // --- NOVA REGRA ADICIONADA AQUI ---
        // Se o lance for nulo, simplesmente ignora e não faz mais nada.
        if (lance == null) {
            return;
        }
        // ------------------------------------

        if (lances.isEmpty() || podeDarLance(lance.getUsuario(), lance.getValor())) {
            lances.add(lance);
        }
    }

    private boolean podeDarLance(Usuario usuario, double valor) {
        return !isUltimoLanceDoMesmoUsuario(usuario) &&
                !excedeuLimiteDeLances(usuario) &&
                isValorDoLanceValido(valor);
    }

    private boolean isValorDoLanceValido(double valor) {
        return valor > ultimoLance().getValor();
    }

    private boolean isUltimoLanceDoMesmoUsuario(Usuario usuario) {
        return ultimoLance().getUsuario().equals(usuario);
    }

    private boolean excedeuLimiteDeLances(Usuario usuario) {
        return totalDeLancesDo(usuario) >= MAXIMO_LANCES_POR_USUARIO;
    }

    private long totalDeLancesDo(Usuario usuario) {
        return lances.stream()
                .filter(l -> l.getUsuario().equals(usuario))
                .count();
    }

    private Lance ultimoLance() {
        if (lances.isEmpty()) {
            // Retornar um lance com valor 0 se a lista estiver vazia
            // simplifica a lógica em 'isValorDoLanceValido'.
            return new Lance(new Usuario(""), 0);
        }
        return lances.get(lances.size() - 1);
    }

    public List<Lance> getLances() {
        // Retornar uma cópia não modificável da lista é uma boa prática
        // para evitar que código externo altere a lista de lances.
        return Collections.unmodifiableList(lances);
    }
}