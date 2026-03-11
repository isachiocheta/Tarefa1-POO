/*5. Faça um programa em Java que peça ao usuário uma string e retorne o número de
vogais que existem nesta string.
Dica: Utilize os métodos length e charAt da string. */

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite uma palavra: ");
        String texto = scanner.nextLine();
        
        int contadorVogais = 0;
        
        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
              
            if (caractere == 'a' || caractere == 'A' ||
                caractere == 'e' || caractere == 'E' ||
                caractere == 'i' || caractere == 'I' ||
                caractere == 'o' || caractere == 'O' ||
                caractere == 'u' || caractere == 'U') {
                contadorVogais++;
            }
        }
        
        System.out.println("A palavra \"" + texto + "\" contém " + contadorVogais + " vogais.");
        scanner.close();
    }
}