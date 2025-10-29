package RafaelSousa;

import java.util.Scanner;

public class RSN10 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN10 - Ano bissexto");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Ano: ");
        int ano = sc.nextInt();
        boolean bis = (ano%4==0 && ano%100!=0) || (ano%400==0);
        System.out.println(bis?"Bissexto":"Não é bissexto");
        sc.close();
    }
}