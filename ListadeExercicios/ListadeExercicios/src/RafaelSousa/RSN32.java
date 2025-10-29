package RafaelSousa;

import java.util.Scanner;

public class RSN32 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN32 - Tabuada de um número (do-while)");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Número: ");
        int n32 = sc.nextInt();
        int i32=1;
        do{ System.out.println(n32+" x "+i32+" = "+(n32*i32));
        i32++;
        }while(i32<=10);
        sc.close();
    }
}