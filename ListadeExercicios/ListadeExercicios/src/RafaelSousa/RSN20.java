package RafaelSousa;

import java.util.Scanner;

public class RSN20 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN20 - Números de Fibonacci (n termos)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("n termos: ");
        int termos = sc.nextInt();
        long a=0,b=1;
        for(int i=1;i<=termos;i++){ System.out.println(a);
        long t=a+b;
        a=b;
        b=t;
        }
        sc.close();
    }
}