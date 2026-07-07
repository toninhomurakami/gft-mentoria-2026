package com.gft.mentoria.switchs;

/**
 * Demonstra RECORD PATTERNS — a combinação de records (portadoras de dados) com
 * o pattern matching do switch, reduzindo drasticamente a verbosidade.
 *
 * Um "record pattern" DESESTRUTURA (deconstruct) um record diretamente no case,
 * extraindo seus componentes para variáveis, sem chamar cada acessor manualmente:
 *
 *     case Ponto(int x, int y) -> ...   // x e y já disponíveis
 *
 * Combinado com sealed interfaces, o switch fica exaustivo (sem default) e o
 * código de "processar cada tipo de dado" fica extremamente enxuto.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class RecordPatternsSample {

    // Hierarquia selada de "portadoras de dados".
    sealed interface Evento permits Login, Compra, Erro {}
    record Login(String usuario) implements Evento {}
    record Compra(String produto, int quantidade, double preco) implements Evento {}
    record Erro(int codigo, String mensagem) implements Evento {}

    // Record aninhado, para mostrar desestruturação em profundidade.
    record Endereco(String cidade, String estado) {}
    record Cliente(String nome, Endereco endereco) {}

    public static void main(String[] args) {
        RecordPatternsSample sample = new RecordPatternsSample();
        sample.desestruturacaoSimples();
        sample.desestruturacaoComSealed();
        sample.desestruturacaoAninhada();
    }

    /** Desestrutura um record diretamente, extraindo os componentes no case. */
    void desestruturacaoSimples() {
        System.out.println("===== desestruturação simples =====");
        Object obj = new Compra("Teclado", 2, 150.0);

        String texto = switch (obj) {
            // Extrai produto, quantidade e preco de uma vez.
            case Compra(String produto, int qtd, double preco) ->
                    qtd + "x " + produto + " = R$ " + (qtd * preco);
            default -> "não é uma compra";
        };
        System.out.println("  " + texto);
        System.out.println();
    }

    /**
     * Com sealed + record patterns, tratamos todos os tipos de Evento de forma
     * exaustiva (sem default) e sem nenhum cast ou acessor manual.
     */
    void desestruturacaoComSealed() {
        System.out.println("===== record patterns + sealed (exaustivo) =====");
        Evento[] eventos = {
                new Login("ana"),
                new Compra("Monitor", 1, 1200.0),
                new Erro(404, "não encontrado")
        };

        for (Evento evento : eventos) {
            String log = switch (evento) {
                case Login(String usuario) -> "LOGIN do usuário " + usuario;
                case Compra(String produto, int qtd, double preco) ->
                        "COMPRA de " + qtd + "x " + produto + " (R$ " + (qtd * preco) + ")";
                case Erro(int codigo, String mensagem) ->
                        "ERRO " + codigo + ": " + mensagem;
                // Sem default: Evento é selada e todos os casos foram cobertos.
            };
            System.out.println("  " + log);
        }
        System.out.println();
    }

    /**
     * Record patterns aninhados: desestrutura um record dentro de outro em um
     * único case.
     */
    void desestruturacaoAninhada() {
        System.out.println("===== desestruturação aninhada =====");
        Object cliente = new Cliente("Bruno", new Endereco("São Paulo", "SP"));

        String descricao = switch (cliente) {
            // Desce até 'cidade' e 'estado' sem acessar endereco().cidade() etc.
            case Cliente(String nome, Endereco(String cidade, String estado)) ->
                    nome + " mora em " + cidade + "/" + estado;
            default -> "desconhecido";
        };
        System.out.println("  " + descricao);
        System.out.println();
    }
}
