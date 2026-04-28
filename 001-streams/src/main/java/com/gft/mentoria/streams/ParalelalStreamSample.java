package com.gft.mentoria.streams;

import java.time.Duration;
import java.time.Instant;
import java.util.stream.IntStream;

public class ParalelalStreamSample {

    public static void main(String[] args) {
        int tamanho = 10_000_000; // 10 milhões

        // 1. Sequential
        Instant inicio = Instant.now();
        long somaSeq = IntStream.rangeClosed(1, tamanho)
                .map(n -> n * n)
                .sum();
        Instant fim = Instant.now();
        long tempoSeq = Duration.between(inicio, fim).toMillis();
        System.out.println("Sequential: " + Duration.between(inicio, fim).toMillis() + "ms");

        // 2. Parallel Stream
        inicio = Instant.now();
        long somaPar = IntStream.rangeClosed(1, tamanho)
                .parallel()  // Torna o stream paralelo
                .map(n -> n * n)
                .sum();
        fim = Instant.now();
        long tempoPar = Duration.between(inicio, fim).toMillis();
        System.out.printf("2. Parallel Stream:   %d ms (resultado: %d)%n", tempoPar, somaPar);

        // 3. For Loop tradicional
        inicio = Instant.now();
        long somaLoop = 0;
        for (int i = 1; i <= tamanho; i++) {
            somaLoop += (long) i * i;  // Cast para long para evitar overflow
        }
        fim = Instant.now();
        long tempoLoop = Duration.between(inicio, fim).toMillis();
        System.out.printf("3. For Loop:           %d ms (resultado: %d)%n", tempoLoop, somaLoop);

        // Validação dos resultados (todos devem ser iguais)
        System.out.println("\n--- Validação ---");
        System.out.printf("Resultados iguais? %b%n",
                (somaSeq == somaPar && somaPar == somaLoop));

        // Análise de performance
        System.out.println("\n--- Análise de Performance ---");
        System.out.printf("Parallel é %.1fx mais rápido que Sequential%n",
                (double) tempoSeq / tempoPar);
        System.out.printf("Parallel é %.1fx mais rápido que For Loop%n",
                (double) tempoLoop / tempoPar);
        System.out.printf("Sequencial vs For Loop: %.1fx%n",
                (double) tempoSeq / tempoLoop);
    }
}
