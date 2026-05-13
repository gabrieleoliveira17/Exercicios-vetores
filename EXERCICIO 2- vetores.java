import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numeros[] = new int[10];

        // leitura dos 10 valores
        for (int i = 0; i < 10; i++) {
            System.out.println("Digite um número inteiro:");
            numeros[i] = entrada.nextInt();
        }

        // (a) imprimir números pares
        System.out.println("\nNúmeros pares:");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }

        // (b) imprimir números ímpares
        System.out.println("\nNúmeros ímpares:");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.println(numeros[i]);
            }
        }

        entrada.close();
    }
}