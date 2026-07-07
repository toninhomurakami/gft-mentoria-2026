package com.gft.mentoria.optional;

import java.util.Optional;

/**
 * Introdução ao Optional.
 *
 * Optional<T> é um "contêiner" que pode conter um valor OU estar vazio. Ele foi
 * criado para tornar EXPLÍCITA a possibilidade de ausência de valor, reduzindo os
 * temidos NullPointerException e o excesso de checagens "if (x != null)".
 *
 * Formas de criar:
 *  - Optional.of(valor)          -> valor NÃO pode ser null (senão NPE).
 *  - Optional.ofNullable(valor)  -> aceita null (vira Optional vazio).
 *  - Optional.empty()            -> vazio explícito.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class OptionalBasicsSample {

    public static void main(String[] args) {
        OptionalBasicsSample sample = new OptionalBasicsSample();
        sample.criandoOptionals();
        sample.verificandoPresenca();
        sample.perigoDoGet();
        sample.ofNullableEvitaNPE();
    }

    /** As três formas de criar um Optional. */
    void criandoOptionals() {
        System.out.println("===== criando Optionals =====");
        Optional<String> comValor = Optional.of("Java");
        Optional<String> talvezNulo = Optional.ofNullable(null);
        Optional<String> vazio = Optional.empty();

        System.out.println("Optional.of(\"Java\"):    " + comValor);
        System.out.println("Optional.ofNullable(null): " + talvezNulo);
        System.out.println("Optional.empty():          " + vazio);
        System.out.println();
    }

    /** isPresent / isEmpty verificam se há valor sem extraí-lo. */
    void verificandoPresenca() {
        System.out.println("===== isPresent / isEmpty =====");
        Optional<String> nome = Optional.of("Ana");
        Optional<String> vazio = Optional.empty();

        System.out.println("nome.isPresent(): " + nome.isPresent());
        System.out.println("nome.isEmpty():   " + nome.isEmpty());
        System.out.println("vazio.isPresent(): " + vazio.isPresent());
        System.out.println();
    }

    /**
     * get() extrai o valor, mas lança NoSuchElementException se estiver vazio.
     * Por isso é DESACONSELHADO usar get() sem antes garantir a presença —
     * prefira orElse/orElseGet/map/ifPresent (vistos na outra classe).
     */
    void perigoDoGet() {
        System.out.println("===== o perigo do get() =====");
        Optional<String> vazio = Optional.empty();
        try {
            vazio.get();
        } catch (RuntimeException e) {
            System.out.println("  get() em vazio lançou: " + e.getClass().getSimpleName());
        }
        System.out.println();
    }

    /**
     * ofNullable é a ponte segura para código legado que pode retornar null.
     */
    void ofNullableEvitaNPE() {
        System.out.println("===== ofNullable como ponte para null =====");
        String valorDeApiLegada = buscarNoSistemaLegado(false); // pode ser null

        String resultado = Optional.ofNullable(valorDeApiLegada)
                .orElse("(valor padrão)");

        System.out.println("Resultado tratado com segurança: " + resultado);
        System.out.println();
    }

    /** Simula uma API antiga que às vezes retorna null. */
    private String buscarNoSistemaLegado(boolean temValor) {
        return temValor ? "dado" : null;
    }
}
