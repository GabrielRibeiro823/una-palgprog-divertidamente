package exercicio_Divertidamente;

import java.util.Scanner;

public class AmizadesDaRiley {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tristeza = 0;
        int alegria = 0;


        System.out.print("quantas amizades a riley fez: ");
        int amigos = sc.nextInt();


        System.out.println();

        if (amigos > 0) {
            System.out.print("Riley ganhou " + (alegria += (amigos * 10)) + " pontos com as amizades feitas");
        } else {
            System.out.println("riley nao fez nenhuma amizade tristeza ganhou " + (tristeza += 30) + " porntos");
        }

        System.out.print("\nQual a nota da prova A1: ");
        double notaA1 = sc.nextDouble();

        System.out.print("Qual a nota da prova A2: ");
        double notaA2 = sc.nextDouble();

        System.out.print("Qual a nota da prova A3: ");
        double notaA3 = sc.nextDouble();

        int media = (int) (notaA1 + notaA2 + notaA3)/3;

        if (media >= 7) {
            System.out.println("A nota da riley foi " + media + " entao alegria ganhou " + (alegria += 50) + " pontos");
        } else {
            System.out.println("A nota da riley foi " + media + " entao tristeza ganhou " + (tristeza += 50) + " pontos");
        }

        System.out.println("Quantos exercicios a riley fez: ");
        int exercicio = sc.nextInt();

        int naoFeitos = 10 - exercicio;

        alegria += exercicio * 10;
        tristeza += naoFeitos * 10;

        System.out.println("Alegria ganhou pontos pelos exercícios feitos: " + (exercicio * 10));
        System.out.println("Tristeza ganhou pontos pelos não feitos: " + (naoFeitos * 10));

        System.out.println("pontos totais da alegria "+alegria);
        System.out.println("pontos totais da tristeza "+tristeza);

        if (alegria > tristeza){
            System.out.println("A mudança para a nova cidade foi uma experiência incrível para a Riley.");
        } else {
            System.out.println("A mudança para a nova cidade foi uma experiência desagradável para a Riley.");
        }


    }
}
