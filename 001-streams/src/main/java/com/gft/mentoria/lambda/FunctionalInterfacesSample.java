package com.gft.mentoria.lambda;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Demonstra as INTERFACES FUNCIONAIS mais comuns do pacote java.util.function.
 *
 * Uma interface funcional tem exatamente UM método abstrato (SAM - Single
 * Abstract Method), por isso pode ser implementada por uma lambda. As principais:
 *
 *  - Supplier<T>       :  ()   -> T        (fornece um valor)
 *  - Consumer<T>       :  (T)  -> void     (consome, sem retorno)
 *  - Function<T,R>     :  (T)  -> R        (transforma T em R)
 *  - UnaryOperator<T>  :  (T)  -> T        (Function onde entrada e saída têm o mesmo tipo)
 *  - Predicate<T>      :  (T)  -> boolean  (testa uma condição)
 *  - BiFunction<T,U,R> :  (T,U)-> R        (dois argumentos)
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class FunctionalInterfacesSample {

    public static void main(String[] args) {
        FunctionalInterfacesSample sample = new FunctionalInterfacesSample();
        sample.supplier();
        sample.consumer();
        sample.function();
        sample.predicate();
        sample.biFunction();
        sample.composicaoDeFunctions();
        sample.composicaoDePredicates();
    }

    /** Supplier: não recebe nada e produz um valor (útil para valores preguiçosos). */
    void supplier() {
        System.out.println("===== Supplier =====");
        Supplier<Double> aleatorio = Math::random;
        System.out.println("Valor fornecido: " + aleatorio.get());
        System.out.println();
    }

    /** Consumer: recebe um valor e não retorna nada (efeito de saída/consumo). */
    void consumer() {
        System.out.println("===== Consumer =====");
        Consumer<String> imprimir = s -> System.out.println("  consumindo: " + s);
        imprimir.accept("mensagem");

        // andThen encadeia dois consumers.
        Consumer<String> imprimirMaiusculo = s -> System.out.println("  em maiúsculo: " + s.toUpperCase());
        imprimir.andThen(imprimirMaiusculo).accept("texto");
        System.out.println();
    }

    /** Function<T,R>: transforma uma entrada em uma saída de (possível) outro tipo. */
    void function() {
        System.out.println("===== Function =====");
        Function<String, Integer> tamanho = String::length;
        System.out.println("Tamanho de 'mentoria': " + tamanho.apply("mentoria"));

        // UnaryOperator: caso especial de Function com mesmo tipo de entrada/saída.
        UnaryOperator<String> gritar = s -> s.toUpperCase() + "!";
        System.out.println("Gritando: " + gritar.apply("java"));
        System.out.println();
    }

    /** Predicate: retorna boolean; base para filter, anyMatch, etc. */
    void predicate() {
        System.out.println("===== Predicate =====");
        Predicate<Integer> ehPar = n -> n % 2 == 0;
        System.out.println("4 é par? " + ehPar.test(4));
        System.out.println("7 é par? " + ehPar.test(7));
        System.out.println("7 é ímpar? (negate) " + ehPar.negate().test(7));
        System.out.println();
    }

    /** BiFunction: recebe dois argumentos e produz um resultado. */
    void biFunction() {
        System.out.println("===== BiFunction =====");
        BiFunction<Integer, Integer, String> descreverSoma =
                (a, b) -> a + " + " + b + " = " + (a + b);
        System.out.println(descreverSoma.apply(3, 4));
        System.out.println();
    }

    /**
     * Composição de Functions: andThen (aplica depois) e compose (aplica antes).
     */
    void composicaoDeFunctions() {
        System.out.println("===== composição de Functions (andThen/compose) =====");
        Function<Integer, Integer> maisUm = x -> x + 1;
        Function<Integer, Integer> dobrar = x -> x * 2;

        System.out.println("maisUm.andThen(dobrar) em 5 = " + maisUm.andThen(dobrar).apply(5)); // (5+1)*2 = 12
        System.out.println("maisUm.compose(dobrar) em 5 = " + maisUm.compose(dobrar).apply(5)); // (5*2)+1 = 11
        System.out.println();
    }

    /**
     * Composição de Predicates: and / or / negate para combinar condições.
     */
    void composicaoDePredicates() {
        System.out.println("===== composição de Predicates (and/or/negate) =====");
        Predicate<Integer> positivo = n -> n > 0;
        Predicate<Integer> par = n -> n % 2 == 0;

        Predicate<Integer> positivoEPar = positivo.and(par);
        System.out.println("6 é positivo e par? " + positivoEPar.test(6));
        System.out.println("-6 é positivo e par? " + positivoEPar.test(-6));
        System.out.println("3 é positivo ou par? " + positivo.or(par).test(3));
        System.out.println();
    }
}
