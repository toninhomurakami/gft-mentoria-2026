package com.gft.mentoria.optional;

import java.util.Optional;

/**
 * Demonstra as operações que tornam o Optional realmente útil — evitando o
 * antipadrão "if (opt.isPresent()) opt.get()".
 *
 * Principais operações:
 *  - ifPresent / ifPresentOrElse : executa uma ação se houver (ou não) valor.
 *  - orElse / orElseGet          : valor alternativo (imediato vs preguiçoso).
 *  - orElseThrow                 : lança exceção se vazio.
 *  - map / flatMap               : transforma o conteúdo, propagando o "vazio".
 *  - filter                      : mantém o valor apenas se passar num predicado.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class OptionalOperationsSample {

    record Usuario(String nome, String email) {}

    public static void main(String[] args) {
        OptionalOperationsSample sample = new OptionalOperationsSample();
        sample.ifPresentEOrElse();
        sample.orElseVsOrElseGet();
        sample.orElseThrow();
        sample.mapTransformando();
        sample.flatMapEncadeando();
        sample.filterCondicional();
        sample.exemploRealSemNull();
    }

    /** ifPresent age só se houver valor; ifPresentOrElse cobre os dois casos. */
    void ifPresentEOrElse() {
        System.out.println("===== ifPresent / ifPresentOrElse =====");
        Optional<String> nome = Optional.of("Ana");
        nome.ifPresent(n -> System.out.println("  Olá, " + n));

        Optional<String> vazio = Optional.empty();
        vazio.ifPresentOrElse(
                n -> System.out.println("  Olá, " + n),
                () -> System.out.println("  Nenhum nome informado."));
        System.out.println();
    }

    /**
     * orElse SEMPRE avalia o argumento; orElseGet só chama o Supplier se vazio.
     * Importante quando o valor padrão é caro de calcular.
     */
    void orElseVsOrElseGet() {
        System.out.println("===== orElse vs orElseGet =====");
        Optional<String> presente = Optional.of("valor real");

        // Mesmo com valor presente, o argumento de orElse é avaliado (log aparece).
        String r1 = presente.orElse(gerarPadraoCaro("orElse"));
        // Com orElseGet, o Supplier NÃO é chamado se já há valor (nenhum log).
        String r2 = presente.orElseGet(() -> gerarPadraoCaro("orElseGet"));

        System.out.println("Resultado orElse:    " + r1);
        System.out.println("Resultado orElseGet: " + r2);
        System.out.println();
    }

    /** orElseThrow: quando a ausência é um erro que deve interromper o fluxo. */
    void orElseThrow() {
        System.out.println("===== orElseThrow =====");
        Optional<String> vazio = Optional.empty();
        try {
            vazio.orElseThrow(() -> new IllegalStateException("valor obrigatório ausente"));
        } catch (IllegalStateException e) {
            System.out.println("  Exceção: " + e.getMessage());
        }
        System.out.println();
    }

    /** map transforma o conteúdo; se estiver vazio, permanece vazio (sem NPE). */
    void mapTransformando() {
        System.out.println("===== map =====");
        Optional<String> nome = Optional.of("ana");
        Optional<Integer> tamanho = nome.map(String::length);
        System.out.println("Tamanho: " + tamanho.orElse(0));

        Optional<Integer> deVazio = Optional.<String>empty().map(String::length);
        System.out.println("map em vazio continua vazio: " + deVazio);
        System.out.println();
    }

    /**
     * flatMap: usado quando a função de transformação já retorna um Optional,
     * evitando um Optional<Optional<...>> aninhado.
     */
    void flatMapEncadeando() {
        System.out.println("===== flatMap (evitando Optional aninhado) =====");
        Usuario usuario = new Usuario("Bruno", "bruno@email.com");

        // buscarUsuario e obterEmail retornam Optional; flatMap "achata".
        Optional<String> email = buscarUsuario("Bruno")
                .flatMap(this::obterEmail);
        System.out.println("Email encontrado: " + email.orElse("(sem email)"));

        Optional<String> semUsuario = buscarUsuario("Inexistente")
                .flatMap(this::obterEmail);
        System.out.println("Usuário inexistente: " + semUsuario.orElse("(não encontrado)"));
        System.out.println();
    }

    /** filter: mantém o valor apenas se o predicado for verdadeiro. */
    void filterCondicional() {
        System.out.println("===== filter =====");
        Optional<Integer> idade = Optional.of(20);

        String situacao = idade
                .filter(i -> i >= 18)
                .map(i -> "maior de idade")
                .orElse("menor de idade");
        System.out.println("Idade 20 -> " + situacao);

        String situacao2 = Optional.of(15)
                .filter(i -> i >= 18)
                .map(i -> "maior de idade")
                .orElse("menor de idade");
        System.out.println("Idade 15 -> " + situacao2);
        System.out.println();
    }

    /**
     * Exemplo real: uma cadeia de transformações segura, sem um único "if null".
     */
    void exemploRealSemNull() {
        System.out.println("===== exemplo real: cadeia segura =====");
        String dominio = buscarUsuario("Bruno")
                .flatMap(this::obterEmail)
                .filter(e -> e.contains("@"))
                .map(e -> e.substring(e.indexOf("@") + 1))
                .orElse("dominio-desconhecido");
        System.out.println("Domínio do email: " + dominio);
        System.out.println();
    }

    // ---- Métodos auxiliares que retornam Optional ----

    private Optional<Usuario> buscarUsuario(String nome) {
        if ("Bruno".equals(nome)) {
            return Optional.of(new Usuario("Bruno", "bruno@email.com"));
        }
        return Optional.empty();
    }

    private Optional<String> obterEmail(Usuario usuario) {
        return Optional.ofNullable(usuario.email());
    }

    private String gerarPadraoCaro(String origem) {
        System.out.println("  [" + origem + "] gerarPadraoCaro FOI executado");
        return "padrão";
    }
}
