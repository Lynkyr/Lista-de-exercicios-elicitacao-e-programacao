package RafaelSousa;

import java.util.Scanner;

public class RSN30 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN30 - Menu até escolher sair");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int opc;
        do{ System.out.println("1- Olá\n2- Sair");
        System.out.print("Opção: ");
        opc=sc.nextInt();
        if(opc==1) System.out.println("Olá!");
        }while(opc!=2);
        System.out.println("Saindo...");
        sc.close();
    }
}