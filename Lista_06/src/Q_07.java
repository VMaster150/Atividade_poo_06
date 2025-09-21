import java.util.Scanner;

public class Q_07 {
    public static long Q_07(int n) {
        long fat = 1;
        for (int i = 2; i <= n; i++) fat *= i;
        return fat;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = input.nextInt();
        System.out.println("Fatorial: " + Q_07(n));
        input.close();
    }
}
