package RafaelSousa;

import java.util.Scanner;

public class RSN18 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN18 - Múltiplos de 3 entre 1 e 30");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        for(int i=1;i<=30;i++) if(i%3==0) System.out.println(i);
        sc.close();
    }
}