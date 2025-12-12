import java.util.Scanner;

public class ExercicioUm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o tamanho do seu vetor: ");
        int tamanhoVetor = scanner.nextInt();
        int[] vetorDoUsuario = new int[tamanhoVetor];


        defineNumerosDoVetor(tamanhoVetor, vetorDoUsuario, scanner);
        ordenaVetorNumericoCrescente(tamanhoVetor, vetorDoUsuario);
        ordenaVetorNumericoDerescente(tamanhoVetor, vetorDoUsuario);
        scanner.nextLine();

        System.out.println("Digite seu nome: ");
        String nomeDoUsuario = scanner.nextLine();

        contaVogais(nomeDoUsuario);
    }

    private static void defineNumerosDoVetor(int tamanhoVetor, int[] vetorDoUsuario, Scanner scanner) {
        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.println("Digite o número da posição " + i + " do seu vetor: ");
            vetorDoUsuario[i] = scanner.nextInt();

        }
    }

    private static void ordenaVetorNumericoCrescente(int tamanhoVetor, int[] vetorDoUsuario) {
        for (int i = 0; i < tamanhoVetor; i++) {
            for (int j = i; j < tamanhoVetor; j++) {
                if (vetorDoUsuario[j] < vetorDoUsuario[i]) {
                    int aux = vetorDoUsuario[i];
                    vetorDoUsuario[i] = vetorDoUsuario[j];
                    vetorDoUsuario[j] = aux;
                }
            }
        }
        System.out.println("Aqui está seu vetor em ordem crescente: ");
        exibeVetor(tamanhoVetor, vetorDoUsuario);
    }

    private static void ordenaVetorNumericoDerescente(int tamanhoVetor, int[] vetorDoUsuario) {
        for (int i = 0; i < tamanhoVetor; i++) {
            for (int j = i; j < tamanhoVetor; j++) {
                if (vetorDoUsuario[j] > vetorDoUsuario[i]) {
                    int aux = vetorDoUsuario[i];
                    vetorDoUsuario[i] = vetorDoUsuario[j];
                    vetorDoUsuario[j] = aux;
                }
            }
        }
        System.out.println("Aqui está seu vetor em ordem decrescente: ");
        exibeVetor(tamanhoVetor, vetorDoUsuario);
    }

    private static int contaVogais(String nomeDoUsuario) {
        nomeDoUsuario = nomeDoUsuario.toLowerCase();
        int contador = 0;
        for (int i = 0; i < nomeDoUsuario.length(); i++) {
            char a = nomeDoUsuario.charAt(i);

            if (a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u') {
                contador++;
            }
        }
        System.out.println("Seu nome é " + nomeDoUsuario + " e ele possui " + contador + " vogais.");
        return contador;
    }


    private static void exibeVetor(int tamanhoVetor, int[] vetorDoUsuario) {
        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.println(vetorDoUsuario[i]);
        }
    }
}
