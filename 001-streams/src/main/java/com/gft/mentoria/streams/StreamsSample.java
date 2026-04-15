package com.gft.mentoria.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsSample {

    public void testStreamFilter() {
        // Você consegue explicar por que isso compila e o que faz?
        List<String> nomes = Arrays.asList("Ana", "João", "Maria");
        nomes.stream()
                .filter(n -> n.length() > 3)
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
    public void testListasFlatMap() {
        // Cenário: Várias turmas, cada uma com vários alunos
        List<List<Student>> turmas = Arrays.asList(
                List.of(new Student("Ana"), new Student("Bruno")),
                List.of(new Student("Carla"), new Student("Daniel")),
                List.of(new Student("Eduarda"))
        );

        // ❌ SEM flatMap: Stream<List<Student>>
        turmas.stream()
                .forEach(turma -> turma.forEach(System.out::println));

        // ✅ COM flatMap: Stream<Student> (achatado)
        List<Student> todosAlunos = turmas.stream()
                .flatMap(turma -> turma.stream())
                .collect(Collectors.toList());
    }

    record Student (String nome) {};
}
