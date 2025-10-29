package RafaelSousa;

import java.util.Scanner;

public class RSN11 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN11 - Contar de 1 a 10");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        for(int i=1;i<=10;i++) System.out.println(i);
        sc.close();
    }
}