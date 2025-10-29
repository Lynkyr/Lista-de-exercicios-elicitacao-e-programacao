package RafaelSousa;

import java.util.Scanner;

public class RSN36 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN36 - Contagem regressiva de 10 até 1 (do-while)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int c=10;
        do{ System.out.println(c);
        c--;
        }while(c>=1);
        sc.close();
    }
}