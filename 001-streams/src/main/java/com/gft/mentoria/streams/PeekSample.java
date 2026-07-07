package com.gft.mentoria.streams;

import java.util.List;

/**
 * Demonstra o uso CONSCIENTE de peek.
 *
 * peek(Consumer) é uma operação intermediária pensada para OBSERVAR os elementos
 * enquanto eles fluem pelo pipeline — o uso recomendado é depuração/logging.
 *
 * Pontos de atenção (uso consciente):
 *  1. peek NÃO deve alterar estado nem ter efeitos colaterais de negócio. Use
 *     map quando o objetivo for transformar.
 *  2. Como stream é preguiçoso (lazy), o peek só executa se houver uma operação
 *     terminal. Sem terminal, o peek não roda.
 *  3. Operações de curto-circuito (ex.: limit) fazem com que o peek observe
 *     apenas os elementos que realmente foram processados.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class PeekSample {

    public static void main(String[] args) {
        PeekSample sample = new PeekSample();
        sample.demonstrarPeekComoLog();
        sample.demonstrarPeekSemTerminalNaoExecuta();
        sample.demonstrarPeekComCurtoCircuito();
    }

    /**
     * Uso legítimo: inspecionar o estado dos elementos entre etapas do pipeline.
     */
    void demonstrarPeekComoLog() {
        System.out.println("===== peek como ferramenta de depuração =====");
        List<String> resultado = List.of("ana", "bruno", "carla", "daniel").stream()
                .peek(nome -> System.out.println("  [1] recebido:   " + nome))
                .filter(nome -> nome.length() > 3)
                .peek(nome -> System.out.println("  [2] após filter: " + nome))
                .map(String::toUpperCase)
                .peek(nome -> System.out.println("  [3] após map:    " + nome))
                .toList();

        System.out.println("Resultado final: " + resultado);
        System.out.println();
    }

    /**
     * Como o stream é lazy, sem uma operação terminal o peek NÃO é executado.
     */
    void demonstrarPeekSemTerminalNaoExecuta() {
        System.out.println("===== peek sem operação terminal (não executa) =====");
        List.of(1, 2, 3).stream()
                .peek(n -> System.out.println("  Este texto NÃO aparece: " + n));
        // Sem terminal (toList, forEach, count...), nada acima é executado.
        System.out.println("(nada foi impresso pelo peek acima, pois falta o terminal)");
        System.out.println();
    }

    /**
     * Com curto-circuito (limit), o peek só "vê" os elementos que realmente
     * chegaram a ser processados — não a coleção inteira.
     */
    void demonstrarPeekComCurtoCircuito() {
        System.out.println("===== peek + limit (curto-circuito) =====");
        List<Integer> primeiros = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9).stream()
                .peek(n -> System.out.println("  processando: " + n))
                .limit(3)
                .toList();

        System.out.println("Coletados: " + primeiros
                + " (observe que o peek só processou 3 elementos)");
        System.out.println();
    }
}
