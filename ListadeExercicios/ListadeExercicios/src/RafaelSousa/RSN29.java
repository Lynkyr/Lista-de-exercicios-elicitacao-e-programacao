package RafaelSousa;

import java.util.Scanner;

public class RSN29 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN29 - Contar dígitos de um número");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Número inteiro positivo: ");
        long numd = sc.nextLong();
        int dig=0;
        while(numd>0){ numd/=10;
        dig++;
        } System.out.println("Dígitos = "+(dig==0?1:dig));
        sc.close();
    }
}