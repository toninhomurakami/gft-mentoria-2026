package com.gft.mentoria.primitive;

import java.time.Duration;
import java.time.Instant;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * Compara o CUSTO do boxing medindo o tempo de uma soma grande de duas formas:
 *
 *  - Stream<Long>  (com boxing):  cada valor é um objeto Long; a soma faz
 *    unboxing + reboxing a cada passo, além de pressionar o Garbage Collector.
 *  - LongStream    (primitivo):   opera direto sobre long, sem alocar objetos.
 *
 * O objetivo é PEDAGÓGICO: mostrar de forma tangível por que os streams
 * primitivos existem. Os números exatos variam por máquina/JIT, mas o primitivo
 * é consistentemente mais rápido e aloca muito menos memória.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class BoxingPerformanceSample {

    private static final long N = 50_000_000L; // 50 milhões

    public static void main(String[] args) {
        System.out.println("Somando de 1 até " + N + " de duas formas...\n");

        // Aquecimento simples para reduzir o efeito do JIT na primeira execução.
        somaComBoxing(1_000_000L);
        somaPrimitiva(1_000_000L);

        long comBoxing = medir("Stream<Long> (COM boxing)", () -> somaComBoxing(N));
        long primitiva = medir("LongStream   (primitivo)  ", () -> somaPrimitiva(N));

        System.out.println();
        if (primitiva > 0) {
            System.out.printf("O stream primitivo foi ~%.1fx mais rápido.%n",
                    (double) comBoxing / primitiva);
        }
        System.out.println("(Além do tempo, o primitivo evita criar milhões de objetos Long.)");
    }

    /** Soma usando objetos Long (boxing/unboxing em cada elemento). */
    private static long somaComBoxing(long ate) {
        return Stream.iterate(1L, n -> n + 1)
                .limit(ate)
                .reduce(0L, Long::sum); // Long -> long -> Long a cada soma
    }

    /** Soma usando LongStream primitivo (sem boxing). */
    private static long somaPrimitiva(long ate) {
        return LongStream.rangeClosed(1, ate).sum();
    }

    /** Executa a operação, imprime e retorna o tempo em milissegundos. */
    private static long medir(String rotulo, java.util.function.LongSupplier operacao) {
        Instant inicio = Instant.now();
        long resultado = operacao.getAsLong();
        long ms = Duration.between(inicio, Instant.now()).toMillis();
        System.out.printf("%s: %5d ms  (resultado: %d)%n", rotulo, ms, resultado);
        return ms;
    }
}
