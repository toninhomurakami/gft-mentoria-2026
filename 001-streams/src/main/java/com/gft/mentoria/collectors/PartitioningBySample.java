package com.gft.mentoria.collectors;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Demonstra Collectors.partitioningBy — um caso especial de agrupamento que
 * divide os elementos em EXATAMENTE dois grupos, a partir de um Predicate:
 *
 *   - chave true:  elementos que satisfazem o predicado
 *   - chave false: elementos que não satisfazem
 *
 * O Map resultante SEMPRE contém as duas chaves (true e false), mesmo que um
 * dos grupos esteja vazio — diferença importante em relação ao groupingBy.
 *
 * Classe autossuficiente: basta executar o método main.
 */
public class PartitioningBySample {

    record Aluno(String nome, double nota) {}

    public static void main(String[] args) {
        PartitioningBySample sample = new PartitioningBySample();
        sample.particionarSimples();
        sample.particionarComDownstream();
        sample.sempreTemAsDuasChaves();
    }

    private List<Aluno> alunos() {
        return List.of(
                new Aluno("Ana", 8.5),
                new Aluno("Bruno", 4.0),
                new Aluno("Carla", 6.0),
                new Aluno("Daniel", 3.5),
                new Aluno("Eduarda", 9.0)
        );
    }

    /**
     * partitioningBy simples: aprovados (nota >= 6) vs. reprovados.
     */
    void particionarSimples() {
        System.out.println("===== partitioningBy (simples) =====");
        Map<Boolean, List<Aluno>> porSituacao = alunos().stream()
                .collect(Collectors.partitioningBy(a -> a.nota() >= 6.0));

        System.out.println("Aprovados:  " + nomes(porSituacao.get(true)));
        System.out.println("Reprovados: " + nomes(porSituacao.get(false)));
        System.out.println();
    }

    /**
     * partitioningBy + downstream: contar quantos em cada grupo.
     */
    void particionarComDownstream() {
        System.out.println("===== partitioningBy + counting =====");
        Map<Boolean, Long> qtde = alunos().stream()
                .collect(Collectors.partitioningBy(
                        a -> a.nota() >= 6.0,
                        Collectors.counting()));
        System.out.println("Aprovados: " + qtde.get(true) + " | Reprovados: " + qtde.get(false));
        System.out.println();
    }

    /**
     * Mesmo sem nenhum elemento em um dos lados, ambas as chaves existem.
     */
    void sempreTemAsDuasChaves() {
        System.out.println("===== partitioningBy sempre tem true e false =====");
        Map<Boolean, List<Aluno>> particao = alunos().stream()
                .collect(Collectors.partitioningBy(a -> a.nota() > 100)); // ninguém satisfaz

        System.out.println("Chaves presentes: " + particao.keySet());
        System.out.println("Grupo true (vazio): " + nomes(particao.get(true)));
        System.out.println("Grupo false:        " + nomes(particao.get(false)));
        System.out.println();
    }

    private List<String> nomes(List<Aluno> lista) {
        return lista.stream().map(Aluno::nome).toList();
    }
}
