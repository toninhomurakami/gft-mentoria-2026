package com.gft.mentoria.etl;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

/**
 * Lê a massa de dados e separa pares/ímpares com Parallel Stream.
 * Saída: processo2/pares.txt e processo2/impares.txt
 */
public class ProcessadorParallelStream {

    private static final Path ARQUIVO_MASSA = Paths.get("massa", "time.txt");
    private static final Path PASTA_PROCESSO = Paths.get("processo2");
    private static final Path ARQUIVO_PARES = PASTA_PROCESSO.resolve("pares.txt");
    private static final Path ARQUIVO_IMPARES = PASTA_PROCESSO.resolve("impares.txt");

    public static void main(String[] args) throws IOException {
        if (!Files.exists(ARQUIVO_MASSA)) {
            System.err.println("Arquivo de massa não encontrado: " + ARQUIVO_MASSA.toAbsolutePath());
            System.err.println("Execute primeiro a classe GeradorMassaDados.");
            return;
        }

        Files.createDirectories(PASTA_PROCESSO);

        System.out.println("=== Processador Parallel Stream ===");
        long inicio = System.currentTimeMillis();
        System.out.println("Início: " + inicio);

        AtomicLong totalPares = new AtomicLong();
        AtomicLong totalImpares = new AtomicLong();

        try (BufferedWriter pares = Files.newBufferedWriter(ARQUIVO_PARES, StandardCharsets.UTF_8);
             BufferedWriter impares = Files.newBufferedWriter(ARQUIVO_IMPARES, StandardCharsets.UTF_8);
             Stream<String> linhas = Files.lines(ARQUIVO_MASSA, StandardCharsets.UTF_8).parallel()) {

            Object lockPares = new Object();
            Object lockImpares = new Object();

            linhas.filter(linha -> !linha.isBlank())
                    .forEach(linha -> {
                        long numero = Long.parseLong(linha.trim());
                        try {
                            if (numero % 2 == 0) {
                                synchronized (lockPares) {
                                    pares.write(linha);
                                    pares.newLine();
                                }
                                totalPares.incrementAndGet();
                            } else {
                                synchronized (lockImpares) {
                                    impares.write(linha);
                                    impares.newLine();
                                }
                                totalImpares.incrementAndGet();
                            }
                        } catch (IOException e) {
                            throw new UncheckedIOException(e);
                        }
                    });
        }

        long fim = System.currentTimeMillis();
        System.out.println("Fim: " + fim);
        System.out.printf("Tempo decorrido: %d ms%n", fim - inicio);
        System.out.printf("Pares: %d | Ímpares: %d%n", totalPares.get(), totalImpares.get());
    }
}
