import java.util.Scanner;

public class Q_17 {
    public static boolean ehPerfeito(int n) {
        int soma = 0;
        for (int i = 1; i <= n/2; i++) {
            if (n % i == 0) soma += i;
        }
        return soma == n;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(ehPerfeito(n));
    }
}
