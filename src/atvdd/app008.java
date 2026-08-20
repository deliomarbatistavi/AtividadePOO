package atvdd;

import java.util.Scanner;
import java.util.Locale;

public class app008 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Exercício 8: Calculadora de Salário ===");

        System.out.print("Quanto você ganha por hora? R$ ");
        double valorHora = scanner.nextDouble();

        System.out.print("Número de horas trabalhadas no mês: ");
        double horasTrabalhadas = scanner.nextDouble();

        double salarioBruto = valorHora * horasTrabalhadas;
        double ir = salarioBruto * 0.11;
        double inss = salarioBruto * 0.08;
        double sindicato = salarioBruto * 0.05;
        double totalDescontos = ir + inss + sindicato;
        double salarioLiquido = salarioBruto - totalDescontos;

        System.out.println("\n--- Detalhamento do Salário ---");
        System.out.printf(Locale.US, "+ Salário Bruto: R$ %.2f\n", salarioBruto);
        System.out.printf(Locale.US, "- IR (11%%): R$ %.2f\n", ir);
        System.out.printf(Locale.US, "- INSS (8%%): R$ %.2f\n", inss);
        System.out.printf(Locale.US, "- Sindicato (5%%): R$ %.2f\n", sindicato);
        System.out.printf(Locale.US, "= Salário Líquido: R$ %.2f\n", salarioLiquido);

        scanner.close();
    }
}