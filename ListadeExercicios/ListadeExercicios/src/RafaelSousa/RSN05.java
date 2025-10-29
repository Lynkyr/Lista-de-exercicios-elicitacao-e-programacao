package RafaelSousa;

import java.util.Scanner;

public class RSN05 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN05 - Notas e aprovação");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Nota 1: ");
        double n1 = sc.nextDouble();
        System.out.print("Nota 2: ");
        double n2 = sc.nextDouble();
        double media = (n1+n2)/2;
        System.out.println("Média = "+media+" -> "+(media>=7?"Aprovado":"Reprovado"));
        sc.close();
    }
}