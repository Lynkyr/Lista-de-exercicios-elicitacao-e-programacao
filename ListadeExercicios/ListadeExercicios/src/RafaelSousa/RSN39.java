package RafaelSousa;

import java.util.Scanner;

public class RSN39 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN39 - Validar número entre 1 e 5");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int valn;
        do{ System.out.print("Digite um número entre 1 e 5: ");
        valn=sc.nextInt();
        }while(valn<1 || valn>5);
        System.out.println("Obrigado: "+valn);
        sc.close();
    }
}