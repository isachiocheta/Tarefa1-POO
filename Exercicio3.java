/*3. Faça um programa em Java que percorre um vetor de doubles e apresenta a média e
a mediana dos valores do vetor.
Dica: Utilize a biblioteca java.util.Arrays e o método Arrays.sort. */

import java.util.Arrays;

public class Exercicio3 {
    public static void main(String[] args) {
        double[] valores = {11.9, 3.3, 16.1, 13.8, 8.5, 6.3, 10.0, 14.2};
        
        System.out.println("Vetor original:");
        for (int i = 0; i < valores.length; i++) {
            System.out.print(valores[i] + " ");
        }
        System.out.println();
        
        double soma = 0;
        for (int i = 0; i < valores.length; i++) {
            soma += valores[i];
        }
        double media = soma / valores.length;
        
        Arrays.sort(valores);
        
        System.out.println("Vetor ordenado:");
        for (int i = 0; i < valores.length; i++) {
            System.out.print(valores[i] + " ");
        }
        System.out.println();
        
        double mediana;
        if (valores.length % 2 == 0) {
            int meio1 = valores.length / 2 - 1;
            int meio2 = valores.length / 2;
            mediana = (valores[meio1] + valores[meio2]) / 2;
        } else {  
            int meio = valores.length / 2;
            mediana = valores[meio];
        }
        
        System.out.println("Resultados:");
        System.out.println("Média: " + media);
        System.out.println("Mediana: " + mediana);
    }
} 