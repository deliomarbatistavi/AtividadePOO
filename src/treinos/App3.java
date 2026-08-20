package treinos;

import java.util.Scanner;

public class App3 {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        System.out.println(
                """
        1-pizza
        2-hamburger
        3-refrigerante
                       """
        );
        System.out.println("escolha uma dessas opcoes: ");
        int opcao = scan.nextInt();

        switch (opcao){
            case 1:
                System.out.println("voce escolheu pizza");
                break;

            case 2:
                System.out.println("escolheu hamburger");
                break;

            case 3:
                System.out.println("escolheu refrigerante");
                break;

            default:
                System.out.println("opcao invalida");
                break;

        }

    }
}
