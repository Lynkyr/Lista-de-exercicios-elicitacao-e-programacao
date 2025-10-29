package RafaelSousa;

import java.util.Scanner;

public class RSN38 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN38 - Confirmar saída com 's' (do-while)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        char resp;
        do{ System.out.println("Deseja sair? (s/n)");
        resp = sc.next().toLowerCase().charAt(0);
        }while(resp!='s');
        System.out.println("Saindo...");
        sc.close();
    }
}