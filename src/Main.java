//. Fatorial – Faça um programa que leia um valor inteiro x e calcule seu fatorial. O fatorial (!)
//´e dado pela seguinte fórmula:
//        3! = 3 ∗ 2 ∗ 1
//        4! = 4 ∗ 3 ∗ 2 ∗ 1
//        5! = 5 ∗ 4 ∗ 3 ∗ 2 ∗ 1

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("x: ");
        int x = sc.nextInt();

        int fatorial = 1;

        while (x >= 1){
            fatorial *= x;
            x -= 1;
        }

        System.out.println("Fatorial: " + fatorial);

    }
}