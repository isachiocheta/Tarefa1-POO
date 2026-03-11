/*8. Faça um programa em Java que leia uma string e diga se esta é um palíndromo. */

import java.util.Scanner;

public class Exercicio8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma palavra: ");
        String texto = sc.nextLine();

        boolean palindromo = true;

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) != texto.charAt(texto.length() - 1 - i)) {
                palindromo = false;
            }
        }

        if (palindromo)
            System.out.println("É palíndromo");
        else
            System.out.println("Não é palíndromo");

    }
}