package RafaelSousa;

import java.util.Scanner;

public class RSN19 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN19 - Verificar se um número é primo");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Número inteiro (>1): ");
        int num = sc.nextInt();
        boolean primo = num>1;
        for(int i=2;i<=Math.sqrt(num);i++) if(num%i==0){primo=false;
        break;
        } System.out.println(primo?"Primo":"Não primo");
        sc.close();
    }
}