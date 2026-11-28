import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] values = new int[10];
        for (int i = 0; i < values.length; i++) {
            System.out.printf("Digite o valor %d: ", i + 1);
            values[i] = input.nextInt();
        }
        boolean palindrome = true;
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            if (values[left] != values[right]) { palindrome = false; break; }
        }
        System.out.println(palindrome ? "E um palindromo." : "Nao e um palindromo.");
    }
}