package RafaelSousa;

import java.util.Scanner;

public class RSN24 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN24 - Verificar se um número é positivo");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int val;
        do{ System.out.print("Digite um número positivo: ");
        val = sc.nextInt();
        }while(val<=0);
        System.out.println("Obrigado. Número positivo: "+val);
        sc.close();
    }
}