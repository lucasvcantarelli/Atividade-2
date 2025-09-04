package aulalaco3;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[10]; // Array para armazenar 10 notas
        double soma = 0;

        
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a " + (i + 1) + "ª nota: ");
            notas[i] = scanner.nextDouble();
            soma += notas[i]; // Soma acumulada das notas
        }

    
        double media = soma / notas.length;

        
        System.out.println("Média da turma: " + media);

        scanner.close();
    }
}
