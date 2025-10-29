package RafaelSousa;

import java.util.Scanner;

public class RSN12 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN12 - Tabuada de um número");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Número: ");
        int n = sc.nextInt();
        for(int i=1;i<=10;i++) System.out.println(n+" x "+i+" = "+(n*i));
        sc.close();
    }
}