import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numeros[] = new int[10];

        // loop para leitura dos 10 números
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o numero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        // loop para imprimir os 10 números
        for (int i = 0; i < 10; i++) {
            System.out.println("numero: " + (i + 1) + " = " + numeros[i]);
        }

        entrada.close();
    }
}