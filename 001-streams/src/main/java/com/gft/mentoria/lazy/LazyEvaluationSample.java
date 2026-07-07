package com.gft.mentoria.lazy;

import java.util.List;
import java.util.stream.Stream;

/**
 * Demonstra a AVALIAÇÃO PREGUIÇOSA (lazy evaluation) dos Streams.
 *
 * Conceito central:
 *  - Operações INTERMEDIÁRIAS (filter, map, peek, sorted, limit...) são "preguiçosas":
 *    elas apenas MONTAM o pipeline, mas não processam nada.
 *  - Nada é executado até que uma operação TERMINAL (forEach, toList, count,
 *    reduce, findFirst...) seja chamada.
 *  - Quando o terminal roda, cada elemento percorre o pipeline INTEIRO, um de cada
 *    vez (processamento vertical / "elemento por elemento"), e não etapa por etapa.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class LazyEvaluationSample {

    public static void main(String[] args) {
        LazyEvaluationSample sample = new LazyEvaluationSample();
        sample.semTerminalNaoExecuta();
        sample.comTerminalExecuta();
        sample.processamentoElementoPorElemento();
        sample.streamInfinitoSoFuncionaPorLaziness();
    }

    /**
     * Sem operação terminal, o pipeline é montado mas NUNCA executado.
     */
    void semTerminalNaoExecuta() {
        System.out.println("===== 1) Sem terminal: nada executa =====");

        Stream<Integer> pipeline = Stream.of(1, 2, 3, 4)
                .map(n -> {
                    System.out.println("  map executou para: " + n);
                    return n * 2;
                });

        System.out.println("Pipeline montado, mas nenhum 'map executou' apareceu acima.");
        System.out.println("(o Stream " + (pipeline != null ? "existe" : "") + ", só falta o terminal)");
        System.out.println();
    }

    /**
     * Ao adicionar um terminal (toList), o mesmo pipeline finalmente roda.
     */
    void comTerminalExecuta() {
        System.out.println("===== 2) Com terminal: agora executa =====");

        List<Integer> resultado = Stream.of(1, 2, 3, 4)
                .map(n -> {
                    System.out.println("  map executou para: " + n);
                    return n * 2;
                })
                .toList();

        System.out.println("Resultado: " + resultado);
        System.out.println();
    }

    /**
     * Mostra que cada elemento atravessa TODAS as etapas antes do próximo começar.
     * A ordem dos logs revela o processamento vertical (não horizontal).
     */
    void processamentoElementoPorElemento() {
        System.out.println("===== 3) Processamento elemento por elemento =====");

        List<String> resultado = Stream.of("a", "bb", "ccc", "dddd")
                .peek(s -> System.out.println("  [filter?] avaliando: " + s))
                .filter(s -> s.length() % 2 == 1)
                .peek(s -> System.out.println("    [map] transformando: " + s))
                .map(String::toUpperCase)
                .toList();

        System.out.println("Resultado: " + resultado);
        System.out.println("Repare que 'a' percorre filter+map antes de 'bb' começar.");
        System.out.println();
    }

    /**
     * A laziness é o que torna possível trabalhar com streams infinitos:
     * os elementos só são gerados sob demanda, conforme o terminal consome.
     */
    void streamInfinitoSoFuncionaPorLaziness() {
        System.out.println("===== 4) Stream infinito só funciona por ser lazy =====");

        List<Integer> primeirosQuadrados = Stream.iterate(1, n -> n + 1) // infinito
                .map(n -> n * n)
                .limit(5) // consome apenas o necessário
                .toList();

        System.out.println("Primeiros 5 quadrados: " + primeirosQuadrados);
        System.out.println("Sem laziness, gerar infinitos números travaria o programa.");
        System.out.println();
    }
}
