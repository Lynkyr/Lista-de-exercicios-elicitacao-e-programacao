package RafaelSousa;

import java.util.Scanner;

public class RSN06 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN06 - Múltiplo de 3 e/ou 5");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um inteiro: ");
        int m = sc.nextInt();
        System.out.println((m%3==0?"Múltiplo de 3":"") + (m%5==0?" "+"Múltiplo de 5":""));
        sc.close();
    }
}