import java.math.BigInteger;
import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BigInteger product = BigInteger.ONE;
        for (int i = 0; i < 5; i++) {
            System.out.printf("Digite o numero %d: ", i + 1);
            product = product.multiply(BigInteger.valueOf(input.nextLong()));
        }
        System.out.println("Produto: " + product);
    }
}