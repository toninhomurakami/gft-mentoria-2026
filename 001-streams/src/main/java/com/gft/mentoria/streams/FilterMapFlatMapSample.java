package com.gft.mentoria.streams;

import java.util.List;

/**
 * Demonstra as operações intermediárias mais fundamentais de Stream:
 *
 * - filter:  seleciona (mantém) apenas os elementos que satisfazem um predicado.
 * - map:     transforma cada elemento em outro (relação 1 para 1).
 * - flatMap: "achata" streams aninhados em um único stream (relação 1 para N).
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class FilterMapFlatMapSample {

    record Pedido(String cliente, List<Item> itens) {}
    record Item(String nome, double preco) {}

    public static void main(String[] args) {
        FilterMapFlatMapSample sample = new FilterMapFlatMapSample();
        sample.demonstrarFilter();
        sample.demonstrarMap();
        sample.demonstrarFlatMap();
    }

    /**
     * filter: recebe um Predicate e mantém apenas os elementos em que ele é verdadeiro.
     */
    void demonstrarFilter() {
        System.out.println("===== filter =====");
        List<Integer> numeros = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Mantém apenas os números pares.
        List<Integer> pares = numeros.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        System.out.println("Números originais: " + numeros);
        System.out.println("Apenas pares:      " + pares);
        System.out.println();
    }

    /**
     * map: transforma cada elemento aplicando uma função (Function). A quantidade
     * de elementos permanece a mesma, apenas o "formato" muda.
     */
    void demonstrarMap() {
        System.out.println("===== map =====");
        List<String> nomes = List.of("ana", "bruno", "carla");

        // Transforma cada nome em sua versão capitalizada + tamanho.
        List<String> transformados = nomes.stream()
                .map(nome -> Character.toUpperCase(nome.charAt(0)) + nome.substring(1))
                .map(nome -> nome + " (" + nome.length() + " letras)")
                .toList();

        System.out.println("Nomes originais: " + nomes);
        System.out.println("Transformados:   " + transformados);
        System.out.println();
    }

    /**
     * flatMap: quando cada elemento gera um novo Stream (ex.: uma lista dentro de
     * outra), o flatMap junta todos esses streams em um só, "achatando" a estrutura.
     */
    void demonstrarFlatMap() {
        System.out.println("===== flatMap =====");
        List<Pedido> pedidos = List.of(
                new Pedido("Ana", List.of(new Item("Teclado", 150.0), new Item("Mouse", 90.0))),
                new Pedido("Bruno", List.of(new Item("Monitor", 1200.0))),
                new Pedido("Carla", List.of(new Item("Cadeira", 800.0), new Item("Mesa", 650.0)))
        );

        // Sem flatMap teríamos um Stream<List<Item>>. Com flatMap temos Stream<Item>.
        List<String> todosOsItens = pedidos.stream()
                .flatMap(pedido -> pedido.itens().stream())
                .map(Item::nome)
                .toList();

        double valorTotal = pedidos.stream()
                .flatMap(pedido -> pedido.itens().stream())
                .mapToDouble(Item::preco)
                .sum();

        System.out.println("Todos os itens (achatados): " + todosOsItens);
        System.out.printf("Valor total de todos os pedidos: R$ %.2f%n", valorTotal);
        System.out.println();
    }
}
