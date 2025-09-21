import java.util.Scanner;

public class Q_08 {
    public static boolean Q_08(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = input.nextInt();
        System.out.println("É primo? " + Q_08(n));
        input.close();
    }
}
