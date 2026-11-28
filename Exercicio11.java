import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] values = new int[10];
        for (int i = 0; i < values.length; i++) {
            System.out.printf("Digite o valor da posicao %d: ", i + 1);
            values[i] = input.nextInt();
        }
        System.out.print("Numero a pesquisar: ");
        int target = input.nextInt();
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                System.out.printf("Encontrado na posicao %d.%n", i + 1);
                count++;
            }
        }
        if (count == 0) System.out.println("Numero nao encontrado.");
        else System.out.printf("Total de ocorrencias: %d%n", count);
    }
}