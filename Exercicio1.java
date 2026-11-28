import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] values = new int[6];
        for (int i = 0; i < values.length; i++) {
            System.out.printf("Digite o valor %d: ", i + 1);
            values[i] = input.nextInt();
        }
        System.out.print("Pares: ");
        for (int value : values) if (value % 2 == 0) System.out.print(value + " ");
        System.out.print("\nImpares: ");
        for (int value : values) if (value % 2 != 0) System.out.print(value + " ");
        System.out.println();
    }
}