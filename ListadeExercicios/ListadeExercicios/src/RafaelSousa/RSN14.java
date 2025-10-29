package RafaelSousa;

import java.util.Scanner;

public class RSN14 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN14 - Números pares de 0 a 50");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        for(int i=0;i<=50;i+=2) System.out.println(i);
        sc.close();
    }
}