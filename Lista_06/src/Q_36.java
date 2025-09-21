import java.util.Scanner;
public class Q_36 {
    public static boolean ehHarshad(int n) {
        int soma = 0, temp = n;
        while (temp > 0) {
            soma += temp % 10;
            temp /= 10;
        }
        return n % soma == 0;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(ehHarshad(n));
    }
}
