package treinos;

import java.util.Scanner;

public class App4 {
    static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("qual seu nome: ");
        String nome = scan.nextLine();

        switch (nome){

            case "matheus":
                System.out.println("daocu");
                break;

            case "miguel":
                System.out.println("chupa pinto");
                break;

            default:
                System.out.println("todo mundo é viado");
                break;
        }

    }
}
