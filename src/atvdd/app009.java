package atvdd;

import java.util.Scanner;
import java.util.Locale;

public class app009 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Exercício 9: Controle de Peso dos Bovinos ===");

        int opcao = -1;
        int quantidade = 0;
        double maiorPeso = 0;
        double menorPeso = 0;

        while (opcao != 2) {
            System.out.println("\nMenu:");
            System.out.println("1. Cadastrar Peso");
            System.out.println("2. Finalizar");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();

                if (opcao == 1) {
                    System.out.print("Informe o peso do animal (kg): ");
                    double peso = scanner.nextDouble();

                    if (quantidade == 0) {
                        maiorPeso = peso;
                        menorPeso = peso;
                    } else {
                        if (peso > maiorPeso) {
                            maiorPeso = peso;
                        }
                        if (peso < menorPeso) {
                            menorPeso = peso;
                        }
                    }
                    quantidade++;
                    System.out.println("Peso registrado com sucesso!");
                } else if (opcao == 2) {
                    System.out.println("\n=== Resumo dos Registros ===");
                    System.out.println("Quantidade de animais registrados: " + quantidade);
                    if (quantidade > 0) {
                        System.out.printf(Locale.US, "Maior peso registrado: %.2f kg\n", maiorPeso);
                        System.out.printf(Locale.US, "Menor peso registrado: %.2f kg\n", menorPeso);
                    } else {
                        System.out.println("Nenhum animal foi registrado.");
                    }
                } else {
                    System.out.println("Opção inválida! Escolha 1 ou 2.");
                }
            } else {
                System.out.println("Entrada inválida! Digite 1 ou 2.");
                scanner.next();
            }
        }

        scanner.close();
    }
}