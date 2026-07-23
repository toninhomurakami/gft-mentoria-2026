package com.gft.mentoria.etl;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Orquestra a limpeza, geração da massa e execução de todos os processadores.
 */
public class ExecutarTudo {

    private static final Path[] PASTAS = {
            Paths.get("massa"),
            Paths.get("processo1"),
            Paths.get("processo2"),
            Paths.get("processo3"),
            Paths.get("processo4")
    };

    public static void main(String[] args) throws Exception {
        System.out.println("========================================");
        System.out.println("  ETL - Execução completa do pipeline");
        System.out.println("========================================");

        limparArquivos();

        long inicioGeral = System.currentTimeMillis();
        System.out.println("\nInício geral: " + inicioGeral);

        System.out.println("\n--- 1/5 Gerando massa de dados ---");
        GeradorMassaDados.main(args);

        System.out.println("\n--- 2/5 ProcessadorTradicional ---");
        ProcessadorTradicional.main(args);

        System.out.println("\n--- 3/5 ProcessadorParallelStream ---");
        ProcessadorParallelStream.main(args);

        System.out.println("\n--- 4/5 ProcessadorThreads ---");
        ProcessadorThreads.main(args);

        System.out.println("\n--- 5/5 ProcessadorVirtualThreads ---");
        ProcessadorVirtualThreads.main(args);

        long fimGeral = System.currentTimeMillis();
        long decorrido = fimGeral - inicioGeral;

        System.out.println("\n========================================");
        System.out.println("Fim geral: " + fimGeral);
        System.out.printf("Tempo total de execução: %d ms (%.2f s)%n", decorrido, decorrido / 1000.0);
        System.out.println("========================================");
    }

    private static void limparArquivos() throws IOException {
        System.out.println("\nLimpando arquivos das pastas massa e processos...");

        for (Path pasta : PASTAS) {
            Files.createDirectories(pasta);
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(pasta)) {
                for (Path arquivo : stream) {
                    if (Files.isRegularFile(arquivo) && arquivo.getFileName().toString().endsWith(".txt")) {
                        Files.delete(arquivo);
                        System.out.println("  Removido: " + arquivo);
                    }
                }
            }
        }

        System.out.println("Limpeza concluída.");
    }
}
