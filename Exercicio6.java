import java.math.BigInteger;

public class Exercicio6 {
    public static void main(String[] args) {
        BigInteger value = BigInteger.ONE;
        for (int exponent = 0; exponent <= 10; exponent++) {
            if (exponent > 0) value = value.multiply(BigInteger.valueOf(2));
            System.out.printf("2^%d = %s%n", exponent, value);
        }
    }
}
