package RafaelSousa;

import java.util.Scanner;

public class RSN31 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN31 - Contar de 1 a 10 (do-while)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int n31=1;
        do{ System.out.println(n31);
        n31++;
        }while(n31<=10);
        sc.close();
    }
}