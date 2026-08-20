package atvdd;

import java.util.Scanner;

public class app007 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Exercício 7: Gerador de Tabuada ===");
        System.out.print("Informe de qual número (1 a 10) você deseja ver a tabuada: ");
        int numero = scanner.nextInt();
        if (numero >= 1 && numero <= 10) {
            System.out.println("\nTabuada de " + numero + ":");
            for (int i = 1; i <= 10; i++) {
                System.out.println(numero + " X " + i + " = " + (numero * i));
            }
        } else {
            System.out.println("Por favor, digite um número inteiro válido entre 1 e 10.");
        }
        scanner.close();
    }
}
