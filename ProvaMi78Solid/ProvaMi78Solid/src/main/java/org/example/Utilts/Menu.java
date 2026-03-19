package org.example.Utilts;

import org.example.View.Funcionarios;
import org.example.model.Funcionario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);
    private Funcionarios funcionarios = new Funcionarios();

    public void exibirMenu() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- SISTEMA DE RESTAURANTE ---");
            System.out.println("1. Gerenciar Funcionários");
            System.out.println("2. Gerenciar Cardápio (Pratos)");
            System.out.println("3. Realizar Pedido (Venda)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1 -> funcionarios.Menu();

                case 3 -> System.out.println("Funcionalidade de Pedido em desenvolvimento...");
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        }
    }
}

