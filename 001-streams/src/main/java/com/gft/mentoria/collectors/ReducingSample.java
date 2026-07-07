package com.gft.mentoria.collectors;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Demonstra Collectors.reducing — a versão "coletor" da redução, que combina
 * todos os elementos em um único resultado usando uma operação associativa.
 *
 * Três formas:
 *  1. reducing(BinaryOperator)                 -> Optional<T>
 *  2. reducing(identidade, BinaryOperator)     -> T
 *  3. reducing(identidade, mapper, BinaryOperator) -> U (mapeia antes de reduzir)
 *
 * Na prática, para reduções simples costuma-se preferir Stream.reduce ou
 * coletores prontos (summingDouble, counting...). O reducing brilha como
 * DOWNSTREAM de um groupingBy/partitioningBy.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class ReducingSample {

    record Venda(String vendedor, double valor) {}

    public static void main(String[] args) {
        ReducingSample sample = new ReducingSample();
        sample.reducingComOptional();
        sample.reducingComIdentidade();
        sample.reducingComMapper();
        sample.reducingComoDownstream();
    }

    private List<Venda> vendas() {
        return List.of(
                new Venda("Ana", 1000),
                new Venda("Bruno", 500),
                new Venda("Ana", 1500),
                new Venda("Carla", 800),
                new Venda("Bruno", 700)
        );
    }

    /**
     * Forma 1: sem identidade -> retorna Optional (o stream pode estar vazio).
     * Aqui encontramos a maior venda.
     */
    void reducingComOptional() {
        System.out.println("===== reducing (Optional) =====");
        Optional<Venda> maiorVenda = vendas().stream()
                .collect(Collectors.reducing(
                        (v1, v2) -> v1.valor() >= v2.valor() ? v1 : v2));
        maiorVenda.ifPresent(v ->
                System.out.println("Maior venda: " + v.vendedor() + " = " + v.valor()));
        System.out.println();
    }

    /**
     * Forma 2: com identidade (0.0) -> retorna direto o valor, sem Optional.
     */
    void reducingComIdentidade() {
        System.out.println("===== reducing (com identidade) =====");
        double total = vendas().stream()
                .collect(Collectors.reducing(
                        0.0,
                        Venda::valor,
                        Double::sum));
        System.out.printf("Total geral de vendas: R$ %.2f%n", total);
        System.out.println();
    }

    /**
     * Forma 3: identidade + mapper + operador. Concatena todos os vendedores.
     */
    void reducingComMapper() {
        System.out.println("===== reducing (identidade + mapper) =====");
        String vendedores = vendas().stream()
                .collect(Collectors.reducing(
                        "",
                        Venda::vendedor,
                        (a, b) -> a.isEmpty() ? b : a + ", " + b));
        System.out.println("Sequência de vendedores: " + vendedores);
        System.out.println();
    }

    /**
     * Uso mais idiomático: reducing como downstream de groupingBy, para somar
     * o total vendido por cada vendedor.
     */
    void reducingComoDownstream() {
        System.out.println("===== groupingBy + reducing (total por vendedor) =====");
        Map<String, Double> totalPorVendedor = vendas().stream()
                .collect(Collectors.groupingBy(
                        Venda::vendedor,
                        Collectors.reducing(
                                0.0,
                                Venda::valor,
                                Double::sum)));
        System.out.println("Total por vendedor: " + totalPorVendedor);
        System.out.println();
    }
}
