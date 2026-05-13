public class Exercicio3 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nomes[] = new String[5];

        // leitura dos 5 nomes
        for (int i = 0; i < 5; i++) {
            System.out.println("Digite um nome:");
            nomes[i] = entrada.nextLine();
        }

        // (a) imprimir do último para o primeiro
        System.out.println("\nNomes do último para o primeiro:");
        for (int i = 4; i >= 0; i--) {
            System.out.println(nomes[i]);
        }

        // (b) imprimir primeiro e último nome
        System.out.println("\nPrimeiro nome: " + nomes[0]);
        System.out.println("Último nome: " + nomes[4]);

        entrada.close();
    }