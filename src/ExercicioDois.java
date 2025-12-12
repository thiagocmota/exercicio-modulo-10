import java.util.Scanner;

public class ExercicioDois {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o tamanho do seu vetor: ");
        int tamanhoVetor = scanner.nextInt();
        int[] vetorDoUsuario = new int[tamanhoVetor];
        defineNumerosDoVetor(tamanhoVetor, vetorDoUsuario, scanner);
        System.out.println("Esse é o seu vetor : ");
        exibeVetor(tamanhoVetor, vetorDoUsuario);

        dobraParElevaImpar(tamanhoVetor, vetorDoUsuario);

    }

    private static void dobraParElevaImpar(int tamanhoVetor, int[] vetorDoUsuario) {
        for (int i = 0; i < tamanhoVetor; i++) {
            if (vetorDoUsuario[i] % 2 == 0) {
                vetorDoUsuario[i] = vetorDoUsuario[i] * 2;
            }else {
                vetorDoUsuario[i] = (int) Math.pow(vetorDoUsuario[i],2);
            }
        }
        System.out.println("Esse é seu vetor após drobrar os números pares e elevar por 2 os números impares: ");
        exibeVetor(tamanhoVetor, vetorDoUsuario);
    }

    private static void defineNumerosDoVetor(int tamanhoVetor, int[] vetorDoUsuario, Scanner scanner) {
        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.println("Digite o número da posição " + i + " do seu vetor: ");
            vetorDoUsuario[i] = scanner.nextInt();

        }
    }

    private static void exibeVetor(int tamanhoVetor, int[] vetorDoUsuario) {
        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.println(vetorDoUsuario[i]);
        }
    }

}

