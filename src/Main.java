//Interseção de vetores – Faça um programa que leia dois vetores de inteiros representando
//        o número de matrícula de n alunos matriculados respectivamente em Programação Modular
//        e Cálculo. Em seguida, o programa deverá imprimir o número de matrícula dos alunos que
//        estão matriculados simultaneamente nas duas disciplinas (ou seja, calcular a interseção dos
//        dois vetores). O valor de n é lido pelo teclado.

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.println("Digite a quantidade de alunos: ");
        n = sc.nextInt();

        int[] vetPM = new int[n];
        int[] vetCalculo = new int[n];

        for (int i = 0; i < n; i ++) {
            System.out.println("Matrícula em PM: ");
            vetPM[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Matrícula em CALCULO: ");
            vetCalculo[i] = sc.nextInt();
        }

        ArrayList<Integer> intersecao = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (vetPM[i] == vetCalculo[j]) {
                    intersecao.add(vetPM[i]);
                }
            }
        }

        System.out.println("Alunos matriculados em Programação Modular e Cálculo: " + intersecao);

    }
}