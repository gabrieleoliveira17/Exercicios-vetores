public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int A[] = new int[5];
        int B[] = new int[5];

        // leitura do vetor A
        for (int i = 0; i < A.length; i++) {
            System.out.println("Digite um número:");
            A[i] = entrada.nextInt();
        }

        // construção do vetor B
        for (int i = 0; i < A.length; i++) {
            B[i] = A[i] * 3;
        }

        // impressão do vetor B
        System.out.println("\nVetor B:");
        for (int i = 0; i < B.length; i++) {
            System.out.println("B[" + i + "] = " + B[i]);
        }

        entrada.close();
    }
}
