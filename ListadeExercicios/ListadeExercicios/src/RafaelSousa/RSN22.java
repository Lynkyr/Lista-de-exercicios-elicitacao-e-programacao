package RafaelSousa;

import java.util.Scanner;

public class RSN22 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN22 - Soma de números até digitar zero");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int s=0;
        while(true){ System.out.print("Número (0 para terminar): ");
        int v = sc.nextInt();
        if(v==0) break;
        s+=v;
        } System.out.println("Soma = "+s);
        sc.close();
    }
}