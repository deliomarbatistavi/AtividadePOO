package treinos;

import java.util.Scanner;

public class App2 {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        System.out.print("qual seu nome: ");

        String nome = scan.next();

        if(nome.length() > 6){
            System.out.println("nome ate que grande");
        }else{
            System.out.println("nome pequeno");
        }

    }
}
