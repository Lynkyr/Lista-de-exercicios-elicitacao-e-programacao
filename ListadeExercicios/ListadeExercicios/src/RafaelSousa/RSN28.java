package RafaelSousa;

import java.util.Scanner;

public class RSN28 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN28 - Soma dos pares entre 1 e 100");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int somaP=0;
        int x2=1;
        while(x2<=100){ if(x2%2==0) somaP+=x2;
        x2++;
        } System.out.println("Soma pares 1..100 = "+somaP);
        sc.close();
    }
}