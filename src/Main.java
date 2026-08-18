//2. Faça um programa que lê 3 valores inteiros (x, y, z), guarde-os em um vetor e faça o seguinte:
//        - Calcula o maior dentre três números.
//        - Calcula o menor dentre três números.
//        - Diz se o número x está dentro do intervalo [y, z];
//        - Diz se o número x está fora do intervalo [y, z];
//        - Testa se x é divisível por y e por z

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[3];

        System.out.print("Valor 1: ");
        vetor[0] = sc.nextInt();

        System.out.print("Valor 2: ");
        vetor[1] = sc.nextInt();

        System.out.print("Valor 3: ");
        vetor[2] = sc.nextInt();

        int maiorValor;

        if (vetor[0] >= vetor[1] && vetor[0] >= vetor[2]) {
            maiorValor = vetor[0];
        } else if (vetor[1] >= vetor[0] && vetor[1] >= vetor[2]) {
            maiorValor = vetor[1];
        } else {
            maiorValor = vetor[2];
        }

        System.out.print("\nMaior vetor: " + maiorValor);

        int menorValor;

        if (vetor[0] <= vetor[1] && vetor[0] <= vetor[2])
            menorValor = vetor[0];
        else if (vetor[1] <= vetor[0] && vetor[1] <= vetor[2])
            menorValor = vetor[1];
        else
            menorValor = vetor[2];

        System.out.print("\nMenor vetor: " + menorValor);

        boolean intervalo = false;

        if (vetor[0] >= vetor[1] && vetor[0] <= vetor[2]) {
            intervalo = true;
            System.out.print("\nEstá no intervalo!");
        } else if (vetor[0] <= vetor[1] && vetor[0] >= vetor[2]) {
            intervalo = true;
            System.out.println("\nEstá no intervalo!");
        } else
            System.out.print("\nNão está no intervalo!\n");

        boolean divisivel = false;

        if (vetor[1] == 0 || vetor[2] == 0) {
            System.out.println("Não é possível calcular se é divisível ou não.");
            System.exit(0);
        }

        else {
            if (vetor[0] % vetor[1] == 0 && vetor[0] % vetor[2] == 0) {
                divisivel = true;
                System.out.println("É divisível!");
            }
            else{
                System.out.println("Não é divisível!");
            }
        }
    }
}