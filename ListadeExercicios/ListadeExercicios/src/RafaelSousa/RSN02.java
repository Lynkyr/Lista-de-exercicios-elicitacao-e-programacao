package RafaelSousa;

import java.util.Scanner;

public class RSN02 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN02 - Par ou ímpar");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um inteiro: ");
        int x = sc.nextInt();
        System.out.println(x%2==0?"Par":"Ímpar");
        sc.close();
    }
}