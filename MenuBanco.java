/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.menubanco;

/**
 *
 * @author FATEC ZONA LESTE
 */


import java.util.Scanner;

public class MenuBanco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double saldo = 1000.00;

        try {
            System.out.println("=== BANCO ===");
            System.out.println("1- Consultar saldo");
            System.out.println("2- Sacar dinheiro");
            System.out.println("3- Depositar dinheiro");
            System.out.println("4- Encerrar atendimento");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();

            switch(opcao) {
                case 1:
                    System.out.printf("Seu saldo atual é: R$ %.2f\n", saldo);
                    break;
                case 2:
                    System.out.print("Digite o valor para saque: R$ ");
                    double valorSaque = scanner.nextDouble();
                    if(valorSaque > saldo) {
                        System.out.println("Erro: Saldo insuficiente para esta operação");
                    } else {
                        saldo = saldo - valorSaque;
                        System.out.printf("Saque realizado. Novo saldo: R$ %.2f\n", saldo);
                    }
                    break;
                case 3:
                    System.out.print("Digite o valor para depósito: R$ ");
                    double valorDeposito = scanner.nextDouble();
                    saldo = saldo + valorDeposito;
                    System.out.printf("Depósito realizado. Novo saldo: R$ %.2f\n", saldo);
                    break;
                case 4:
                    System.out.println("Atendimento encerrado. Obrigado!");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } catch ( Exception e) {
            System.out.println("Erro: entrada inválida. Por favor, digite números válidos.");
        } finally {
            scanner.close();
        }
    }
}
