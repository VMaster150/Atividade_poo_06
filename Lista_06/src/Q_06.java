import java.util.Scanner;

public class Q_06 {
    public static int Q_06(int n) {
        int soma = 0;
        for (int i = 1; i <= n; i++) soma += i;
        return soma;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = input.nextInt();
        System.out.println("Soma de 1 até " + n + " = " + Q_06(n));
        input.close();
    }
}
