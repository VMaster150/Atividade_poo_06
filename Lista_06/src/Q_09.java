import java.util.Scanner;

public class Q_09 {
    public static int Q_09(int[] v) {
        int soma = 0;
        for (int n : v) soma += n;
        return soma;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int tam = input.nextInt();
        int[] v = new int[tam];
        for (int i = 0; i < tam; i++) {
            System.out.print("Elemento " + (i+1) + ": ");
            v[i] = input.nextInt();
        }
        System.out.println("Soma = " + Q_09(v));
        input.close();
    }
}
