import java.util.Random;
import java.util.Scanner;

public class AdivinheONumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1;
        int tentativa;

        System.out.println("Bem-vindo ao Jogo de Adivinhar o Numero!");
        System.out.println("Pense em um número entre 1 e 100.");

        do {
            System.out.print("Digite seu palpite: ");
            tentativa = scanner.nextInt();

            if (tentativa > numeroSecreto) {
                System.out.println("O seu palpite é muito alto! Tente de novo.");
            } else if (tentativa < numeroSecreto) {
                System.out.println("O seu palpite é muito baixo! Tente de novo.");
            }

        } while (tentativa != numeroSecreto);

        System.out.println("Parabéns! Você acertou o número " + numeroSecreto + "!");

        scanner.close();
    }
}