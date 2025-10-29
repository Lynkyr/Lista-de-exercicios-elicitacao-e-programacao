package RafaelSousa;

import java.util.Scanner;

public class RSN25 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN25 - Tabuada com while");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Número: ");
        int t = sc.nextInt();
        int j=1;
        while(j<=10){ System.out.println(t+" x "+j+" = "+(t*j));
        j++;
        }
        sc.close();
    }
}