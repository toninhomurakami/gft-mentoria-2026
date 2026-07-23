package com.gft.mentoria.etl;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Gera a massa de dados gravando System.currentTimeMillis()
 * de forma incremental no arquivo massa/time.txt até atingir 100 MB.
 */
public class GeradorMassaDados {

    private static final long TAMANHO_MAXIMO_BYTES = 100L * 1024 * 1024;
    private static final Path ARQUIVO_MASSA = Paths.get("massa", "time.txt");

    public static void main(String[] args) throws IOException {
        Files.createDirectories(ARQUIVO_MASSA.getParent());

        System.out.println("Iniciando geração da massa de dados...");
        long inicio = System.currentTimeMillis();
        long bytesEscritos = 0L;
        long linhas = 0L;

        try (BufferedWriter writer = Files.newBufferedWriter(ARQUIVO_MASSA, StandardCharsets.UTF_8)) {
            while (bytesEscritos < TAMANHO_MAXIMO_BYTES) {
                String linha = System.currentTimeMillis() + System.lineSeparator();
                writer.write(linha);
                bytesEscritos += linha.getBytes(StandardCharsets.UTF_8).length;
                linhas++;

                if (linhas % 1_000_000 == 0) {
                    System.out.printf("Progresso: %.2f MB / 100 MB%n", bytesEscritos / (1024.0 * 1024.0));
                }
            }
        }

        long fim = System.currentTimeMillis();
        long tamanhoFinal = Files.size(ARQUIVO_MASSA);

        System.out.printf("Arquivo gerado: %s%n", ARQUIVO_MASSA.toAbsolutePath());
        System.out.printf("Tamanho final: %.2f MB (%d bytes)%n", tamanhoFinal / (1024.0 * 1024.0), tamanhoFinal);
        System.out.printf("Linhas gravadas: %d%n", linhas);
        System.out.printf("Tempo decorrido: %d ms%n", fim - inicio);
    }
}
