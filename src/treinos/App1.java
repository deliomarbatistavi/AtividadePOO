package treinos;

import java.util.Scanner;

public class App1 {
    static void main(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("qual sua idade: ");

        int idade = leitor.nextInt();

        if (idade < 18){
            System.out.println("menor de idade");
        }else{
            System.out.println("maior de idade");
        }
    }
}
