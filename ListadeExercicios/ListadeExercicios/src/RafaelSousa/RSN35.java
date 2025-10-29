package RafaelSousa;

import java.util.Scanner;

public class RSN35 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN35 - Número positivo obrigatório (do-while)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int entrada;
        do{ System.out.print("Digite um número positivo: ");
        entrada=sc.nextInt();
        }while(entrada<=0);
        System.out.println("Número recebido: "+entrada);
        sc.close();
    }
}