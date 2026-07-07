package com.gft.mentoria.primitive;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/**
 * Demonstra as diferenças entre STREAMS DE OBJETOS (com boxing) e STREAMS
 * PRIMITIVOS (IntStream, LongStream, DoubleStream).
 *
 * Boxing/Unboxing:
 *  - Stream<Integer> guarda OBJETOS Integer. Cada operação aritmética exige
 *    unboxing (Integer -> int) e reboxing (int -> Integer), gerando lixo e custo.
 *  - IntStream/LongStream/DoubleStream trabalham direto com o tipo primitivo,
 *    sem esse custo, e ainda oferecem métodos numéricos prontos (sum, average,
 *    max, min, summaryStatistics...) que o Stream<T> genérico não tem.
 *
 * Regra prática: ao lidar com números, prefira os streams primitivos.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class PrimitiveStreamSample {

    public static void main(String[] args) {
        PrimitiveStreamSample sample = new PrimitiveStreamSample();
        sample.metodosNumericosProntos();
        sample.evitandoBoxingComMapToInt();
        sample.longStreamParaValoresGrandes();
        sample.estatisticasDeUmaVez();
        sample.rangeVsRangeClosed();
    }

    /**
     * IntStream já oferece sum/average/max/min sem precisar de reduce manual.
     * Um Stream<Integer> teria que fazer mapToInt ou reduce para o mesmo efeito.
     */
    void metodosNumericosProntos() {
        System.out.println("===== métodos numéricos prontos (IntStream) =====");
        int soma = IntStream.rangeClosed(1, 10).sum();
        double media = IntStream.rangeClosed(1, 10).average().orElse(0);
        int max = IntStream.rangeClosed(1, 10).max().orElseThrow();

        System.out.println("Soma de 1..10:   " + soma);
        System.out.println("Média de 1..10:  " + media);
        System.out.println("Máximo de 1..10: " + max);
        System.out.println();
    }

    /**
     * mapToInt converte um Stream<Objeto> em IntStream, evitando o boxing durante
     * a soma. É o caminho recomendado quando partimos de uma lista de objetos.
     */
    void evitandoBoxingComMapToInt() {
        System.out.println("===== mapToInt: da lista de objetos ao IntStream =====");
        List<String> palavras = List.of("Java", "Stream", "Primitive", "Boxing");

        // Sem primitivo: Stream<Integer> (cada length vira um Integer -> boxing).
        int totalComBoxing = palavras.stream()
                .map(String::length)      // Stream<Integer>
                .reduce(0, Integer::sum); // unboxing a cada soma

        // Com primitivo: IntStream (sem boxing).
        int totalSemBoxing = palavras.stream()
                .mapToInt(String::length) // IntStream
                .sum();

        System.out.println("Total de caracteres (com boxing): " + totalComBoxing);
        System.out.println("Total de caracteres (sem boxing): " + totalSemBoxing);
        System.out.println();
    }

    /**
     * LongStream: quando os valores (ou a soma) podem ultrapassar o limite do int,
     * use long para evitar overflow.
     */
    void longStreamParaValoresGrandes() {
        System.out.println("===== LongStream (evitando overflow) =====");
        long somaAteMilhao = LongStream.rangeClosed(1, 1_000_000).sum();
        System.out.println("Soma de 1..1.000.000: " + somaAteMilhao);
        System.out.println("(caberia em int? não: overflow — por isso usamos long)");
        System.out.println();
    }

    /**
     * summaryStatistics: calcula count, sum, min, max e average em uma única
     * passagem pelo stream — exclusivo dos streams primitivos.
     */
    void estatisticasDeUmaVez() {
        System.out.println("===== summaryStatistics (uma única passagem) =====");
        IntSummaryStatistics stats = IntStream.of(4, 8, 15, 16, 23, 42)
                .summaryStatistics();

        System.out.println("Count:   " + stats.getCount());
        System.out.println("Sum:     " + stats.getSum());
        System.out.println("Min:     " + stats.getMin());
        System.out.println("Max:     " + stats.getMax());
        System.out.println("Average: " + stats.getAverage());
        System.out.println();
    }

    /**
     * Detalhe importante ao gerar faixas: range (exclusivo no fim) vs
     * rangeClosed (inclusivo). Para voltar a objetos, usa-se boxed().
     */
    void rangeVsRangeClosed() {
        System.out.println("===== range vs rangeClosed (+ boxed) =====");
        List<Integer> range = IntStream.range(1, 5).boxed().collect(Collectors.toList());       // 1..4
        List<Integer> rangeClosed = IntStream.rangeClosed(1, 5).boxed().collect(Collectors.toList()); // 1..5

        System.out.println("range(1,5):       " + range);
        System.out.println("rangeClosed(1,5): " + rangeClosed);
        System.out.println();
    }
}
