public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int A[] = new int[4];
        int B[] = new int[7];
        int C[] = new int[11]; // 4 + 7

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

        // copiar A para C
        for (int i = 0; i < A.length; i++) {
            C[i] = A[i];
        }

        // copiar B para C (continuação)
        for (int i = 0; i < B.length; i++) {
            C[i + A.length] = B[i];
        }

        // imprimir vetor C
        System.out.println("\nVetor C (junção de A e B):");
        for (int i = 0; i < C.length; i++) {
            System.out.println(C[i]);
        }

        entrada.close();
    }
}
