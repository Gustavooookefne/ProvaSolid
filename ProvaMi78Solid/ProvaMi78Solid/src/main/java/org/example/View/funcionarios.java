package org.example.View;

import org.example.dto.Funcionario.FuncionarioRequest;

import java.util.Scanner;

public class funcionarios {
    private Scanner scanner = new Scanner(System.in);

    public void Menu() {
        System.out.println("\n-- GESTÃO DE FUNCIONÁRIOS --");
        System.out.println("1. Cadastrar Funcionário");
        System.out.println("2. Listar Funcionários");
        System.out.print("Opção: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        if (op == 1) cadastrar();
    }
    private void cadastrar() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();
        System.out.print("Salário: ");
        double salario = scanner.nextDouble();


        FuncionarioRequest request = new FuncionarioRequest(nome, cargo, salario);

        System.out.println("\nSucesso: Funcionário " + request.nome() + " pronto para ser salvo!");
    }
}

