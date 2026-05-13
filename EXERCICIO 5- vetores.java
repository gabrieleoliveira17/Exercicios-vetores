import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int A[] = new int[5];
        int B[] = new int[5];
        int C[] = new int[5];

        // leitura do vetor A
        System.out.println("Digite os valores do vetor A:");
        for (int i = 0; i < A.length; i++) {
            A[i] = entrada.nextInt();
        }

        // leitura do vetor B
        System.out.println("Digite os valores do vetor B:");
        for (int i = 0; i < B.length; i++) {
            B[i] = entrada.nextInt();
        }

        // construção do vetor C (A - B)
        for (int i = 0; i < C.length; i++) {
            C[i] = A[i] - B[i];
        }

        // impressão do vetor C
        System.out.println("\nVetor C (A - B):");
        for (int i = 0; i < C.length; i++) {
            System.out.println("C[" + i + "] = " + C[i]);
        }

        entrada.close();
    }
}