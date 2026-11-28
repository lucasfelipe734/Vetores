import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for (int position = 1; position <= 10; position++) {
            System.out.printf("Digite o valor %d: ", position);
            int number = input.nextInt();
            System.out.printf("Divisores positivos de %d: ", number);
            if (number == 0) {
                System.out.println("todo inteiro positivo divide zero");
                continue;
            }
            long absolute = Math.abs((long) number);
            List<Long> divisors = new ArrayList<>();
            for (long divisor = 1; divisor <= absolute / divisor; divisor++) {
                if (absolute % divisor == 0) {
                    divisors.add(divisor);
                    long pairedDivisor = absolute / divisor;
                    if (pairedDivisor != divisor) divisors.add(pairedDivisor);
                }
            }
            Collections.sort(divisors);
            for (long divisor : divisors) System.out.print(divisor + " ");
            System.out.println();
        }
    }
}
