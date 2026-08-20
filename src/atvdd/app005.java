package atvdd;

import java.util.Scanner;

public class app005 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Exercício 5: Verificação de Login ===");
        System.out.print("Usuário: ");
        String usuario = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        if (usuario.equals("admin") && senha.equals("1234")) {
            System.out.println("Login bem-sucedido");
        } else {
            System.out.println("Usuário ou senha incorretos");
        }
        scanner.close();
    }
}
