import java.util.Scanner;
public class Q_31 {
    public static int somaFatoresPrimos(int n) {
        int soma = 0;
        for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                soma += i;
                n /= i;
            }
        }
        return soma;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(somaFatoresPrimos(n));
    }
}
