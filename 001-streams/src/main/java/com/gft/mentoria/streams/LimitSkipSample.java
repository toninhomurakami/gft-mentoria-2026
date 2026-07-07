package com.gft.mentoria.streams;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Demonstra operações de "fatiamento" (short-circuiting) do Stream:
 *
 * - limit(n): mantém no máximo os n primeiros elementos.
 * - skip(n):  descarta os n primeiros elementos e mantém o restante.
 *
 * Combinando skip + limit é possível implementar paginação.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class LimitSkipSample {

    public static void main(String[] args) {
        LimitSkipSample sample = new LimitSkipSample();
        sample.demonstrarLimit();
        sample.demonstrarSkip();
        sample.demonstrarLimitComStreamInfinito();
        sample.demonstrarPaginacao();
    }

    /**
     * limit: útil para pegar apenas os primeiros resultados (ex.: "top 3").
     */
    void demonstrarLimit() {
        System.out.println("===== limit =====");
        List<Integer> numeros = List.of(10, 20, 30, 40, 50, 60);

        List<Integer> primeiros3 = numeros.stream()
                .limit(3)
                .toList();

        System.out.println("Original:      " + numeros);
        System.out.println("Primeiros 3:   " + primeiros3);
        System.out.println();
    }

    /**
     * skip: descarta um trecho inicial, útil para "pular" resultados já vistos.
     */
    void demonstrarSkip() {
        System.out.println("===== skip =====");
        List<Integer> numeros = List.of(10, 20, 30, 40, 50, 60);

        List<Integer> semOs2Primeiros = numeros.stream()
                .skip(2)
                .toList();

        System.out.println("Original:              " + numeros);
        System.out.println("Pulando os 2 primeiros: " + semOs2Primeiros);
        System.out.println();
    }

    /**
     * limit é uma operação de curto-circuito: permite trabalhar com streams
     * infinitos, pois interrompe a geração assim que atinge a quantidade pedida.
     */
    void demonstrarLimitComStreamInfinito() {
        System.out.println("===== limit em stream infinito =====");

        // Stream.iterate gera potências de 2 indefinidamente; limit(10) o interrompe.
        List<Integer> potenciasDeDois = Stream.iterate(1, n -> n * 2)
                .limit(10)
                .toList();

        System.out.println("Primeiras 10 potências de 2: " + potenciasDeDois);
        System.out.println();
    }

    /**
     * Combinação clássica: paginação com skip (pular páginas anteriores)
     * e limit (tamanho da página).
     */
    void demonstrarPaginacao() {
        System.out.println("===== paginação (skip + limit) =====");
        List<Integer> registros = IntStream.rangeClosed(1, 23).boxed().toList();
        int tamanhoPagina = 5;

        for (int pagina = 0; pagina * tamanhoPagina < registros.size(); pagina++) {
            List<Integer> conteudo = registros.stream()
                    .skip((long) pagina * tamanhoPagina)
                    .limit(tamanhoPagina)
                    .toList();
            System.out.println("Página " + (pagina + 1) + ": " + conteudo);
        }
        System.out.println();
    }
}
