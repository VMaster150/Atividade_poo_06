import java.util.Scanner;

public class Q_10 {
    public static int Q_10(int[] v) {
        int maior = v[0];
        for (int n : v) if (n > maior) maior = n;
        return maior;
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
        System.out.println("Maior = " + Q_10(v));
        input.close();
    }
}
