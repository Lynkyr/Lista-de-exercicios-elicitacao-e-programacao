package RafaelSousa;

import java.util.Scanner;

public class RSN40 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN40 - Ler números e mostrar o maior (até digitar negativo)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite números (negativo para terminar)");
        int maior = Integer.MIN_VALUE;
        while(true){ int v=sc.nextInt();
        if(v<0) break;
        if(v>maior) maior=v;
        } if(maior==Integer.MIN_VALUE) System.out.println("Nenhum positivo digitado");
        else System.out.println("Maior = "+maior);
        sc.close();
    }
}