package RafaelSousa;

import java.util.Scanner;

public class RSN37 {
    public static void main(String[] args) {
        System.out.println("********************************");
        System.out.println("* Aluno: Rafael de Sousa Nascimento - RA 0023297");
        System.out.println("* Classe RSN37 - Soma até o número ser múltiplo de 10");
        System.out.println("********************************");

        Scanner sc = new Scanner(System.in);
        int somaTotal=0;
        while(true){ System.out.print("Número: ");
        int v=sc.nextInt();
        somaTotal+=v;
        if(v%10==0) break;
        } System.out.println("Soma total = "+somaTotal);
        sc.close();
    }
}