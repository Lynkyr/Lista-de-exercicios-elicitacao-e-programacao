package RafaelSousa;

import java.util.Scanner;

public class RSN16 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN16 - Contagem regressiva");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        for(int i=10;i>=1;i--) System.out.println(i);
        sc.close();
    }
}