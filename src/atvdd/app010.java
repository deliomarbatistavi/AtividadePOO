package atvdd;

import java.util.Scanner;

public class app010 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Exercício 10: Validador de Senhas ===");
        boolean senhaValida = false;
        while (!senhaValida) {
            System.out.print("Digite uma senha forte: ");
            String senha = scanner.nextLine();
            boolean temTamanhoMinimo = senha.length() >= 8;
            boolean temNumero = false;
            boolean temMaiuscula = false;
            for (char c : senha.toCharArray()) {
                if (Character.isDigit(c)) {
                    temNumero = true;
                }
                if (Character.isUpperCase(c)) {
                    temMaiuscula = true;
                }
            }
            if (temTamanhoMinimo && temNumero && temMaiuscula) {
                System.out.println("Senha cadastrada com sucesso!");
                senhaValida = true;
            } else {
                if (!temTamanhoMinimo) {
                    System.out.println("A senha deve ter no mínimo 8 caracteres.");
                }
                if (!temNumero) {
                    System.out.println("A senha deve conter pelo menos 1 número.");
                }
                if (!temMaiuscula) {
                    System.out.println("A senha deve conter pelo menos 1 letra maiúscula.");
                }
                System.out.println(); // Linha em branco para separar as tentativas
            }
        }
        scanner.close();
    }
}
