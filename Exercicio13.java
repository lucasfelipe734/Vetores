import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] source = new int[10], parity = new int[10];
        for (int i = 0; i < source.length; i++) {
            System.out.printf("Digite o valor %d: ", i + 1);
            source[i] = input.nextInt();
            parity[i] = source[i] % 2 == 0 ? 1 : 0;
        }
        System.out.print("B = [");
        for (int value : parity) System.out.print(" " + value);
        System.out.println(" ]");
    }
}