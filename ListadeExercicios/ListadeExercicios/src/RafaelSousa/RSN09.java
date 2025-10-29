package RafaelSousa;

import java.util.Scanner;

public class RSN09 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN09 - Ordem crescente (três números)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Três números: ");
        double p = sc.nextDouble(), q = sc.nextDouble(), r = sc.nextDouble();
        double[] arr={p,q,r};
        java.util.Arrays.sort(arr);
        System.out.println(arr[0]+" "+arr[1]+" "+arr[2]);
        sc.close();
    }
}