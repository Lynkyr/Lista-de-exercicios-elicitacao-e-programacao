package RafaelSousa;

import java.util.Scanner;

public class RSN34 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN34 - Pedir senha até acertar (do-while)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int senha=1111;
        int ent;
        do{ System.out.print("Senha: ");
        ent=sc.nextInt();
        }while(ent!=senha);
        System.out.println("Acesso liberado!");
        sc.close();
    }
}