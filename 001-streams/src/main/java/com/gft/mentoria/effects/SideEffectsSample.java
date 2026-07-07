package com.gft.mentoria.effects;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Demonstra o problema dos SIDE EFFECTS (efeitos colaterais) em Streams.
 *
 * Um "efeito colateral" acontece quando uma lambda, além de calcular seu
 * resultado, modifica algum estado FORA dela (uma lista externa, um contador,
 * um campo do objeto...). Isso é desencorajado em Streams porque:
 *
 *  1. Quebra em execução paralela (condições de corrida / resultados errados).
 *  2. Dificulta a leitura: o resultado "some" para dentro de uma variável externa.
 *  3. Vai contra o estilo funcional/declarativo que os Streams propõem.
 *
 * A regra prática: prefira COLETAR o resultado (collect/toList/reduce) em vez de
 * mutar estado externo dentro de forEach/map/peek.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class SideEffectsSample {

    public static void main(String[] args) {
        SideEffectsSample sample = new SideEffectsSample();
        sample.efeitoColateralRuim();
        sample.formaCorretaComCollect();
        sample.efeitoColateralQuebraEmParalelo();
        sample.formaCorretaEmParalelo();
    }

    /**
     * ANTIPADRÃO: usar forEach para adicionar em uma lista externa.
     * Funciona em sequencial, mas é frágil e não-declarativo.
     */
    void efeitoColateralRuim() {
        System.out.println("===== ANTIPADRÃO: side effect em lista externa =====");
        List<Integer> pares = new ArrayList<>(); // estado mutável externo

        IntStream.rangeClosed(1, 10)
                .filter(n -> n % 2 == 0)
                .forEach(pares::add); // efeito colateral: muta 'pares'

        System.out.println("Pares (via side effect): " + pares);
        System.out.println();
    }

    /**
     * FORMA CORRETA: deixar o próprio Stream produzir a coleção com collect/toList.
     */
    void formaCorretaComCollect() {
        System.out.println("===== CORRETO: coletar o resultado =====");
        List<Integer> pares = IntStream.rangeClosed(1, 10)
                .filter(n -> n % 2 == 0)
                .boxed()
                .toList(); // sem estado externo, sem efeito colateral

        System.out.println("Pares (via toList): " + pares);
        System.out.println();
    }

    /**
     * Por que o side effect é perigoso: em paralelo, mutar estado NÃO sincronizado
     * gera condição de corrida. Usamos AtomicInteger só para provar quantos
     * elementos "escaparam" (o resultado varia entre execuções).
     */
    void efeitoColateralQuebraEmParalelo() {
        System.out.println("===== ANTIPADRÃO: side effect em paralelo (condição de corrida) =====");
        List<Integer> destinoInseguro = new ArrayList<>(); // NÃO é thread-safe
        AtomicInteger tentativasDeAdicao = new AtomicInteger();

        try {
            IntStream.rangeClosed(1, 100_000)
                    .parallel()
                    .forEach(n -> {
                        tentativasDeAdicao.incrementAndGet();
                        destinoInseguro.add(n); // corrida: ArrayList não é thread-safe
                    });
        } catch (RuntimeException e) {
            System.out.println("  Exceção durante a corrida: " + e.getClass().getSimpleName());
        }

        System.out.println("  Tentativas de adição: " + tentativasDeAdicao.get());
        System.out.println("  Tamanho final (esperado 100000): " + destinoInseguro.size()
                + "  <- normalmente ERRADO/instável");
        System.out.println();
    }

    /**
     * FORMA CORRETA em paralelo: sem estado compartilhado; o collect é seguro
     * porque a combinação dos resultados parciais é responsabilidade do coletor.
     */
    void formaCorretaEmParalelo() {
        System.out.println("===== CORRETO: collect é seguro em paralelo =====");
        List<Integer> resultado = IntStream.rangeClosed(1, 100_000)
                .parallel()
                .boxed()
                .collect(Collectors.toList());

        System.out.println("  Tamanho final: " + resultado.size() + "  <- sempre 100000");
        System.out.println();
    }
}
