package com.gft.mentoria.collectors;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Demonstra os coletores que transformam um Stream em coleções:
 *
 * - Collectors.toList: junta os elementos em uma List (permite duplicados, mantém ordem).
 * - Collectors.toSet:  junta em um Set (remove duplicados, sem ordem garantida).
 * - Collectors.toMap:  junta em um Map, definindo como extrair chave e valor.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class ToListSetMapSample {

    record Produto(String codigo, String nome, double preco) {}

    public static void main(String[] args) {
        ToListSetMapSample sample = new ToListSetMapSample();
        sample.demonstrarToList();
        sample.demonstrarToSet();
        sample.demonstrarToMap();
        sample.demonstrarToMapComChaveDuplicada();
    }

    private List<Produto> produtos() {
        return List.of(
                new Produto("P1", "Teclado", 150.0),
                new Produto("P2", "Mouse", 90.0),
                new Produto("P3", "Monitor", 1200.0),
                new Produto("P4", "Cabo", 90.0)
        );
    }

    /**
     * toList: coletor clássico para materializar o resultado em uma lista.
     * (Obs.: Stream.toList() também existe; aqui usamos o Collector explícito.)
     */
    void demonstrarToList() {
        System.out.println("===== Collectors.toList =====");
        List<String> nomes = produtos().stream()
                .map(Produto::nome)
                .collect(Collectors.toList());
        System.out.println("Lista de nomes: " + nomes);
        System.out.println();
    }

    /**
     * toSet: útil quando queremos apenas valores únicos. Note a remoção do preço
     * duplicado (90.0 aparece só uma vez).
     */
    void demonstrarToSet() {
        System.out.println("===== Collectors.toSet =====");
        Set<Double> precosUnicos = produtos().stream()
                .map(Produto::preco)
                .collect(Collectors.toSet());
        System.out.println("Preços únicos: " + precosUnicos);
        System.out.println();
    }

    /**
     * toMap: informamos duas funções — uma para a chave e outra para o valor.
     */
    void demonstrarToMap() {
        System.out.println("===== Collectors.toMap =====");
        Map<String, Double> codigoParaPreco = produtos().stream()
                .collect(Collectors.toMap(Produto::codigo, Produto::preco));
        System.out.println("codigo -> preco: " + codigoParaPreco);
        System.out.println();
    }

    /**
     * toMap com chaves que colidem: sem função de merge, lança IllegalStateException.
     * O TERCEIRO argumento (BinaryOperator) resolve o conflito entre valores.
     */
    void demonstrarToMapComChaveDuplicada() {
        System.out.println("===== Collectors.toMap (resolvendo chave duplicada) =====");
        // Agrupando por preço, vários produtos podem ter o mesmo preço (chave duplicada).
        Map<Double, String> precoParaNome = produtos().stream()
                .collect(Collectors.toMap(
                        Produto::preco,
                        Produto::nome,
                        (nomeExistente, nomeNovo) -> nomeExistente + " / " + nomeNovo));
        System.out.println("preco -> nome (merge): " + precoParaNome);
        System.out.println();
    }
}
