package RafaelSousa;

import java.util.Scanner;

public class RSN15 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN15 - Fatorial de um número");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Número (inteiro não-negativo): ");
        int f = sc.nextInt();
        long fat=1;
        for(int i=2;i<=f;i++) fat*=i;
        System.out.println("Fatorial = "+fat);
        sc.close();
    }
}