package com.gft.mentoria.effects;

import java.util.List;

/**
 * Demonstra IMUTABILIDADE — o outro lado da moeda dos side effects.
 *
 * Um objeto imutável não pode ter seu estado alterado após a criação. Trabalhar
 * com dados imutáveis combina perfeitamente com Streams, pois:
 *  - Cada operação PRODUZ um novo valor em vez de modificar o original.
 *  - É seguro em paralelo (nada muda "por baixo dos panos").
 *  - O raciocínio fica mais simples: o valor de uma variável não muda sozinho.
 *
 * Aqui mostramos records (imutáveis), coleções imutáveis (List.of) e o padrão
 * de "atualização" que na verdade cria uma nova instância (with-copy).
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class ImutabilidadeSample {

    /** Records são imutáveis por natureza: campos final, sem setters. */
    record Conta(String titular, double saldo) {

        /** "Atualizar" um imutável significa criar uma NOVA instância. */
        Conta depositar(double valor) {
            return new Conta(titular, saldo + valor);
        }

        Conta sacar(double valor) {
            return new Conta(titular, saldo - valor);
        }
    }

    public static void main(String[] args) {
        ImutabilidadeSample sample = new ImutabilidadeSample();
        sample.recordNaoMuda();
        sample.colecaoImutavel();
        sample.transformarSemMutar();
    }

    /**
     * Métodos "mutadores" de um record não alteram o original: retornam cópias.
     */
    void recordNaoMuda() {
        System.out.println("===== record é imutável (with-copy) =====");
        Conta original = new Conta("Ana", 1000);
        Conta depois = original.depositar(500).sacar(200);

        System.out.println("Original (inalterada): " + original);
        System.out.println("Nova instância:        " + depois);
        System.out.println();
    }

    /**
     * List.of cria uma lista IMUTÁVEL: tentar modificá-la lança exceção.
     */
    void colecaoImutavel() {
        System.out.println("===== coleção imutável (List.of) =====");
        List<String> nomes = List.of("Ana", "Bruno", "Carla");
        System.out.println("Lista: " + nomes);

        try {
            nomes.add("Daniel"); // proibido
        } catch (UnsupportedOperationException e) {
            System.out.println("  Tentativa de add falhou: " + e.getClass().getSimpleName());
        }
        System.out.println();
    }

    /**
     * O jeito idiomático: em vez de mutar os objetos da lista, o Stream produz
     * uma NOVA lista com novos objetos — a lista e os itens originais permanecem intactos.
     */
    void transformarSemMutar() {
        System.out.println("===== transformar sem mutar (Stream + imutáveis) =====");
        List<Conta> contas = List.of(
                new Conta("Ana", 1000),
                new Conta("Bruno", 500),
                new Conta("Carla", 2000)
        );

        // Aplica um rendimento de 10% gerando novas contas, sem tocar nas originais.
        List<Conta> contasComRendimento = contas.stream()
                .map(c -> c.depositar(c.saldo() * 0.10))
                .toList();

        System.out.println("Originais:      " + contas);
        System.out.println("Com rendimento: " + contasComRendimento);
        System.out.println("As originais continuam intactas: " + contas.getFirst());
        System.out.println();
    }
}
