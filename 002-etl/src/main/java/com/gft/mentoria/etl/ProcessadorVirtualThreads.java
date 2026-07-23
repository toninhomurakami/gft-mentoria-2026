package com.gft.mentoria.etl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Lê a massa de dados e separa pares/ímpares com Virtual Threads (Java 21+).
 * Saída: processo4/pares.txt e processo4/impares.txt
 *
 * Estratégia: uma virtual thread produtora lê o arquivo e virtual threads
 * consumidoras classificam e gravam pares/ímpares de forma concorrente.
 */
public class ProcessadorVirtualThreads {

    private static final Path ARQUIVO_MASSA = Paths.get("massa", "time.txt");
    private static final Path PASTA_PROCESSO = Paths.get("processo4");
    private static final Path ARQUIVO_PARES = PASTA_PROCESSO.resolve("pares.txt");
    private static final Path ARQUIVO_IMPARES = PASTA_PROCESSO.resolve("impares.txt");

    private static final String POISON_PILL = "__FIM__";
    private static final int NUM_CONSUMIDORES = Runtime.getRuntime().availableProcessors() * 4;

    public static void main(String[] args) throws Exception {
        if (!Files.exists(ARQUIVO_MASSA)) {
            System.err.println("Arquivo de massa não encontrado: " + ARQUIVO_MASSA.toAbsolutePath());
            System.err.println("Execute primeiro a classe GeradorMassaDados.");
            return;
        }

        Files.createDirectories(PASTA_PROCESSO);

        System.out.println("=== Processador com Virtual Threads ===");
        System.out.println("Consumidores: " + NUM_CONSUMIDORES);
        long inicio = System.currentTimeMillis();
        System.out.println("Início: " + inicio);

        BlockingQueue<String> fila = new LinkedBlockingQueue<>(10_000);
        AtomicLong totalPares = new AtomicLong();
        AtomicLong totalImpares = new AtomicLong();

        try (BufferedWriter pares = Files.newBufferedWriter(ARQUIVO_PARES, StandardCharsets.UTF_8);
             BufferedWriter impares = Files.newBufferedWriter(ARQUIVO_IMPARES, StandardCharsets.UTF_8)) {

            Object lockPares = new Object();
            Object lockImpares = new Object();

            Thread produtora = Thread.ofVirtual().name("produtora-vt").unstarted(() -> {
                try (BufferedReader reader = Files.newBufferedReader(ARQUIVO_MASSA, StandardCharsets.UTF_8)) {
                    String linha;
                    while ((linha = reader.readLine()) != null) {
                        if (!linha.isBlank()) {
                            fila.put(linha);
                        }
                    }
                    for (int i = 0; i < NUM_CONSUMIDORES; i++) {
                        fila.put(POISON_PILL);
                    }
                } catch (IOException | InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Erro na virtual thread produtora", e);
                }
            });

            Thread[] consumidoras = new Thread[NUM_CONSUMIDORES];
            for (int i = 0; i < NUM_CONSUMIDORES; i++) {
                final int indice = i;
                consumidoras[i] = Thread.ofVirtual().name("consumidora-vt-" + indice).unstarted(() -> {
                    try {
                        while (true) {
                            String linha = fila.take();
                            if (POISON_PILL.equals(linha)) {
                                break;
                            }

                            long numero = Long.parseLong(linha.trim());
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
                        }
                    } catch (IOException | InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Erro na virtual thread consumidora", e);
                    }
                });
            }

            produtora.start();
            for (Thread consumidora : consumidoras) {
                consumidora.start();
            }

            produtora.join();
            for (Thread consumidora : consumidoras) {
                consumidora.join();
            }
        }

        long fim = System.currentTimeMillis();
        System.out.println("Fim: " + fim);
        System.out.printf("Tempo decorrido: %d ms%n", fim - inicio);
        System.out.printf("Pares: %d | Ímpares: %d%n", totalPares.get(), totalImpares.get());
    }
}
