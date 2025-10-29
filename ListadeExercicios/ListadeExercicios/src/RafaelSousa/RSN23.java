package RafaelSousa;

import java.util.Scanner;

public class RSN23 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN23 - Senha correta");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        final String senha="1234";
        while(true){ System.out.print("Senha: ");
        String in = sc.next();
        if(in.equals(senha)){ System.out.println("Senha correta");
        break;
        } System.out.println("Tente novamente");
        }
        sc.close();
    }
}