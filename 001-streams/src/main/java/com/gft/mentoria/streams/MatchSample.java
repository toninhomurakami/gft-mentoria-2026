package com.gft.mentoria.streams;

import java.util.List;

/**
 * Demonstra as operações terminais de verificação (retornam boolean):
 *
 * - anyMatch:  true se PELO MENOS UM elemento satisfaz o predicado.
 * - allMatch:  true se TODOS os elementos satisfazem o predicado.
 * - noneMatch: true se NENHUM elemento satisfaz o predicado.
 *
 * Todas são operações de curto-circuito: param assim que a resposta é definida.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class MatchSample {

    record Pessoa(String nome, int idade) {}

    public static void main(String[] args) {
        MatchSample sample = new MatchSample();
        sample.demonstrarAnyMatch();
        sample.demonstrarAllMatch();
        sample.demonstrarNoneMatch();
        sample.demonstrarComportamentoStreamVazio();
    }

    private List<Pessoa> pessoas() {
        return List.of(
                new Pessoa("Ana", 30),
                new Pessoa("Bruno", 17),
                new Pessoa("Carla", 25),
                new Pessoa("Daniel", 40)
        );
    }

    /**
     * anyMatch: existe algum? Para no primeiro que satisfaz.
     */
    void demonstrarAnyMatch() {
        System.out.println("===== anyMatch =====");
        boolean existeMenorDeIdade = pessoas().stream()
                .anyMatch(p -> p.idade() < 18);
        System.out.println("Existe algum menor de idade? " + existeMenorDeIdade);
        System.out.println();
    }

    /**
     * allMatch: todos satisfazem? Para no primeiro que NÃO satisfaz.
     */
    void demonstrarAllMatch() {
        System.out.println("===== allMatch =====");
        boolean todosMaioresDeIdade = pessoas().stream()
                .allMatch(p -> p.idade() >= 18);
        System.out.println("Todos são maiores de idade? " + todosMaioresDeIdade);
        System.out.println();
    }

    /**
     * noneMatch: ninguém satisfaz? Para no primeiro que satisfaz.
     */
    void demonstrarNoneMatch() {
        System.out.println("===== noneMatch =====");
        boolean ninguemAcimaDe100 = pessoas().stream()
                .noneMatch(p -> p.idade() > 100);
        System.out.println("Ninguém tem mais de 100 anos? " + ninguemAcimaDe100);
        System.out.println();
    }

    /**
     * Atenção ao stream vazio: allMatch e noneMatch retornam true (vacuamente
     * verdadeiro) e anyMatch retorna false.
     */
    void demonstrarComportamentoStreamVazio() {
        System.out.println("===== comportamento com stream vazio =====");
        List<Pessoa> vazia = List.of();
        System.out.println("anyMatch  em lista vazia: " + vazia.stream().anyMatch(p -> p.idade() > 0));
        System.out.println("allMatch  em lista vazia: " + vazia.stream().allMatch(p -> p.idade() > 0));
        System.out.println("noneMatch em lista vazia: " + vazia.stream().noneMatch(p -> p.idade() > 0));
        System.out.println();
    }
}
