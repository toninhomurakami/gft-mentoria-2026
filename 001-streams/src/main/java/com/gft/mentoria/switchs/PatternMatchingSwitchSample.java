package com.gft.mentoria.switchs;

/**
 * Demonstra PATTERN MATCHING PARA SWITCH.
 *
 * A partir do Java moderno, o switch pode testar o TIPO de um objeto (type
 * patterns) e já vincular uma variável daquele tipo, além de tratar null
 * diretamente. Isso substitui longas cadeias de "if (x instanceof T t) ...".
 *
 * Recursos mostrados:
 *  - Switch como EXPRESSÃO (retorna valor) com a seta "->".
 *  - Type patterns: case Integer i -> ... (sem cast manual).
 *  - case null: tratamento explícito de nulo (antes lançava NullPointerException).
 *  - Guarded patterns: case ... when (condição adicional).
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class PatternMatchingSwitchSample {

    public static void main(String[] args) {
        PatternMatchingSwitchSample sample = new PatternMatchingSwitchSample();
        sample.switchComTipos();
        sample.switchComNull();
        sample.switchComGuardas();
        sample.comparacaoComEstiloAntigo();
    }

    /**
     * O switch identifica o tipo do objeto e já disponibiliza a variável tipada.
     */
    void switchComTipos() {
        System.out.println("===== switch com type patterns =====");
        for (Object valor : new Object[]{42, "texto", 3.14, true}) {
            String descricao = switch (valor) {
                case Integer i -> "inteiro dobrado = " + (i * 2);
                case String s -> "string em maiúsculo = " + s.toUpperCase();
                case Double d -> "double arredondado = " + Math.round(d);
                default -> "tipo não tratado: " + valor.getClass().getSimpleName();
            };
            System.out.println("  " + valor + " -> " + descricao);
        }
        System.out.println();
    }

    /**
     * 'case null' trata o nulo sem NullPointerException. Pode até ser combinado
     * com default (case null, default).
     */
    void switchComNull() {
        System.out.println("===== switch tratando null =====");
        System.out.println("  " + classificar("Ana"));
        System.out.println("  " + classificar(null));
        System.out.println();
    }

    private String classificar(String nome) {
        return switch (nome) {
            case null -> "nenhum nome (null tratado com segurança)";
            case "Ana" -> "nome conhecido: Ana";
            default -> "outro nome: " + nome;
        };
    }

    /**
     * Guarded patterns: refinam um case com uma condição usando 'when'.
     */
    void switchComGuardas() {
        System.out.println("===== switch com guardas (when) =====");
        for (Object o : new Object[]{5, -3, 1000, "oi", "palavra longa"}) {
            String faixa = switch (o) {
                case Integer i when i < 0 -> "inteiro negativo";
                case Integer i when i > 100 -> "inteiro grande";
                case Integer i -> "inteiro pequeno (" + i + ")";
                case String s when s.length() > 5 -> "string longa";
                case String s -> "string curta (" + s + ")";
                default -> "desconhecido";
            };
            System.out.println("  " + o + " -> " + faixa);
        }
        System.out.println();
    }

    /**
     * Contraste: o mesmo raciocínio no estilo antigo (verboso, com instanceof + cast).
     */
    void comparacaoComEstiloAntigo() {
        System.out.println("===== estilo antigo (para comparação) =====");
        Object valor = "exemplo";

        // ANTES: cadeia de if/instanceof com cast explícito.
        String resultado;
        if (valor instanceof Integer) {
            resultado = "inteiro = " + ((Integer) valor) * 2;
        } else if (valor instanceof String) {
            resultado = "string = " + ((String) valor).toUpperCase();
        } else {
            resultado = "outro";
        }
        System.out.println("  Resultado (estilo antigo): " + resultado);
        System.out.println("  (o switch moderno faz o mesmo com muito menos código)");
        System.out.println();
    }
}
