package com.gft.mentoria.records;

import java.util.List;
import java.util.Objects;

/**
 * Demonstra RECORDS (classes de registro).
 *
 * Um record é uma forma concisa de declarar uma classe cujo objetivo é apenas
 * CARREGAR DADOS de forma IMUTÁVEL. Ao declarar:
 *
 *     record Ponto(int x, int y) {}
 *
 * o compilador gera automaticamente:
 *  - campos private final x e y;
 *  - um construtor canônico (Ponto(int x, int y));
 *  - métodos de acesso x() e y() (não "getX", apenas o nome do componente);
 *  - equals(), hashCode() e toString() coerentes com os componentes.
 *
 * Comparado a uma classe tradicional (POJO), elimina dezenas de linhas de código
 * repetitivo (boilerplate).
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class RecordsSample {

    /** Record mínimo: apenas os dados. */
    record Ponto(int x, int y) {}

    /**
     * Record com CONSTRUTOR COMPACTO: valida/normaliza os dados sem repetir a
     * lista de parâmetros. As atribuições finais são implícitas.
     */
    record Produto(String nome, double preco) {
        Produto {
            Objects.requireNonNull(nome, "nome não pode ser nulo");
            if (preco < 0) {
                throw new IllegalArgumentException("preço não pode ser negativo");
            }
            nome = nome.trim(); // normalização antes da atribuição implícita
        }
    }

    /**
     * Records podem ter: métodos de instância, campos/métodos estáticos,
     * construtores adicionais e implementar interfaces.
     */
    record Retangulo(double largura, double altura) {
        // Construtor adicional (delega ao canônico).
        Retangulo(double lado) {
            this(lado, lado);
        }

        // Método de instância derivado dos componentes.
        double area() {
            return largura * altura;
        }

        // Campo/método estático.
        static Retangulo quadrado(double lado) {
            return new Retangulo(lado, lado);
        }
    }

    public static void main(String[] args) {
        RecordsSample sample = new RecordsSample();
        sample.acessoEMetodosGerados();
        sample.igualdadePorValor();
        sample.construtorCompactoValida();
        sample.metodosECamposExtras();
        sample.recordsEmColecoes();
    }

    /** toString e acessores são gerados automaticamente. */
    void acessoEMetodosGerados() {
        System.out.println("===== métodos gerados automaticamente =====");
        Ponto p = new Ponto(3, 4);
        System.out.println("toString: " + p);      // Ponto[x=3, y=4]
        System.out.println("p.x() = " + p.x() + ", p.y() = " + p.y());
        System.out.println();
    }

    /** equals/hashCode comparam por VALOR (todos os componentes), não por referência. */
    void igualdadePorValor() {
        System.out.println("===== igualdade por valor =====");
        Ponto a = new Ponto(1, 2);
        Ponto b = new Ponto(1, 2);
        Ponto c = new Ponto(9, 9);

        System.out.println("a.equals(b)? " + a.equals(b)); // true
        System.out.println("a.equals(c)? " + a.equals(c)); // false
        System.out.println("hashCode iguais (a,b)? " + (a.hashCode() == b.hashCode()));
        System.out.println();
    }

    /** O construtor compacto protege a criação de dados inválidos. */
    void construtorCompactoValida() {
        System.out.println("===== construtor compacto (validação) =====");
        Produto valido = new Produto("  Teclado  ", 150.0);
        System.out.println("Nome normalizado (trim): '" + valido.nome() + "'");

        try {
            new Produto("Mouse", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Preço inválido rejeitado: " + e.getMessage());
        }
        System.out.println();
    }

    /** Records comportam métodos, construtores extras e membros estáticos. */
    void metodosECamposExtras() {
        System.out.println("===== métodos, construtores e estáticos =====");
        Retangulo r = new Retangulo(4, 5);
        System.out.println("Área do retângulo 4x5: " + r.area());

        Retangulo quad = Retangulo.quadrado(3);
        System.out.println("Quadrado (fábrica estática): " + quad + " -> área " + quad.area());

        Retangulo viaConstrutor = new Retangulo(2);
        System.out.println("Quadrado (construtor extra): " + viaConstrutor);
        System.out.println();
    }

    /** Como implementam equals/hashCode, records funcionam bem em coleções/streams. */
    void recordsEmColecoes() {
        System.out.println("===== records em coleções/streams =====");
        List<Ponto> pontos = List.of(
                new Ponto(0, 0), new Ponto(1, 1), new Ponto(1, 1), new Ponto(2, 2));

        long distintos = pontos.stream().distinct().count();
        System.out.println("Total: " + pontos.size() + " | distintos: " + distintos
                + " (distinct usa o equals gerado)");
        System.out.println();
    }
}
