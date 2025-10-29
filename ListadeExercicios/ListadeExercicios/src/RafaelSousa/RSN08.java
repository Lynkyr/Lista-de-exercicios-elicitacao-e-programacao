package RafaelSousa;

import java.util.Scanner;

public class RSN08 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN08 - Login simples");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Usuário: ");
        String u = sc.next();
        System.out.print("Senha: ");
        String s = sc.next();
        System.out.println(u.equals("admin") && s.equals("1234")?"Acesso liberado":"Acesso negado");
        sc.close();
    }
}