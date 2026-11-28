import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for (int position = 1; position <= 10; position++) {
            System.out.printf("Digite o valor %d: ", position);
            int limit = input.nextInt();
            System.out.printf("Pares entre 0 e %d: ", limit);
            for (int value = 0; value <= limit; value += 2) System.out.print(value + " ");
            System.out.println();
        }
    }
}