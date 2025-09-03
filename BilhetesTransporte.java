/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bilhetestransporte;

/**
 *
 * @author FATEC ZONA LESTE
 */

import java.util.InputMismatchException;
import java.util.Scanner;

public class BilhetesTransporte {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.println("Escolha o tipo de transporte:");
            System.out.println("1- Ônibus urbano");
            System.out.println("2- Metrô");
            System.out.println("3- Trem intermunicipal");
            System.out.println("4- Ônibus rodoviário");
            System.out.print("Digite sua opção: ");
            int opcao = scanner.nextInt();
            
            System.out.print("Digite a quantidade de bilhetes: ");
            int quantidade = scanner.nextInt();
            
            double valorTotal = 0;
            
            switch(opcao) {
                case 1:
                    valorTotal = quantidade * 4.40;
                    System.out.println("Transporte: Ônibus urbano");
                    break;
                case 2:
                    valorTotal = quantidade * 5.00;
                    System.out.println("Transporte: Metrô");
                    break;
                case 3:
                    valorTotal = quantidade * 6.50;
                    System.out.println("Transporte: Trem intermunicipal");
                    break;
                case 4:
                    valorTotal = quantidade * 12.00;
                    System.out.println("Transporte: Ônibus rodoviário");
                    break;
                default:
                    System.out.println("Opção inválida");
                    return;  // sai do programa
            }
            
            System.out.println("Quantidade de bilhetes: " + quantidade);
            System.out.printf("Valor total: R$ %.2f\n", valorTotal);
            
        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Por favor, digite números válidos.");
        } finally {
            scanner.close();
        }
    }
}
