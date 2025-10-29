package RafaelSousa;

import java.util.Scanner;

public class RSN27 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN27 - Quantidade de números ímpares digitados");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int cont=0;
        for(int k=1;k<=10;k++){ System.out.print("Número "+k+": ");
        int val2=sc.nextInt();
        if(val2%2!=0) cont++;
        } System.out.println("Ímpares: "+cont);
        sc.close();
    }
}