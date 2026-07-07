package com.gft.mentoria.streams;

import java.util.Comparator;
import java.util.List;

/**
 * Demonstra operações intermediárias de deduplicação e ordenação:
 *
 * - distinct: remove elementos duplicados (baseado em equals/hashCode).
 * - sorted:   ordena os elementos, seja pela ordem natural (Comparable) ou por
 *             um Comparator informado.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class DistinctSortedSample {

    record Produto(String nome, double preco) {}

    public static void main(String[] args) {
        DistinctSortedSample sample = new DistinctSortedSample();
        sample.demonstrarDistinct();
        sample.demonstrarSortedNatural();
        sample.demonstrarSortedComparator();
    }

    /**
     * distinct: usa equals()/hashCode() para decidir o que é duplicado.
     * Records já implementam esses métodos automaticamente.
     */
    void demonstrarDistinct() {
        System.out.println("===== distinct =====");
        List<Integer> comRepetidos = List.of(1, 2, 2, 3, 3, 3, 4, 1, 5, 5);

        List<Integer> semRepetidos = comRepetidos.stream()
                .distinct()
                .toList();

        System.out.println("Com repetições:  " + comRepetidos);
        System.out.println("Sem repetições:  " + semRepetidos);
        System.out.println();
    }

    /**
     * sorted() sem argumentos usa a ordem natural (o tipo precisa ser Comparable).
     */
    void demonstrarSortedNatural() {
        System.out.println("===== sorted (ordem natural) =====");
        List<String> nomes = List.of("Carla", "Ana", "Bruno", "Daniel");

        List<String> ordenados = nomes.stream()
                .sorted()
                .toList();

        System.out.println("Original:  " + nomes);
        System.out.println("Ordenado:  " + ordenados);
        System.out.println();
    }

    /**
     * sorted(Comparator) permite definir critérios de ordenação personalizados,
     * inclusive combinando vários (thenComparing) e invertendo (reversed).
     */
    void demonstrarSortedComparator() {
        System.out.println("===== sorted (Comparator) =====");
        List<Produto> produtos = List.of(
                new Produto("Mouse", 90.0),
                new Produto("Teclado", 150.0),
                new Produto("Monitor", 1200.0),
                new Produto("Cabo", 90.0)
        );

        // Ordena por preço (crescente) e, em caso de empate, por nome.
        List<Produto> porPreco = produtos.stream()
                .sorted(Comparator.comparingDouble(Produto::preco)
                        .thenComparing(Produto::nome))
                .toList();

        // Ordena por preço decrescente.
        List<Produto> porPrecoDesc = produtos.stream()
                .sorted(Comparator.comparingDouble(Produto::preco).reversed())
                .toList();

        System.out.println("Por preço (asc) e nome: " + porPreco);
        System.out.println("Por preço (desc):       " + porPrecoDesc);
        System.out.println();
    }
}
