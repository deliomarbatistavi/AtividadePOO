package atvdd;

import java.util.Scanner;
import java.util.Locale;

public class app006 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Exercício 6: Posto de Combustível ===");

        System.out.print("Informe o tipo de combustível (G para gasolina, A para álcool): ");
        char tipo = scanner.next().toUpperCase().charAt(0);

        System.out.print("Informe a quantidade em litros: ");
        double litros = scanner.nextDouble();

        double precoPorLitro = 0;
        boolean valido = true;

        if (tipo == 'G') {
            precoPorLitro = 5.50;
        } else if (tipo == 'A') {
            precoPorLitro = 4.00;
        } else {
            System.out.println("Tipo de combustível inválido!");
            valido = false;
        }

        if (valido) {
            double total = litros * precoPorLitro;
            System.out.printf(Locale.US, "Valor total a pagar: R$ %.2f\n", total);
        }

        scanner.close();
    }
}