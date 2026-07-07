package com.gft.mentoria.lazy;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Demonstra o CURTO-CIRCUITO (short-circuit) nos Streams.
 *
 * Uma operação é de curto-circuito quando ela pode produzir um resultado sem
 * precisar processar TODOS os elementos do stream. Aliada à avaliação preguiçosa,
 * isso evita trabalho desnecessário e permite operar sobre streams infinitos.
 *
 * Operações de curto-circuito:
 *  - Terminais:     findFirst, findAny, anyMatch, allMatch, noneMatch
 *  - Intermediária: limit
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class ShortCircuitSample {

    public static void main(String[] args) {
        ShortCircuitSample sample = new ShortCircuitSample();
        sample.limitInterrompeInfinito();
        sample.findFirstParaAssimQueAcha();
        sample.anyMatchParaNoPrimeiroVerdadeiro();
        sample.allMatchParaNoPrimeiroFalso();
        sample.comparacaoComSemCurtoCircuito();
    }

    /**
     * limit interrompe a geração assim que atinge a quantidade pedida — por isso
     * conseguimos "limitar" um Stream.iterate infinito.
     */
    void limitInterrompeInfinito() {
        System.out.println("===== limit: curto-circuita stream infinito =====");

        List<Integer> tres = Stream.iterate(0, n -> n + 10)
                .peek(n -> System.out.println("  gerado: " + n))
                .limit(3)
                .toList();

        System.out.println("Coletados: " + tres + " (gerou apenas 3 elementos)");
        System.out.println();
    }

    /**
     * findFirst para de processar assim que encontra o primeiro elemento válido.
     */
    void findFirstParaAssimQueAcha() {
        System.out.println("===== findFirst: para no primeiro que satisfaz =====");

        Optional<Integer> primeiroPar = Stream.of(1, 3, 5, 8, 9, 10, 12)
                .peek(n -> System.out.println("  avaliando: " + n))
                .filter(n -> n % 2 == 0)
                .findFirst();

        System.out.println("Primeiro par: " + primeiroPar.orElseThrow());
        System.out.println("Note que 9, 10 e 12 nem chegaram a ser avaliados.");
        System.out.println();
    }

    /**
     * anyMatch encerra assim que encontra UM elemento que satisfaz o predicado.
     */
    void anyMatchParaNoPrimeiroVerdadeiro() {
        System.out.println("===== anyMatch: para no primeiro verdadeiro =====");

        boolean existeGrande = Stream.of(2, 4, 6, 100, 8, 10)
                .peek(n -> System.out.println("  avaliando: " + n))
                .anyMatch(n -> n > 50);

        System.out.println("Existe algum > 50? " + existeGrande);
        System.out.println("Parou em 100; 8 e 10 não foram avaliados.");
        System.out.println();
    }

    /**
     * allMatch encerra assim que encontra UM elemento que NÃO satisfaz.
     */
    void allMatchParaNoPrimeiroFalso() {
        System.out.println("===== allMatch: para no primeiro falso =====");

        boolean todosPositivos = Stream.of(1, 2, -3, 4, 5)
                .peek(n -> System.out.println("  avaliando: " + n))
                .allMatch(n -> n > 0);

        System.out.println("Todos positivos? " + todosPositivos);
        System.out.println("Parou em -3; 4 e 5 não foram avaliados.");
        System.out.println();
    }

    /**
     * Contraste: uma operação que NÃO é de curto-circuito (count/reduce)
     * precisa percorrer todos os elementos.
     */
    void comparacaoComSemCurtoCircuito() {
        System.out.println("===== contraste: sem curto-circuito percorre tudo =====");

        long total = Stream.of(1, 2, 3, 4, 5)
                .peek(n -> System.out.println("  contando: " + n))
                .filter(n -> n > 0)
                .count();

        System.out.println("Total contado: " + total + " (todos foram avaliados)");
        System.out.println();
    }
}
