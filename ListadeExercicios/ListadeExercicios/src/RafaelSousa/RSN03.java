package RafaelSousa;

import java.util.Scanner;

public class RSN03 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN03 - Maior de dois números");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("A: ");
        double a = sc.nextDouble();
        System.out.print("B: ");
        double b = sc.nextDouble();
        System.out.println(a>=b?"A é maior ou igual":"B é maior");
        sc.close();
    }
}