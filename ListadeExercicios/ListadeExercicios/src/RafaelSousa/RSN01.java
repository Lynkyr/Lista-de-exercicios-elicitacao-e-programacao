package RafaelSousa;

import java.util.Scanner;

public class RSN01{
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN01 - Número positivo ou negativo");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        double n = sc.nextDouble();
        if (n > 0) System.out.println("Positivo");
        else if (n < 0) System.out.println("Negativo");
        else System.out.println("Zero");
        sc.close();
    }
}