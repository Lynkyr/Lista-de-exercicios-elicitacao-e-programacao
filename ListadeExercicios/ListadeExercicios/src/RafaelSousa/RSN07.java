package RafaelSousa;

import java.util.Scanner;

public class RSN07 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN07 - Triângulo válido");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Lado A: ");
        double a1 = sc.nextDouble();
        System.out.print("Lado B: ");
        double b1 = sc.nextDouble();
        System.out.print("Lado C: ");
        double c1 = sc.nextDouble();
        boolean valido = a1+b1>c1 && a1+c1>b1 && b1+c1>a1;
        System.out.println(valido?"Triângulo válido":"Não é triângulo");
        sc.close();
    }
}