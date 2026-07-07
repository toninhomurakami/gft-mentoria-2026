package com.gft.mentoria.parallel;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.stream.IntStream;

/**
 * Introdução ao parallelStream.
 *
 * Um stream paralelo divide os dados em pedaços, processa-os em várias threads
 * (por padrão no ForkJoinPool.commonPool) e depois combina os resultados. Isso
 * PODE acelerar tarefas pesadas em máquinas com múltiplos núcleos — mas não é
 * "grátis": há custo de particionar, agendar threads e combinar.
 *
 * Formas de obter um stream paralelo:
 *  - colecao.parallelStream()
 *  - streamExistente.parallel()
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class ParallelStreamSample {

    public static void main(String[] args) {
        ParallelStreamSample sample = new ParallelStreamSample();
        sample.mostrarNucleosEThreads();
        sample.duasFormasDeParalelizar();
        sample.compararTempoTarefaPesada();
    }

    /** Quantos núcleos temos e quais threads o pool comum utiliza. */
    void mostrarNucleosEThreads() {
        System.out.println("===== ambiente de execução =====");
        System.out.println("Núcleos disponíveis: " + Runtime.getRuntime().availableProcessors());

        System.out.println("Threads que processam o stream paralelo:");
        IntStream.rangeClosed(1, 8)
                .parallel()
                .forEach(n -> System.out.println("  valor " + n
                        + " processado por " + Thread.currentThread().getName()));
        System.out.println();
    }

    /** Duas maneiras equivalentes de criar um stream paralelo. */
    void duasFormasDeParalelizar() {
        System.out.println("===== duas formas de paralelizar =====");
        List<Integer> numeros = List.of(1, 2, 3, 4, 5);

        long via1 = numeros.parallelStream().count();          // a partir da coleção
        long via2 = numeros.stream().parallel().count();       // convertendo um stream

        System.out.println("parallelStream().count() = " + via1);
        System.out.println("stream().parallel().count() = " + via2);
        System.out.println();
    }

    /**
     * Paralelismo compensa quando o trabalho por elemento é pesado. Aqui simulamos
     * um cálculo custoso para tornar a diferença perceptível.
     */
    void compararTempoTarefaPesada() {
        System.out.println("===== sequencial vs paralelo (tarefa pesada) =====");
        int qtde = 20;

        Instant inicio = Instant.now();
        long seq = IntStream.rangeClosed(1, qtde)
                .mapToLong(this::tarefaPesada)
                .sum();
        long tempoSeq = Duration.between(inicio, Instant.now()).toMillis();

        inicio = Instant.now();
        long par = IntStream.rangeClosed(1, qtde)
                .parallel()
                .mapToLong(this::tarefaPesada)
                .sum();
        long tempoPar = Duration.between(inicio, Instant.now()).toMillis();

        System.out.printf("Sequencial: %4d ms (resultado: %d)%n", tempoSeq, seq);
        System.out.printf("Paralelo:   %4d ms (resultado: %d)%n", tempoPar, par);
        System.out.println("Resultados iguais? " + (seq == par));
        System.out.println();
    }

    /** Simula processamento custoso (~50ms) por elemento. */
    private long tarefaPesada(int n) {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return (long) n * n;
    }
}
