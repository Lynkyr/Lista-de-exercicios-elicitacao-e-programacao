package RafaelSousa;

import java.util.Scanner;

public class RSN13 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN13 - Soma dos 100 primeiros números naturais");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int soma=0;
        for(int i=1;i<=100;i++) soma+=i;
        System.out.println("Soma = "+soma);
        sc.close();
    }
}