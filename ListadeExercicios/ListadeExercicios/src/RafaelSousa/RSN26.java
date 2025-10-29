package RafaelSousa;

import java.util.Scanner;

public class RSN26 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN26 - Número primo com while");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Número (>1): ");
        int np = sc.nextInt();
        boolean primo2 = np>1;
        int d=2;
        while(d<=Math.sqrt(np)){ if(np%d==0){ primo2=false;
        break;
        } d++;
        } System.out.println(primo2?"Primo":"Não primo");
        sc.close();
    }
}