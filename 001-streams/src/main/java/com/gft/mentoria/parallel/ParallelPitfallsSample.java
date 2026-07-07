package com.gft.mentoria.parallel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/**
 * Demonstra as ARMADILHAS do parallelStream e como evitá-las.
 *
 * Paralelizar não é apenas adicionar .parallel(): há riscos reais quando o código
 * não foi pensado para concorrência. Este exemplo cobre:
 *
 *  1. Estado mutável compartilhado -> condição de corrida (resultado errado).
 *  2. Ordem: forEach não garante ordem; forEachOrdered garante (mas custa).
 *  3. Reduções com identidade/associatividade corretas continuam válidas.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class ParallelPitfallsSample {

    public static void main(String[] args) {
        ParallelPitfallsSample sample = new ParallelPitfallsSample();
        sample.armadilhaEstadoCompartilhado();
        sample.solucaoComReduce();
        sample.solucaoThreadSafe();
        sample.ordemForEachVsForEachOrdered();
    }

    /**
     * ARMADILHA: mutar um contador/lista comum sem sincronização em paralelo
     * produz resultados errados e instáveis.
     */
    void armadilhaEstadoCompartilhado() {
        System.out.println("===== armadilha: estado mutável compartilhado =====");
        int[] contadorInseguro = {0}; // compartilhado entre threads

        IntStream.rangeClosed(1, 1_000_000)
                .parallel()
                .forEach(n -> contadorInseguro[0]++); // corrida!

        System.out.println("Contador (esperado 1000000): " + contadorInseguro[0]
                + "  <- normalmente MENOR e instável");
        System.out.println();
    }

    /**
     * SOLUÇÃO 1: usar reduce/sum — o próprio stream combina os parciais com segurança.
     */
    void solucaoComReduce() {
        System.out.println("===== solução: redução (sum) =====");
        long total = IntStream.rangeClosed(1, 1_000_000)
                .parallel()
                .count();
        System.out.println("Contagem correta: " + total);
        System.out.println();
    }

    /**
     * SOLUÇÃO 2: quando realmente precisamos acumular, usar uma estrutura
     * thread-safe (ex.: LongAdder) em vez de um contador comum.
     */
    void solucaoThreadSafe() {
        System.out.println("===== solução: acumulador thread-safe (LongAdder) =====");
        LongAdder somaSegura = new LongAdder();

        LongStream.rangeClosed(1, 1_000_000)
                .parallel()
                .forEach(somaSegura::add);

        System.out.println("Soma segura de 1..1.000.000: " + somaSegura.sum());
        System.out.println();
    }

    /**
     * ORDEM: em paralelo, forEach NÃO garante a ordem de encontro; se a ordem
     * importa, use forEachOrdered (que reintroduz a ordenação, com algum custo).
     */
    void ordemForEachVsForEachOrdered() {
        System.out.println("===== ordem: forEach vs forEachOrdered =====");

        System.out.print("forEach (paralelo, ordem imprevisível): ");
        List<Integer> saidaForEach = new ArrayList<>();
        IntStream.rangeClosed(1, 10)
                .parallel()
                .forEach(n -> { synchronized (saidaForEach) { saidaForEach.add(n); } });
        System.out.println(saidaForEach);

        System.out.print("forEachOrdered (mantém a ordem):        ");
        List<Integer> saidaOrdered = new ArrayList<>();
        IntStream.rangeClosed(1, 10)
                .parallel()
                .forEachOrdered(saidaOrdered::add);
        System.out.println(saidaOrdered);
        System.out.println();
    }
}
