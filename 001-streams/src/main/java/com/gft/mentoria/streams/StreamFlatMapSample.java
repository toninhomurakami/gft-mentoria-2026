package com.gft.mentoria.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

public class StreamFlatMapSample {

    record Empresa(List<Departamento> departamentos) {};
    record Departamento(List<Funcionario> funcionarios) {};
    record Funcionario(String email, Double salario) {};

    public void testStreamFlatMap() {
        List<Empresa> empresas = getEmpresas();

        List<String> emailsFuncionariosBemPagos = empresas.stream()
                .flatMap(empresa -> empresa.departamentos.stream())
                .flatMap(depto -> depto.funcionarios.stream())
                .filter(func -> func.salario > 2800)
                .map(Funcionario::email)
                .collect(Collectors.toList());

        emailsFuncionariosBemPagos.forEach(System.out::println);

//        List<String> emailsFuncionariosBemPagos = empresas.stream()
//                .flatMap(empresa -> empresa.departamentos.stream())
//                .flatMap(depto -> depto.funcionarios.stream())
//                .filter(func -> func.salario > 2800)
//                .map(Funcionario::salario)
//                .flatMapToDouble(Double::doubleValue);

//        DoubleStream todasNotas = notasPorMateria.stream()
//                .flatMapToDouble(lista -> lista.stream()
//                        .mapToDouble(Double::doubleValue));

    }

    List<Empresa> getEmpresas() {
        List<Empresa> empresaList = new ArrayList<>();
        for (int i=0; i<40; i++) {
            empresaList.add( new Empresa( getDepartamentos((int)(Math.random()*15)) ) );
        }
        return empresaList;
    }

    List<Departamento> getDepartamentos(int qtdeDepartamentos) {
        List<Departamento> departamentoList = new ArrayList<>();
        for (int i=0; i<= (Math.random()*20) ; i++){
            departamentoList.add(new Departamento(getFuncionarios( (int)(Math.random()*2000) ) ));
        }
        return departamentoList;
    }

    List<Funcionario> getFuncionarios(int qtdeFuncionarios) {
        List<Funcionario> funcionarioList = new ArrayList<>();
        for (int i=0; i<= qtdeFuncionarios ; i++){
            funcionarioList.add( new Funcionario("email-"+i+"@email.com",
                    Math.random()*3000 ) );
        }
        return funcionarioList;
    }
}
