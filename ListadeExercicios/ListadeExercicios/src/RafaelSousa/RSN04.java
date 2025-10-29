package RafaelSousa;

import java.util.Scanner;

public class RSN04 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN04 - Pode votar?");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        System.out.println(idade>=16?"Pode votar":"Não pode votar");
        sc.close();
    }
}