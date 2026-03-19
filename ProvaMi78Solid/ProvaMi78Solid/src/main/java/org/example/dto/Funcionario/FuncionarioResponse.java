package org.example.dto.Funcionario;

public record FuncionarioResponse (
        long id,
        String nome,
        String cargo,
        double salario

){
}
