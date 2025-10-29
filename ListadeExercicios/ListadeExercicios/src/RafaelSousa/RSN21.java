package RafaelSousa;

import java.util.Scanner;

public class RSN21 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN21 - Contar até 10 com while");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int i=1;
        while(i<=10){ System.out.println(i);
        i++;
        }
        sc.close();
    }
}