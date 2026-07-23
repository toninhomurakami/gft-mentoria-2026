package com.gft.mentoria.etl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Lê a massa de dados e separa pares/ímpares com estrutura tradicional (while).
 * Saída: processo1/pares.txt e processo1/impares.txt
 */
public class ProcessadorTradicional {

    private static final Path ARQUIVO_MASSA = Paths.get("massa", "time.txt");
    private static final Path PASTA_PROCESSO = Paths.get("processo1");
    private static final Path ARQUIVO_PARES = PASTA_PROCESSO.resolve("pares.txt");
    private static final Path ARQUIVO_IMPARES = PASTA_PROCESSO.resolve("impares.txt");

    public static void main(String[] args) throws IOException {
        if (!Files.exists(ARQUIVO_MASSA)) {
            System.err.println("Arquivo de massa não encontrado: " + ARQUIVO_MASSA.toAbsolutePath());
            System.err.println("Execute primeiro a classe GeradorMassaDados.");
            return;
        }

        Files.createDirectories(PASTA_PROCESSO);

        System.out.println("=== Processador Tradicional (for/while) ===");
        long inicio = System.currentTimeMillis();
        System.out.println("Início: " + inicio);

        long totalPares = 0L;
        long totalImpares = 0L;

        try (BufferedReader reader = Files.newBufferedReader(ARQUIVO_MASSA, StandardCharsets.UTF_8);
             BufferedWriter pares = Files.newBufferedWriter(ARQUIVO_PARES, StandardCharsets.UTF_8);
             BufferedWriter impares = Files.newBufferedWriter(ARQUIVO_IMPARES, StandardCharsets.UTF_8)) {

            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank()) {
                    continue;
                }

                long numero = Long.parseLong(linha.trim());
                if (numero % 2 == 0) {
                    pares.write(linha);
                    pares.newLine();
                    totalPares++;
                } else {
                    impares.write(linha);
                    impares.newLine();
                    totalImpares++;
                }
            }
        }

        long fim = System.currentTimeMillis();
        System.out.println("Fim: " + fim);
        System.out.printf("Tempo decorrido: %d ms%n", fim - inicio);
        System.out.printf("Pares: %d | Ímpares: %d%n", totalPares, totalImpares);
    }
}
