package com.gft.mentoria.lambda;

import java.util.List;
import java.util.function.Function;

/**
 * Demonstra a criação de INTERFACES FUNCIONAIS PRÓPRIAS e os quatro tipos de
 * METHOD REFERENCES (referências a métodos), que são um "atalho" para lambdas
 * que apenas chamam um método existente.
 *
 * A anotação @FunctionalInterface não é obrigatória, mas é recomendada: o
 * compilador passa a garantir que a interface tenha exatamente um método abstrato.
 *
 * Os quatro tipos de method reference:
 *  1. Estático:                 Classe::metodoEstatico     (ex.: Integer::parseInt)
 *  2. De instância específica:  objeto::metodo             (ex.: System.out::println)
 *  3. De instância arbitrária:  Classe::metodoDeInstancia  (ex.: String::toUpperCase)
 *  4. Construtor:               Classe::new                (ex.: ArrayList::new)
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class CustomFunctionalInterfaceSample {

    /** Interface funcional própria: um único método abstrato. */
    @FunctionalInterface
    interface Calculadora {
        int operar(int a, int b);

        // Métodos default são permitidos (não contam como abstratos).
        default void descrever() {
            System.out.println("  (sou uma Calculadora definida por lambda)");
        }
    }

    record Pessoa(String nome) {
        String saudacao() {
            return "Olá, " + nome;
        }
    }

    public static void main(String[] args) {
        CustomFunctionalInterfaceSample sample = new CustomFunctionalInterfaceSample();
        sample.usarInterfaceFuncionalPropria();
        sample.methodReferenceEstatico();
        sample.methodReferenceInstanciaEspecifica();
        sample.methodReferenceInstanciaArbitraria();
        sample.methodReferenceConstrutor();
    }

    /** Implementamos nossa Calculadora com diferentes lambdas. */
    void usarInterfaceFuncionalPropria() {
        System.out.println("===== interface funcional própria =====");
        Calculadora soma = (a, b) -> a + b;
        Calculadora multiplica = (a, b) -> a * b;

        System.out.println("soma(4,5)      = " + soma.operar(4, 5));
        System.out.println("multiplica(4,5)= " + multiplica.operar(4, 5));
        soma.descrever();
        System.out.println();
    }

    /** Tipo 1: referência a método estático. */
    void methodReferenceEstatico() {
        System.out.println("===== method reference: estático =====");
        Function<String, Integer> parse = Integer::parseInt; // equivale a s -> Integer.parseInt(s)
        System.out.println("parse(\"42\") + 1 = " + (parse.apply("42") + 1));
        System.out.println();
    }

    /** Tipo 2: referência a método de uma instância específica. */
    void methodReferenceInstanciaEspecifica() {
        System.out.println("===== method reference: instância específica =====");
        List<String> nomes = List.of("Ana", "Bruno", "Carla");
        // System.out::println usa a instância específica System.out.
        nomes.forEach(System.out::println);
        System.out.println();
    }

    /** Tipo 3: referência a método de instância de um objeto arbitrário do tipo. */
    void methodReferenceInstanciaArbitraria() {
        System.out.println("===== method reference: instância arbitrária =====");
        List<String> nomes = List.of("ana", "bruno", "carla");
        // String::toUpperCase -> para cada elemento s, chama s.toUpperCase()
        List<String> maiusculas = nomes.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println("Maiúsculas: " + maiusculas);

        // Também funciona com métodos próprios do nosso record.
        List<String> saudacoes = List.of(new Pessoa("Ana"), new Pessoa("Bruno")).stream()
                .map(Pessoa::saudacao)
                .toList();
        System.out.println("Saudações: " + saudacoes);
        System.out.println();
    }

    /** Tipo 4: referência a construtor. */
    void methodReferenceConstrutor() {
        System.out.println("===== method reference: construtor =====");
        Function<String, Pessoa> criarPessoa = Pessoa::new; // equivale a nome -> new Pessoa(nome)
        Pessoa p = criarPessoa.apply("Daniel");
        System.out.println("Criada via construtor: " + p);
        System.out.println();
    }
}
