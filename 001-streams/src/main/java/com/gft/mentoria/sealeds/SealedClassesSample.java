package com.gft.mentoria.sealeds;

/**
 * Demonstra SEALED CLASSES / INTERFACES (classes seladas).
 *
 * Uma classe/interface selada declara EXPLICITAMENTE quais tipos podem
 * estendê-la ou implementá-la, usando a cláusula "permits". Isso cria uma
 * hierarquia FECHADA e conhecida em tempo de compilação.
 *
 * Cada subtipo de uma classe/interface selada precisa ser um de:
 *  - final   : não pode ser mais estendido;
 *  - sealed  : continua a hierarquia de forma controlada;
 *  - non-sealed: reabre a hierarquia para extensão livre.
 *
 * Benefícios:
 *  - Modela com precisão um conjunto FIXO de possibilidades (ex.: formas geométricas).
 *  - Combina com o switch com pattern matching: o compilador sabe que a lista de
 *    subtipos é completa (exaustividade), dispensando o "default".
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class SealedClassesSample {

    /**
     * Interface selada: SÓ Circulo, Retangulo e Triangulo podem implementá-la.
     * Qualquer outra tentativa de implementar Forma NÃO compila.
     */
    sealed interface Forma permits Circulo, Retangulo, Triangulo {
        double area();
    }

    // final: encerra a hierarquia neste ponto.
    record Circulo(double raio) implements Forma {
        public double area() {
            return Math.PI * raio * raio;
        }
    }

    record Retangulo(double largura, double altura) implements Forma {
        public double area() {
            return largura * altura;
        }
    }

    record Triangulo(double base, double altura) implements Forma {
        public double area() {
            return base * altura / 2.0;
        }
    }

    /**
     * Exemplo com classes (não records) mostrando os 3 modificadores possíveis
     * dos subtipos de uma classe selada.
     */
    sealed static abstract class Pagamento permits Pix, Cartao, Boleto {
        abstract String descricao();
    }

    // final: não pode ser estendido.
    static final class Pix extends Pagamento {
        String descricao() { return "Pix (instantâneo)"; }
    }

    // sealed: continua controlando quem estende.
    static sealed class Cartao extends Pagamento permits CartaoCredito {
        String descricao() { return "Cartão"; }
    }

    static final class CartaoCredito extends Cartao {
        @Override String descricao() { return "Cartão de crédito"; }
    }

    // non-sealed: reabre para extensão livre (qualquer um pode estender Boleto).
    static non-sealed class Boleto extends Pagamento {
        String descricao() { return "Boleto bancário"; }
    }

    public static void main(String[] args) {
        SealedClassesSample sample = new SealedClassesSample();
        sample.hierarquiaFechada();
        sample.exaustividadeNoSwitch();
        sample.modificadoresDeSubtipos();
    }

    /** A hierarquia de Forma é conhecida e fixa. */
    void hierarquiaFechada() {
        System.out.println("===== hierarquia selada (Forma) =====");
        Forma[] formas = {
                new Circulo(2), new Retangulo(3, 4), new Triangulo(6, 2)
        };
        for (Forma f : formas) {
            System.out.printf("  %s -> área %.2f%n", f.getClass().getSimpleName(), f.area());
        }
        System.out.println();
    }

    /**
     * Como Forma é selada, o switch abaixo é EXAUSTIVO sem precisar de default:
     * o compilador sabe que só existem 3 implementações possíveis.
     */
    void exaustividadeNoSwitch() {
        System.out.println("===== exaustividade no switch (sem default) =====");
        Forma forma = new Retangulo(5, 5);

        String tipo = switch (forma) {
            case Circulo c -> "círculo de raio " + c.raio();
            case Retangulo r -> "retângulo " + r.largura() + "x" + r.altura();
            case Triangulo t -> "triângulo de base " + t.base();
            // Não precisa de 'default': a lista de subtipos é completa.
        };
        System.out.println("Reconhecido como: " + tipo);
        System.out.println();
    }

    /** Demonstra final / sealed / non-sealed em uma hierarquia de classes. */
    void modificadoresDeSubtipos() {
        System.out.println("===== final / sealed / non-sealed =====");
        Pagamento[] pagamentos = {
                new Pix(), new Cartao(), new CartaoCredito(), new Boleto()
        };
        for (Pagamento p : pagamentos) {
            System.out.println("  " + p.getClass().getSimpleName() + " -> " + p.descricao());
        }
        System.out.println();
    }
}
