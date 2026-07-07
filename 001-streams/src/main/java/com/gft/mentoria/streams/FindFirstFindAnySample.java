package com.gft.mentoria.streams;

import java.util.List;
import java.util.Optional;

/**
 * Demonstra operações terminais de busca de um único elemento:
 *
 * - findFirst: retorna o PRIMEIRO elemento do stream (respeita a ordem de encontro).
 * - findAny:   retorna QUALQUER elemento; em streams paralelos pode ser mais
 *              eficiente pois não precisa garantir a ordem.
 *
 * Ambos retornam Optional, pois o stream pode estar vazio (ou nenhum elemento
 * passar no filtro anterior).
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class FindFirstFindAnySample {

    public static void main(String[] args) {
        FindFirstFindAnySample sample = new FindFirstFindAnySample();
        sample.demonstrarFindFirst();
        sample.demonstrarFindAny();
        sample.demonstrarOptionalVazio();
    }

    /**
     * findFirst: garante o primeiro elemento na ordem do stream.
     */
    void demonstrarFindFirst() {
        System.out.println("===== findFirst =====");
        List<Integer> numeros = List.of(3, 8, 5, 12, 7, 20);

        Optional<Integer> primeiroMaiorQue6 = numeros.stream()
                .filter(n -> n > 6)
                .findFirst();

        System.out.println("Lista: " + numeros);
        primeiroMaiorQue6.ifPresent(n ->
                System.out.println("Primeiro > 6: " + n));
        System.out.println();
    }

    /**
     * findAny: retorna qualquer elemento que satisfaça a condição. Em stream
     * sequencial normalmente é o primeiro; em paralelo pode variar.
     */
    void demonstrarFindAny() {
        System.out.println("===== findAny =====");
        List<String> nomes = List.of("Ana", "Bruno", "Carla", "Bianca", "Beatriz");

        Optional<String> qualquerComB = nomes.parallelStream()
                .filter(nome -> nome.startsWith("B"))
                .findAny();

        System.out.println("Lista: " + nomes);
        System.out.println("Qualquer que começa com 'B': "
                + qualquerComB.orElse("nenhum encontrado"));
        System.out.println();
    }

    /**
     * Quando nada é encontrado, o Optional vem vazio: sempre trate esse caso
     * (orElse, orElseGet, ifPresentOrElse, etc.).
     */
    void demonstrarOptionalVazio() {
        System.out.println("===== Optional vazio =====");
        List<Integer> numeros = List.of(1, 2, 3);

        Optional<Integer> maiorQue100 = numeros.stream()
                .filter(n -> n > 100)
                .findFirst();

        maiorQue100.ifPresentOrElse(
                n -> System.out.println("Encontrado: " + n),
                () -> System.out.println("Nenhum elemento > 100 encontrado."));
        System.out.println();
    }
}
