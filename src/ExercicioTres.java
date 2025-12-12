import java.util.Scanner;

public class ExercicioTres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o seu nome: ");
        String nomeUsuario = scanner.nextLine();
        char[] letrasInvertidas = nomeUsuario.toCharArray();

        inverteNome(nomeUsuario, letrasInvertidas);
    }

    private static void inverteNome(String nomeUsuario, char[] letrasInvertidas) {
        for (int i = 0; i < nomeUsuario.length() - 1; i++) {
            for (int j = 0; j < nomeUsuario.length() - 1 - i; j++) {
                char aux = letrasInvertidas[j];
                letrasInvertidas[j] = letrasInvertidas[j + 1];
                letrasInvertidas[j + 1] = aux;
            }
        }
        String nomeUsuarioInvertido = new String(letrasInvertidas);
        System.out.println("Seu nome invertido é: \n" + nomeUsuarioInvertido.toUpperCase());
    }
}


