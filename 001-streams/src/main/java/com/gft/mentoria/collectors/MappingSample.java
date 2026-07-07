package com.gft.mentoria.collectors;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Demonstra Collectors.mapping — um coletor "downstream" que aplica uma
 * transformação (map) aos elementos ANTES de repassá-los a outro coletor.
 *
 * Assinatura: mapping(Function transformacao, Collector downstream)
 *
 * É especialmente útil combinado com groupingBy/partitioningBy, quando queremos
 * agrupar por uma chave, mas coletar apenas um atributo (ou uma versão
 * transformada) dos elementos, e não os objetos inteiros.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class MappingSample {

    record Livro(String titulo, String genero, String autor) {}

    public static void main(String[] args) {
        MappingSample sample = new MappingSample();
        sample.mappingSimples();
        sample.groupingByComMapping();
        sample.groupingByComMappingParaSet();
    }

    private List<Livro> livros() {
        return List.of(
                new Livro("Java Efetivo", "Técnico", "Bloch"),
                new Livro("Clean Code", "Técnico", "Martin"),
                new Livro("O Hobbit", "Fantasia", "Tolkien"),
                new Livro("O Senhor dos Anéis", "Fantasia", "Tolkien"),
                new Livro("Duna", "Ficção", "Herbert")
        );
    }

    /**
     * mapping isolado: transforma cada livro em seu título e coleta em lista.
     * (Aqui equivale a um map().toList(), mas mostra a mecânica do coletor.)
     */
    void mappingSimples() {
        System.out.println("===== mapping (isolado) =====");
        List<String> titulos = livros().stream()
                .collect(Collectors.mapping(Livro::titulo, Collectors.toList()));
        System.out.println("Títulos: " + titulos);
        System.out.println();
    }

    /**
     * groupingBy + mapping: agrupa por gênero, mas coleta apenas os TÍTULOS
     * (não o objeto Livro inteiro).
     */
    void groupingByComMapping() {
        System.out.println("===== groupingBy + mapping (títulos por gênero) =====");
        Map<String, List<String>> titulosPorGenero = livros().stream()
                .collect(Collectors.groupingBy(
                        Livro::genero,
                        Collectors.mapping(Livro::titulo, Collectors.toList())));
        titulosPorGenero.forEach((genero, titulos) ->
                System.out.println("  " + genero + " -> " + titulos));
        System.out.println();
    }

    /**
     * groupingBy + mapping para Set: autores distintos por gênero (Tolkien
     * aparece uma única vez em Fantasia).
     */
    void groupingByComMappingParaSet() {
        System.out.println("===== groupingBy + mapping para Set (autores por gênero) =====");
        Map<String, Set<String>> autoresPorGenero = livros().stream()
                .collect(Collectors.groupingBy(
                        Livro::genero,
                        Collectors.mapping(Livro::autor, Collectors.toSet())));
        autoresPorGenero.forEach((genero, autores) ->
                System.out.println("  " + genero + " -> " + autores));
        System.out.println();
    }
}
