package RafaelSousa;

import java.util.Scanner;

public class RSN33 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN33 - Menu com opção de sair (do-while)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int op;
        do{ System.out.println("1 - Mensagem\n2 - Sair");
        System.out.print("Escolha: ");
        op=sc.nextInt();
        if(op==1) System.out.println("Você escolheu a mensagem!");
        }while(op!=2);
        sc.close();
    }
}