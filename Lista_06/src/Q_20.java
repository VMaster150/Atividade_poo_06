import java.util.Scanner;

public class Q_20 {
    public static int somaDigitos(int n) {
        int soma = 0;
        while (n > 0) {
            soma += n % 10;
            n /= 10;
        }
        return soma;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(somaDigitos(n));
    }
}
