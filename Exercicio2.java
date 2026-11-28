import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for (int position = 1; position <= 5; position++) {
            System.out.printf("Digite o numero %d: ", position);
            int value = input.nextInt();
            System.out.printf("Tabuada de %d:%n", value);
            for (int multiplier = 1; multiplier <= 10; multiplier++) {
                System.out.printf("%d x %d = %d%n", value, multiplier, value * (long) multiplier);
            }
        }
    }
}
