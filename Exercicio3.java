import java.util.Scanner;

public class Exercicio3 {
    private static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for (int position = 1; position <= 10; position++) {
            System.out.printf("Digite o valor %d: ", position);
            int number = input.nextInt();
            System.out.printf("%d %s primo.%n", number, isPrime(number) ? "e" : "nao e");
        }
    }
}