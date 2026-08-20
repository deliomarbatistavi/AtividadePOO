package atvdd;

import java.util.Scanner;
import java.util.Locale;

public class app004 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Exercício 4: Calculadora de IMC ===");

        System.out.print("Digite seu peso em kg (ex: 70.5): ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura em metros (ex: 1.75): ");
        double altura = scanner.nextDouble();

        double imc = peso / (altura * altura);

        System.out.printf(Locale.US, "Seu IMC é: %.2f\n", imc);

        if (imc < 18.5) {
            System.out.println("Classificação: Abaixo do peso");
        } else if (imc >= 18.5 && imc < 25.0) {
            System.out.println("Classificação: Peso normal");
        } else if (imc >= 25.0 && imc < 30.0) {
            System.out.println("Classificação: Sobrepeso");
        } else {
            System.out.println("Classificação: Obeso");
        }

        scanner.close();
    }
}