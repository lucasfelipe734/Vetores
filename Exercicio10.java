import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] a = new int[10], b = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.printf("A[%d]: ", i);
            a[i] = input.nextInt();
        }
        for (int i = 0; i < 10; i++) {
            System.out.printf("B[%d]: ", i);
            b[i] = input.nextInt();
        }
        List<Integer> onlyInA = new ArrayList<>();
        for (int value : a) {
            boolean found = false;
            for (int other : b) if (value == other) { found = true; break; }
            if (!found) onlyInA.add(value);
        }
        System.out.println("Valores de A que nao aparecem em B: " + onlyInA);
    }
}