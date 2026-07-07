package com.gft.mentoria.collectors;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Demonstra Collectors.groupingBy — agrupa os elementos por uma chave, gerando
 * um Map<Chave, List<Elemento>> (ou outra estrutura, via coletor downstream).
 *
 * Variações:
 *  - groupingBy(classifier)                        -> Map<K, List<T>>
 *  - groupingBy(classifier, downstream)            -> Map<K, R>  (ex.: counting, summing)
 *  - groupingBy(classifier, mapFactory, downstream)-> permite escolher o tipo do Map
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class GroupingBySample {

    record Funcionario(String nome, String departamento, double salario) {}

    public static void main(String[] args) {
        GroupingBySample sample = new GroupingBySample();
        sample.agruparSimples();
        sample.agruparEContar();
        sample.agruparESomarSalarios();
        sample.agruparComMapOrdenado();
    }

    private List<Funcionario> funcionarios() {
        return List.of(
                new Funcionario("Ana", "TI", 8000),
                new Funcionario("Bruno", "TI", 6000),
                new Funcionario("Carla", "RH", 5000),
                new Funcionario("Daniel", "RH", 5500),
                new Funcionario("Eduarda", "Vendas", 4000)
        );
    }

    /**
     * groupingBy simples: agrupa por departamento -> lista de funcionários.
     */
    void agruparSimples() {
        System.out.println("===== groupingBy (simples) =====");
        Map<String, List<Funcionario>> porDepto = funcionarios().stream()
                .collect(Collectors.groupingBy(Funcionario::departamento));

        porDepto.forEach((depto, lista) -> {
            List<String> nomes = lista.stream().map(Funcionario::nome).toList();
            System.out.println("  " + depto + " -> " + nomes);
        });
        System.out.println();
    }

    /**
     * groupingBy + counting: quantos funcionários por departamento.
     */
    void agruparEContar() {
        System.out.println("===== groupingBy + counting =====");
        Map<String, Long> qtdePorDepto = funcionarios().stream()
                .collect(Collectors.groupingBy(
                        Funcionario::departamento,
                        Collectors.counting()));
        System.out.println("Qtde por depto: " + qtdePorDepto);
        System.out.println();
    }

    /**
     * groupingBy + summingDouble: soma dos salários por departamento (coletor downstream).
     */
    void agruparESomarSalarios() {
        System.out.println("===== groupingBy + summingDouble =====");
        Map<String, Double> folhaPorDepto = funcionarios().stream()
                .collect(Collectors.groupingBy(
                        Funcionario::departamento,
                        Collectors.summingDouble(Funcionario::salario)));
        System.out.println("Folha por depto: " + folhaPorDepto);
        System.out.println();
    }

    /**
     * groupingBy com mapFactory (TreeMap) para obter as chaves ordenadas,
     * combinado com averagingDouble no downstream.
     */
    void agruparComMapOrdenado() {
        System.out.println("===== groupingBy (TreeMap ordenado) + averagingDouble =====");
        Map<String, Double> mediaPorDepto = funcionarios().stream()
                .collect(Collectors.groupingBy(
                        Funcionario::departamento,
                        TreeMap::new,
                        Collectors.averagingDouble(Funcionario::salario)));
        System.out.println("Média salarial por depto (ordenado): " + mediaPorDepto);
        System.out.println();
    }
}
