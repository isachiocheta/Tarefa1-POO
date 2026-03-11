/*11. Um número primo é aquele que é divisível apenas por 1 e por ele mesmo. Ser divisível
é ter o resto da divisão inteira resultando em zero. Por exemplo, o número 5 é divisível
apenas por 1 e por ele mesmo: 5 / 1 = 5, resto 0; e 5 / 5 = 1, resto 0. Faça um programa
em Java que imprima na tela os 15 primeiros números primos existentes. */

public class Exercicio11 {
    public static void main(String[] args) {

        int numero = 2;
        int contador = 0;

        while (contador < 15) {

            int divisores = 0;

            for (int i = 1; i <= numero; i++) {
                if (numero % i == 0) {
                    divisores++;
                }
            }

            if (divisores == 2) {
                System.out.print(numero + " ");
                contador++;
            }
            numero++;
        }
    }
}