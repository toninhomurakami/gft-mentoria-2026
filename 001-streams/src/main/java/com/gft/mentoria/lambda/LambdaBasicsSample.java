package com.gft.mentoria.lambda;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Introdução às LAMBDAS.
 *
 * Uma expressão lambda é uma forma concisa de escrever a implementação de uma
 * interface funcional (uma interface com apenas UM método abstrato). Ela é, na
 * prática, "um método sem nome" que pode ser passado como argumento.
 *
 * Antes das lambdas (Java 7-), usávamos classes anônimas. A lambda expressa a
 * mesma ideia sem o "cerimonial".
 *
 * Sintaxe:
 *   (parametros) -> expressao
 *   (parametros) -> { bloco; return valor; }
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class LambdaBasicsSample {

    public static void main(String[] args) {
        LambdaBasicsSample sample = new LambdaBasicsSample();
        sample.classeAnonimaVsLambda();
        sample.variacoesDeSintaxe();
        sample.lambdaCapturandoVariavel();
        sample.ordenacaoComLambda();
    }

    /**
     * A mesma tarefa (executar um Runnable) escrita das duas formas.
     */
    void classeAnonimaVsLambda() {
        System.out.println("===== classe anônima vs lambda =====");

        // Antes: classe anônima, verbosa.
        Runnable antigo = new Runnable() {
            @Override
            public void run() {
                System.out.println("  Executando via classe anônima");
            }
        };

        // Agora: lambda, concisa.
        Runnable novo = () -> System.out.println("  Executando via lambda");

        antigo.run();
        novo.run();
        System.out.println();
    }

    /**
     * Diferentes formas de escrever o corpo/parâmetros de uma lambda.
     */
    void variacoesDeSintaxe() {
        System.out.println("===== variações de sintaxe =====");

        // Sem parâmetros.
        Runnable semParam = () -> System.out.println("  sem parâmetros");
        // Um parâmetro (parênteses opcionais) e expressão única.
        java.util.function.Consumer<String> umParam = s -> System.out.println("  recebi: " + s);
        // Vários parâmetros e corpo em bloco com return.
        java.util.function.BinaryOperator<Integer> soma = (a, b) -> {
            int resultado = a + b;
            return resultado;
        };

        semParam.run();
        umParam.accept("olá");
        System.out.println("  soma(2,3) = " + soma.apply(2, 3));
        System.out.println();
    }

    /**
     * Lambdas podem "capturar" variáveis do escopo — mas elas precisam ser
     * final ou "effectively final" (não podem ser reatribuídas depois).
     */
    void lambdaCapturandoVariavel() {
        System.out.println("===== captura de variável (effectively final) =====");
        String prefixo = "LOG: "; // effectively final

        java.util.function.Function<String, String> comPrefixo = msg -> prefixo + msg;

        System.out.println("  " + comPrefixo.apply("sistema iniciado"));
        System.out.println();
    }

    /**
     * Uso clássico: passar a lógica de comparação como uma lambda para sort.
     */
    void ordenacaoComLambda() {
        System.out.println("===== ordenação com lambda =====");
        List<String> nomes = new ArrayList<>(List.of("Carla", "Ana", "Bruno", "Daniel"));

        // Comparator como lambda: ordena pelo tamanho do nome.
        nomes.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println("Por tamanho: " + nomes);

        // Equivalente mais legível com Comparator.comparing.
        nomes.sort(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println("Por tamanho + alfabética: " + nomes);
        System.out.println();
    }
}
